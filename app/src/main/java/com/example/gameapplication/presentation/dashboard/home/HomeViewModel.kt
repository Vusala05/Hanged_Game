package com.example.gameapplication.presentation.dashboard.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.usecases.GetAllRoomsUseCase
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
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
    val getAllRoomsUseCase: GetAllRoomsUseCase
) : ViewModel() {


    private val _state = MutableStateFlow(HomeContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<HomeContract.Effect>()
    val effect = _effect.asSharedFlow()

    init {
        loadFilteredRooms(RoomStatus.WAITING.code)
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
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val rooms = res.data
                    _state.update { it.copy(filteredRooms = rooms, isLoading = false) }
                }

            }
        }
    }
}