package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.GameRepository
import javax.inject.Inject

class GuessWordUseCase @Inject constructor(private val repository: GameRepository) {
    suspend operator fun invoke( roomId: String, userId: String, guess : String) =
        repository.guessWordEvent(roomId,userId,guess)
}