package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.model.roomModels.RoomUpdateResponse
import com.example.gameapplication.data.model.roomModels.RoomsModel
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import kotlinx.coroutines.flow.Flow

interface HomeRepository {

    suspend fun getRoomsByStatus(status : Int) : ContentState<List<RoomsUiModel>>

    suspend fun joinRoomEvent(roomId : String, userId : String, userName : String, difficulty : String, language : String)

    fun roomUpdateEvent () : Flow<SocketEventResponse.RoomUpdateResponse>
}