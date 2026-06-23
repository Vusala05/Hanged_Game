package com.example.gameapplication.presentation.dashboard.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.SessionManager
import com.example.gameapplication.domain.uimodel.RoomsUiModel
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


    init {
        observeCurrentUser()
        //loadFilteredRooms()
        observeRoomUpdate()
    }


    fun onIntent (intent : HomeContract.Intent){
        when(intent){
            is HomeContract.Intent.OnFilterStatusChange -> {
                _state.update { it.copy(selectedFilter = intent.status) }
                loadFilteredRooms(intent.status.code)
            }
            is HomeContract.Intent.OnClickRoom -> {
                Log.e("GAME_LOG" , intent.roomsUiModel.roomId)
                Log.e("GAME_LOG" , intent.roomsUiModel.roomName)

                joinRoomHandle(intent.roomsUiModel)
            }


            is HomeContract.Intent.OnLogoutClick -> {

            }

            is HomeContract.Intent.OnClickInfo -> {
                _state.update { it.copy(isBottomSheetVisible = intent.visibility) }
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

    private fun joinRoomHandle(room : RoomsUiModel) {

        if (_state.value.currentUserId.isEmpty())
            return
        viewModelScope.launch {
         _state.update { it.copy(isLoading = true, pendingRoomId = room.roomId) }
             joinRoomUseCase(
                roomId = room.roomId,
                userId = _state.value.currentUserId,
                userName = _state.value.currentUserName,
                difficulty = room.difficulty,
                language = room.language
            )
            _state.update {it.copy(difficulty = room.difficulty, language = room.language, maxPlayerCount = room.maxPlayers)}

            Log.e("GAME_LOG",  "Handle olundu")

        }
    }
    private fun observeRoomUpdate() {
        viewModelScope.launch {
            observeRoomUpdateUseCase().collect { updatedRoomModel ->
                Log.e("SOCKET_DATA",updatedRoomModel.action ?:"no action")
             _state.update { currentState ->
                val updatedData = currentState.filteredRooms.map { it.updateWith(updatedRoomModel) }
                 val updatedRoom = updatedData.find { it.roomId == _state.value.pendingRoomId }
                 if(currentState.pendingRoomId == updatedRoomModel.roomId &&
                     updatedRoomModel.userId == currentState.currentUserId &&
                     updatedRoomModel.action == "join"){
                     _effect.emit(HomeContract.Effect.NavigateGame(
                         roomId = _state.value.pendingRoomId!!,
                         userId = _state.value.currentUserId,
                         language = _state.value.language,
                         difficulty = _state.value.difficulty,
                         currentPlayersCount = updatedRoom?.playerCount ?: 0,
                          playersMaxCount = _state.value.maxPlayerCount ))

                 }
                 Log.e("GAME_LOG", updatedRoomModel.action ?: "Empty Action")
                currentState.copy(filteredRooms = updatedData)

             }
            }
        }
    }

    private fun observeCurrentUser(){
        viewModelScope.launch {
            sessionManager.observeUserInfo().collect { user ->
            if(user != null){
                _state.update { it.copy(currentUserId = user.userId, currentUserName = user.userName) }
                loadFilteredRooms(RoomStatus.WAITING.code)
            } else{
                //handle naviqasiya
            }
            }
        }
    }
}