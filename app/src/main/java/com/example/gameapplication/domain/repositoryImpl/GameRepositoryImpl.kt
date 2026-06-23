package com.example.gameapplication.domain.repositoryImpl

import android.util.Log
import com.example.gameapplication.data.mappers.toUiModel
import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.repository.GameRepository
import com.example.gameapplication.data.service.ApiService
import com.example.gameapplication.data.socket.SocketService
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    val apiService: ApiService,
    val socketService: SocketService
) : GameRepository {

    override fun playerJoinedEvent(): Flow<SocketPlayerUiModel> {
        Log.e("PLAYER_EVENT", "Repository called")
        Log.e(
            "PLAYER_EVENT",
            "Repo SocketService hash = ${socketService.hashCode()}"
        )
        return socketService.playerJoinedFlow.map {
            Log.e("PLAYER_EVENT", "Repodaki : ${ it.username.toString() }")
            it.toUiModel()
        }
    }

    override fun playerReadyUpdateEvent(): Flow<SocketEventResponse.PlayerReadyUpdatedResponse> {
        return socketService.observePlayerReadyUpdate()
    }

    override suspend fun readyEvent(
        roomId: String,
        userId: String,
        difficulty: String,
        language: String
    ) {
        socketService.readyEvent(roomId,userId,difficulty,language)
    }

    override suspend fun unReadyEvent(roomId: String, userId: String) {
        socketService.unReadyEvent(roomId,userId)
    }

    override suspend fun leaveRoomEvent(roomId: String, userId: String) {
        socketService.leaveRoomEvent(roomId, userId)
    }

    override suspend fun guessLetterEvent(
        roomId: String,
        userId: String,
        letter: String
    ) {
        socketService.guessLetterEvent(roomId,userId,letter)
    }

    override suspend fun guessWordEvent(
        roomId: String,
        userId: String,
        guess: String
    ) {
        socketService.guessWordEvent(roomId,userId,guess)
    }

    override  fun observePlayerLeft(): Flow<SocketEventResponse.PlayerLeftResponse> {
        return socketService.playerLeftFlow
    }

    override fun observeTurn(): Flow<SocketEventResponse.TurnResponse> {
        return socketService.turnFlow
    }

    override fun observeGameStarted(): Flow<SocketEventResponse.GameStartedResponse> {
        return socketService.gameStartFlow
    }

    override fun observeGameUpdate(): Flow<SocketEventResponse.GameUpdateResponse> {
        return socketService.gameUpdateFlow
    }

    override fun observeGameSettingsUpdate(): Flow<SocketEventResponse.GameSettingsUpdateResponse> {
        return socketService.gameSettingsUpdateFlow
     }

    override fun observePlayerEliminated(): Flow<SocketEventResponse.PlayerEliminatedResponse> {
        return socketService.playerEliminatedFlow
    }


}
