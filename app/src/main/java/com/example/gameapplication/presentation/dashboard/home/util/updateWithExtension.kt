package com.example.gameapplication.presentation.dashboard.home.util

import android.annotation.SuppressLint
import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.domain.uimodel.RoomsUiModel

@SuppressLint("SuspiciousIndentation")
fun RoomsUiModel.updateWith(roomUpdateResponse: SocketEventResponse.RoomUpdateResponse) : RoomsUiModel{
    if(this.roomId != roomUpdateResponse.roomId) return this

        val updatedPlayerCount =
            when(roomUpdateResponse.action){
                "join" -> {
              this.playerCount + 1
            }
             "leave" -> {
                 this.playerCount - 1.coerceAtLeast(0)
             }
           else -> this.playerCount
        }

    val updatedStatus = if(playerCount == this.maxPlayers) RoomStatus.FULL else RoomStatus.WAITING


    return this.copy(
        playerCount = updatedPlayerCount,
        status = updatedStatus.text
    )
}
