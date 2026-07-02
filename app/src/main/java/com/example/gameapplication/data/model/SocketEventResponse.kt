package com.example.gameapplication.data.model

import com.example.gameapplication.data.model.gameDetailModels.Player

sealed interface SocketEventResponse {

    data class RoomUpdateResponse(
        val roomId: String?,
        val userId: String?,
        val action: String?
    ) : SocketEventResponse

    data class GamePlayerJoined(
        val userId : String?,
        val username : String?
    ) : SocketEventResponse


    data class PlayerReadyUpdatedResponse(
        val userId: String?,
        val ready: Boolean?
    ) : SocketEventResponse

    data class PlayerLeftResponse(
        val userId: String?
    ) : SocketEventResponse

    data class GameStartedResponse(
        val wordLength: Int?,
        val players : List<Players>
    ) : SocketEventResponse
    data class Players(
    val id: String?,
    val socketId: String?=null,
    val name: String?,
    val ready: Boolean?,
    val eliminated: Boolean?,
    val score: Int?
    )


    data class TurnResponse(
        val userId: String?,
        val name: String?
    ) : SocketEventResponse

    data class GameUpdateResponse(
        val guessedBy: String,
        val guessedLetter: String,
        val correct: Boolean,
        val wrongGuesses: Int?,
        val playerScore: Int?,
        val discovered: List<String>?
    ) : SocketEventResponse

    data class RoomStateResponse(
        val roomId : String?,
        val players : List<Players>?,
        val started : Boolean?,
        val discovered : List<String>?,
        val wrongGuesses: Int?,
        val currentTurn : Boolean?
    )

    data class GameSettingsUpdateResponse(
        val canGuessWord: Boolean?
    ) : SocketEventResponse

    data class PlayerEliminatedResponse(
        val userId: String?
    ) : SocketEventResponse

    data class GameOverResponse(
        val winner: String?=null,
        val word: String?,
        val hasWinner: Boolean?
    ) : SocketEventResponse



}