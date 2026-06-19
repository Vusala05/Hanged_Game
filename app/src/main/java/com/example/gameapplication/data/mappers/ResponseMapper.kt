package com.example.gameapplication.data.mappers

import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.model.gameDetailModels.GameDetailModel
import com.example.gameapplication.data.model.gameDetailModels.GameDetailWinner
import com.example.gameapplication.data.model.gameDetailModels.Player
import com.example.gameapplication.data.model.gameDetailModels.Winner
import com.example.gameapplication.data.model.roomModels.RoomsModel
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.GameDetailWinnerUiModel
import com.example.gameapplication.domain.uimodel.PlayerUiModel
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import kotlin.String

fun RoomsModel.toUiModel(): RoomsUiModel = RoomsUiModel(
    roomId = this.roomId ?: "",
    roomName = this.roomName ?:"unknown room",
    createdAt =this.createdAt?._seconds?.toString().orEmpty(),
    difficulty =this.difficulty ?: " ",
    language = this.language ?:"",
    maxPlayers =this.maxPlayers ?: 0,
    playerCount = this.playerCount ?: 0,
    status = this.status ?: " ",
    hasWinner = this.hasWinner ?: false,
    winner = this.winner ?:"",
    word = this.word ?: "",
    wrongGuesses = this.wrongGuesses ?:0
)

fun GameDetailModel.toUiModel(): GameDetailUiModel = GameDetailUiModel(
    id = this.id.orEmpty(),
    roomId = this.roomId.orEmpty(),
    roomName = roomName.orEmpty(),
    difficulty = difficulty.orEmpty(),
    language = language.orEmpty(),
    word = word.orEmpty(),
    createdAt = this.createdAt.orEmpty(),
    players = players?.map { it.toUiModel()} ?: emptyList(),
    winner = this.winner?.toUiModel()
        ?: GameDetailWinnerUiModel(
        id = "",
        name = "",
        score = 0,
        eliminated = false,
        socketId = "",
        ready = false
    )

)

fun Player.toUiModel() : PlayerUiModel = PlayerUiModel(
    id = this.id.orEmpty(),
    name = this.name.orEmpty(),
    score = this.score ?: 0,
    eliminated = this.eliminated ?: false
)
fun GameDetailWinner.toUiModel() : GameDetailWinnerUiModel = GameDetailWinnerUiModel(
     id = this.id.orEmpty(),
    name = this.name.orEmpty(),
    score = this.score ?: 0,
    eliminated = this.eliminated ?: false,
    socketId = this.socketId.orEmpty(),
    ready =  this.ready ?: false
)

fun SocketEventResponse.GamePlayerJoined.toUiModel() : SocketPlayerUiModel = SocketPlayerUiModel(
    userId = this.userId.orEmpty(),
    userName = this.username.orEmpty(),
    isReady = false
)