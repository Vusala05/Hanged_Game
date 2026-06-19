package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.GameRepository
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObservePlayerJoinedUseCase @Inject constructor(private val repository: GameRepository) {
    operator fun invoke() : Flow<SocketPlayerUiModel> =
        repository.playerJoinedEvent()
}