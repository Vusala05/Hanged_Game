package com.example.gameapplication.data.repository

import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun playerJoinedEvent () : Flow<SocketPlayerUiModel>

    fun playerReadyUpdateEvent () : Flow<SocketEventResponse.PlayerReadyUpdatedResponse>

    suspend fun readyEvent (roomId : String, userId : String, difficulty : String, language : String )
    suspend fun unReadyEvent(roomId : String, userId : String)
    suspend fun leaveRoomEvent(roomId: String, userId: String)
    suspend fun guessLetterEvent(roomId : String, userId : String, letter : String)
    suspend fun guessWordEvent(roomId : String, userId : String, guess : String)

    fun observePlayerLeft() : Flow<SocketEventResponse.PlayerLeftResponse>

    fun observeTurn() : Flow<SocketEventResponse.TurnResponse>
    fun observeRoomState() : Flow<SocketEventResponse.RoomStateResponse>
    fun observeGameStarted() : Flow<SocketEventResponse.GameStartedResponse>
    fun observeGameUpdate() : Flow<SocketEventResponse.GameUpdateResponse>
    fun observeGameSettingsUpdate() : Flow<SocketEventResponse.GameSettingsUpdateResponse>
    fun observePlayerEliminated() : Flow<SocketEventResponse.PlayerEliminatedResponse>
    fun observeGameOver() : Flow<SocketEventResponse.GameOverResponse>


}