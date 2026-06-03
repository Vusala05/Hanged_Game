package com.example.gameapplication.data.service

import com.example.gameapplication.data.core.constants.ApiConstants
import com.example.gameapplication.data.model.gameDetailModels.GameDetailResponse
import com.example.gameapplication.data.model.roomModels.RoomsResponse
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET(ApiConstants.ROOM_STATUS)
    suspend fun getRoomsByStatus(
        @Query("status") status : Int
    ) : RoomsResponse

    @GET(ApiConstants.GAME_DETAIL)
    suspend fun getGameDetail(
        @Path("gameId") gameId : String
    ) : GameDetailResponse
}
