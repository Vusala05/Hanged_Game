package com.example.gameapplication.presentation.dashboard.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.SessionManager
import com.example.gameapplication.domain.usecases.GetAllRoomsUseCase
import com.example.gameapplication.domain.usecases.JoinRoomUseCase
import com.example.gameapplication.domain.usecases.ObserveRoomUpdateUseCase
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import com.example.gameapplication.presentation.dashboard.home.util.updateWith
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val getAllRoomsUseCase: GetAllRoomsUseCase,
    val joinRoomUseCase: JoinRoomUseCase,
    val observeRoomUpdateUseCase: ObserveRoomUpdateUseCase,
    val sessionManager: SessionManager
) : ViewModel() {


    private val _state = MutableStateFlow(HomeContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<HomeContract.Effect>()
    val effect = _effect.asSharedFlow()
    val currentUserName  = sessionManager.currentUser?.userName ?:"Unknown User"
    init {
        _state.update { it.copy(currentUserName = currentUserName  ) }
        loadFilteredRooms(RoomStatus.WAITING.code)
        observeRoomUpdate()
    }


    fun onIntent (intent : HomeContract.Intent){
        when(intent){
            is HomeContract.Intent.OnFilterStatusChange -> {
                _state.update { it.copy(selectedFilter = intent.status) }
                loadFilteredRooms(intent.status.code)
            }

            is HomeContract.Intent.OnLogoutClick -> {

            }
        }
    }

    private fun loadFilteredRooms(statusCode: Int){

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when(val res = getAllRoomsUseCase(statusCode)) {
                is ContentState.Error -> {
                    _effect.emit(HomeContract.Effect.ShowError(res.message))
                    Log.e("ERRORRR", res.message)
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val rooms = res.data
                    _state.update { it.copy(filteredRooms = rooms, isLoading = false) }
                }

            }
        }
    }

    private fun observeRoomUpdate() {
        viewModelScope.launch {
            observeRoomUpdateUseCase().collect { updatedRoomModel ->
             _state.update { currentState ->
                val updatedData = currentState.filteredRooms.map { it.updateWith(updatedRoomModel) }
                currentState.copy(filteredRooms = updatedData)

             }
            }
        }
    }
}