package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveGameSettingsUpdateUseCase @Inject constructor(private val repository: GameRepository) {
    operator fun invoke() : Flow<SocketEventResponse.GameSettingsUpdateResponse> =
        repository.observeGameSettingsUpdate()
}