package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.mappers.toUiModel
import com.example.gameapplication.data.model.roomModels.RoomUpdateResponse
import com.example.gameapplication.data.repository.HomeRepository
import com.example.gameapplication.data.service.ApiService
import com.example.gameapplication.data.socket.SocketService
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.presentation.dashboard.room.util.Language
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    val apiService: ApiService,
    val socketService : SocketService) : HomeRepository {
    override suspend fun getRoomsByStatus(status : Int): ContentState<List<RoomsUiModel>> {
        return try {
            val res = apiService.getRoomsByStatus(status)
            val result = res.data.rooms
            if (result.isEmpty()) {
                ContentState.Error("no rooms")
            } else {
                ContentState.Success(data = result.map { it.toUiModel() })
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }

    override suspend fun joinRoomEvent(
        roomId: String,
        userId: String,
        userName: String,
        difficulty: String,
        language: String
    ) {
        socketService.joinRoomEvent(
            roomId = roomId,
            userId = userId,
            username = userName,
            difficulty = difficulty,
            language = language)
    }

    override fun roomUpdateEvent(): Flow<RoomUpdateResponse> {
          return socketService.observeRoomUpdates()
    }
}