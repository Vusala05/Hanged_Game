package com.example.gameapplication.presentation.dashboard.home

import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import com.google.rpc.Status

object HomeContract {

    sealed interface Intent {
        data class OnFilterStatusChange(val status: RoomStatus) : Intent
        object OnLogoutClick : Intent

        data class OnClickRoom (val roomsUiModel: RoomsUiModel) : Intent
        }

    sealed interface Effect {

        data class ShowError(val message: String) : Effect
        data object NavigateGame : Effect

    }

    data class State(
        val isLoading: Boolean = false,
        val rooms: List<RoomsUiModel> = emptyList(),
        val filteredRooms: List<RoomsUiModel> = emptyList(),
        val selectedFilter: RoomStatus = RoomStatus.WAITING,
        val currentUserName : String = "Unknown User",
        val currentUserId : String = "",
        val pendingRoomId  : String? = null
    )


}