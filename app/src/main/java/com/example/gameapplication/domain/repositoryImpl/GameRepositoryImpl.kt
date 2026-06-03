package com.example.gameapplication.domain.repositoryImpl

import coil3.util.CoilUtils.result
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.mappers.toUiModel
import com.example.gameapplication.data.repository.GameRepository
import com.example.gameapplication.data.service.ApiService
import com.example.gameapplication.data.socket.SocketService
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    val apiService: ApiService,
    val socketService: SocketService
) : GameRepository {
    override suspend fun getGameDetail(gameId: String): ContentState<GameDetailUiModel> {
        return try {
            val res = apiService.getGameDetail(gameId)
            val result = res.data?.game
            if (result == null) {
                ContentState.Error(AppErrors.emptyGameDetail)
            } else {
                ContentState.Success(data = result.toUiModel())
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }
}