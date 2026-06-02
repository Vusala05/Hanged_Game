package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.model.roomModels.RoomUpdateResponse
import com.example.gameapplication.data.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveRoomUpdateUseCase @Inject constructor(private val repository: HomeRepository) {
     operator fun invoke() : Flow<RoomUpdateResponse> =
        repository.roomUpdateEvent()
}