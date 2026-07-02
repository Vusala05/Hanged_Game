package com.example.gameapplication.data.model.leaderboardModels

import kotlinx.serialization.Serializable

@Serializable
data class LeaderboardResponse(
    val success : Boolean?,
    val data : LeaderboardData?
) {
}
@Serializable
data class LeaderboardData(
    val leaderboard: List<LeaderboardModel>?
)
@Serializable
data class LeaderboardModel(
    val rank : Int?,
    val userId : String?,
    val username : String?,
    val totalScore : Int?
)
