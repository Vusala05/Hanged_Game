package com.example.gameapplication.data.model.gameDetailModels

import kotlinx.serialization.Serializable

@Serializable
data class GamesResponse(
    val success: Boolean?,
    val data: GamesData?
)

@Serializable
data class GamesData(
    val games: List<Game>?
)

@Serializable
data class Game(
    val id: String?,
    val roomId: String?,
    val difficulty: String?,
    val language: String?,
    val word: String?,
    val players: List<Player>?,
    val winner: Winner? = null,
    val createdAt: String?
)

@Serializable
data class Player(
    val id: String?,
    val name: String?,
    val score: Int?,
    val eliminated: Boolean?
)

@Serializable
data class Winner(
    val id: String?,
    val name: String?,
    val score: Int?
)
