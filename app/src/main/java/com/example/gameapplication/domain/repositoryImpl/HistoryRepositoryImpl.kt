package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.mappers.toUiModel
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.data.service.ApiService
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.domain.uimodel.UserUiModel
import javax.inject.Inject

class HistoryRepositoryImpl @Inject constructor(val apiService: ApiService) : HistoryRepository {
    override suspend fun getAllGames(): ContentState<List<GamesUiModel>> {
        return try {
            val res = apiService.getAllGames()
            val result = res.data?.games
            if (result==null) {
                ContentState.Error(AppErrors.noGames)
            } else {
                ContentState.Success(data = result.map { it.toUiModel() })
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }

    override suspend fun getLeaderBoard(): ContentState<List<LeaderBoardUiModel>> {
        return try {
            val res = apiService.getLeaderBoard()
            val result = res.data?.leaderboard
            if (result==null) {
                ContentState.Error(AppErrors.noLeaderBoard)
            } else {
                ContentState.Success(data = result.map { it.toUiModel() })
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }

    override suspend fun getGameDetail(gameId: String): ContentState<GameDetailUiModel> {
        return try {
            val res = apiService.getGameDetail(gameId)
            val result = res.data?.game
            if (result==null) {
                ContentState.Error(AppErrors.emptyGameDetail)
            } else {
                ContentState.Success(data = result.toUiModel())
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }

    override suspend fun getUserScore(userId: String): ContentState<UserUiModel> {
        return try {
            val res = apiService.getUserScore(userId)
            val result = res.data.user
            if (result==null) {
                ContentState.Error(AppErrors.emptyGameDetail)
            } else {
                ContentState.Success(data = result.toUiModel())
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }
}