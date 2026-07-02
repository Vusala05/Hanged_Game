package com.example.gameapplication.data.service

import com.example.gameapplication.data.core.constants.ApiConstants
import com.example.gameapplication.data.model.gameDetailModels.GameDetailResponse
import com.example.gameapplication.data.model.gameDetailModels.GamesResponse
import com.example.gameapplication.data.model.leaderboardModels.LeaderboardResponse
import com.example.gameapplication.data.model.roomModels.RoomsResponse
import com.example.gameapplication.data.model.userModels.UserResponse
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
    @GET(ApiConstants.USER_SCORE)
    suspend fun getUserScore(
        @Path("userId") userId : String
    ) : UserResponse

    @GET(ApiConstants.GAMES)
    suspend fun getAllGames() : GamesResponse

    @GET(ApiConstants.LEADER_BOARD)
    suspend fun getLeaderBoard() : LeaderboardResponse

}
