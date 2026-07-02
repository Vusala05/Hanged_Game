package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.domain.uimodel.UserUiModel
import javax.inject.Inject

class GetUserScoreUseCase @Inject constructor(private val repository: HistoryRepository) {
    suspend operator fun invoke(userId : String) : ContentState<UserUiModel> =
        repository.getUserScore(userId)
}