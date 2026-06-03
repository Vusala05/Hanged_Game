package com.example.gameapplication.data.model.gameDetailModels
import kotlinx.serialization.Serializable


@Serializable
data class GameDetailResponse(
    val success : Boolean?,
    val data: GameData?
)

@Serializable
data class GameData(
    val game : GameDetailModel?
)
@Serializable
data class GameDetailModel(
    val id: String?,
    val roomId: String?,
    val roomName: String?,
    val difficulty: String?,
    val language: String?,
    val word: String?,
    val players: List<Player>?,
    val winner: GameDetailWinner?,
    val createdAt: String?
)


@Serializable
data class GameDetailWinner(
    val id: String?,
    val name: String?,
    val score: Int?,
    val eliminated: Boolean?,
    val socketId: String?,
    val ready: Boolean?
)