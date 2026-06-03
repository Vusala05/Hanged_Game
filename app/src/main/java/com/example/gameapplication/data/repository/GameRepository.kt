package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.uimodel.GameDetailUiModel

interface GameRepository {
    suspend fun getGameDetail(gameId : String) : ContentState<GameDetailUiModel>
}