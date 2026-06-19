package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.GameRepository
import javax.inject.Inject

class ReadyUseCase @Inject constructor(private val repository: GameRepository) {
    suspend operator fun invoke( roomId: String, userId: String, language: String, difficulty: String) =
        repository.readyEvent(roomId,userId,language,difficulty)
}