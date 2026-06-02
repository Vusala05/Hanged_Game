package com.example.gameapplication.presentation.dashboard.home

import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import com.google.rpc.Status

object HomeContract {

    sealed interface Intent {

           // data object LoadRooms : Intent

           // data object OnCreateRoomClick : Intent

           // data class OnJoinRoomClick(val roomId: String) : Intent

            data class OnFilterStatusChange(val status: RoomStatus) : Intent

           // data object OnHistoryClick : Intent

            object OnLogoutClick : Intent
        }

    sealed interface Effect {

           // object NavigateToCreateRoom : Effect

            //data class NavigateToGame(val roomId: String) : Effect

           // object NavigateToHistory : Effect

           // object NavigateToAuth : Effect

            data class ShowError(val message: String) : Effect

    }

    data class State(
        val isLoading: Boolean = false,
        val rooms: List<RoomsUiModel> = emptyList(),
        val filteredRooms: List<RoomsUiModel> = emptyList(),
        val selectedFilter: RoomStatus = RoomStatus.WAITING,
        val currentUserName : String = "Unknown User"
    )


}