package com.example.gameapplication.domain.uimodel

data class RoomsUiModel(
    val roomId: String,
    val roomName: String,
    val createdAt: String,
    val difficulty: String,
    val language: String,
    val maxPlayers: Int,
    val playerCount: Int,
    val status: String,
    val hasWinner: Boolean,
    val winner: String,
    val word: String,
    val wrongGuesses: Int
) {
}