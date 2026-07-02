package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.domain.uimodel.UserUiModel

interface HistoryRepository {
    suspend fun getAllGames() : ContentState<List<GamesUiModel>>
    suspend fun getLeaderBoard() : ContentState<List<LeaderBoardUiModel>>
    suspend fun getGameDetail(gameId : String) : ContentState<GameDetailUiModel>
    suspend fun getUserScore(userId : String) : ContentState<UserUiModel>

}