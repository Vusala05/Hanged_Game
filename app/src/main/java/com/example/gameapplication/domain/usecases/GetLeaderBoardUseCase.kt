package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import javax.inject.Inject

class GetLeaderBoardUseCase @Inject constructor(private val repository: HistoryRepository) {
    suspend operator fun invoke() : ContentState<List<LeaderBoardUiModel>> =
        repository.getLeaderBoard()
}