package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun playerJoinedEvent () : Flow<SocketPlayerUiModel>

    fun playerReadyUpdateEvent () : Flow<SocketEventResponse.PlayerReadyUpdatedResponse>

    suspend fun readyEvent (roomId : String, userId : String, difficulty : String, language : String )
    suspend fun unReadyEvent(roomId : String, userId : String)
    suspend fun leaveRoomEvent(roomId: String, userId: String)
    fun observePlayerLeft() : Flow<SocketEventResponse.PlayerLeftResponse>

    fun observeTurn() : Flow<SocketEventResponse.TurnResponse>

}