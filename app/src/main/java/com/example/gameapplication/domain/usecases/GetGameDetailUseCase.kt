package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.GameRepository
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import javax.inject.Inject

class GetGameDetailUseCase @Inject constructor(private val repository: HistoryRepository) {
    suspend operator fun invoke(gameId: String) : ContentState<GameDetailUiModel> =
        repository.getGameDetail(gameId)
}
