package com.example.gameapplication.domain.uimodel

data class GameDetailWinnerUiModel(
    val id: String,
    val name: String,
    val score: Int,
    val eliminated: Boolean,
    val socketId: String,
    val ready: Boolean
)