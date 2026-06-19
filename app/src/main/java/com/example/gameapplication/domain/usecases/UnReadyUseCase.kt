package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.GameRepository
import javax.inject.Inject

class UnReadyUseCase @Inject constructor(private val repository: GameRepository) {
    suspend operator fun invoke( roomId: String, userId: String) =
        repository.unReadyEvent(roomId,userId)
}