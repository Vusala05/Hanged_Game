package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.model.roomModels.RoomsModel
import com.example.gameapplication.domain.uimodel.RoomsUiModel

interface HomeRepository {

    suspend fun getRoomsByStatus(status : Int) : ContentState<List<RoomsUiModel>>

}