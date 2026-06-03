package com.example.gameapplication.data.model.roomModels

import kotlinx.serialization.Serializable

@Serializable
data class RoomsResponse(
    val success: Boolean,
    val data: RoomData
)

@Serializable
data class RoomData(
    val rooms: List<RoomsModel>
)

@Serializable
data class RoomsModel(
    val roomId: String?,
    val roomName: String?,
    val createdAt: CreatedAt?,
    val difficulty: String?,
    val language: String?,
    val maxPlayers: Int?,
    val playerCount: Int?,
    val status: String?,
    val hasWinner: Boolean?,
    val winner: String?=null,
    val word: String?,
    val wrongGuesses: Int?
){
}
@Serializable
data class CreatedAt(
    val _seconds: Long?,
    val _nanoseconds: Int?
)