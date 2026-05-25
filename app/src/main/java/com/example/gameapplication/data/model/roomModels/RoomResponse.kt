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
    val createdAt: String?,
    val difficulty: String?,
    val language: String?,
    val maxPlayers: Int?,
    val playerCount: Int?,
    val status: String?,
    val hasWinner: Boolean?,
    val winner: String?,
    val word: String?,
    val wrongGuesses: Int?
){
}