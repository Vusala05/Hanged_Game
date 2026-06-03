package com.example.gameapplication.domain.uimodel

import com.example.gameapplication.data.model.gameDetailModels.Player
import kotlinx.serialization.Serializable

data class GameDetailUiModel(
    val id: String,
    val roomId: String,
    val roomName: String,
    val difficulty: String,
    val language: String,
    val word: String,
    val players: List<PlayerUiModel>,
    val winner: GameDetailWinnerUiModel,
    val createdAt: String?) {

    companion object {
        fun empty() = GameDetailUiModel(
            id = "",
            roomId = "",
            roomName = "",
            difficulty = "",
            language = "",
            word = "",
            players = emptyList(),
            winner = GameDetailWinnerUiModel(
                id = "",
                name = "",
                score = 0,
                eliminated = false,
                socketId = "",
                ready = false
            ),
            createdAt = null
        )
    }
}