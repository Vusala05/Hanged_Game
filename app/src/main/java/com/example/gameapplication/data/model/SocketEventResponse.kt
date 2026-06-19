package com.example.gameapplication.data.model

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

    /*data class GameStartedResponse(
        val wordLength: Int?,
        val players : Players
    ) : SocketEventResponse*/

    data class TurnResponse(
        val userId: String?,
        val name: String?
    ) : SocketEventResponse

    data class GameUpdateResponse(
        val discovered: List<String>?
    ) : SocketEventResponse


    data class GameSettingsUpdateResponse(
        val canGuessWord: Boolean?
    ) : SocketEventResponse

    data class PlayerEliminatedResponse(
        val userId: String?
    ) : SocketEventResponse

    data class GameOverResponse(
        val winner: String?,
        val word: String?,
        val hasWinner: Boolean?
    ) : SocketEventResponse



}