package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.HomeRepository
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import javax.inject.Inject

class GetAllRoomsUseCase @Inject constructor(private val repository: HomeRepository) {
    suspend operator fun invoke(status: Int) : ContentState<List<RoomsUiModel>> =
        repository.getRoomsByStatus(status)
}