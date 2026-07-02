package com.example.gameapplication.domain.uimodel

data class UserUiModel(
    val userId: String,
    val username: String,
    val totalScore: Int? = null,
    val totalGames: Int,
    val wins: Int,
    val losses: Int
) {
    companion object {
        val empty = UserUiModel(
            userId = "",
            username = "",
            totalScore = 0,
            totalGames = 0,
            wins = 0,
            losses = 0
        )
    }
}