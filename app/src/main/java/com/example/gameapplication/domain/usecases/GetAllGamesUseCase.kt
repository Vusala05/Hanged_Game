package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.domain.uimodel.GamesUiModel
import javax.inject.Inject

class GetAllGamesUseCase @Inject constructor(private val repository: HistoryRepository) {
    suspend operator fun invoke() : ContentState<List<GamesUiModel>> =
        repository.getAllGames()
}