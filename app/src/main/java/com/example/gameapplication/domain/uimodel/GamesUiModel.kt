package com.example.gameapplication.domain.uimodel

data class GamesUiModel(
    val id: String,
    val roomId: String,
    val difficulty: String,
    val language: String,
    val word: String,
    val players: List<PlayerUiModel>,
    val winner: WinnerUiModel,
    val createdAt: String
)