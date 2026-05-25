package com.example.gameapplication.domain.repositoryImpl

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.mappers.toUiModel
import com.example.gameapplication.data.repository.HomeRepository
import com.example.gameapplication.data.service.ApiService
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(val apiService: ApiService) : HomeRepository {
    override suspend fun getRoomsByStatus(status : Int): ContentState<List<RoomsUiModel>> {
        return try {
            val res = apiService.getRoomsByStatus(status)
            val result = res.data.rooms
            if (result.isEmpty()) {
                ContentState.Error("no rooms")
            } else {
                ContentState.Success(data = result.map { it.toUiModel() })
            }
        } catch (e: Exception) {
            ContentState.Error(e.message ?: AppErrors.unknownError)

        }
    }
}