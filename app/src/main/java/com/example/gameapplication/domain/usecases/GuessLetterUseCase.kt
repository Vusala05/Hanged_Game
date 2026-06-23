package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.GameRepository
import javax.inject.Inject

class GuessLetterUseCase @Inject constructor(private val repository: GameRepository) {
    suspend operator fun invoke( roomId: String, userId: String, letter:String) =
        repository.guessLetterEvent(roomId,userId,letter)
}