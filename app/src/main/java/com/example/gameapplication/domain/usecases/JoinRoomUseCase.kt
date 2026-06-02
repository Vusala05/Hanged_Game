package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.HomeRepository
import javax.inject.Inject

class JoinRoomUseCase @Inject constructor(private val repository: HomeRepository) {
    suspend operator fun invoke( roomId: String, userId: String, userName: String, difficulty: String, language: String) =
        repository.joinRoomEvent(roomId,userId,userName,difficulty,language)
}