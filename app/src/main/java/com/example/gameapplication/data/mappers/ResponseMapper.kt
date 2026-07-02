package com.example.gameapplication.data.mappers

import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.model.gameDetailModels.Game
import com.example.gameapplication.data.model.gameDetailModels.GameDetailModel
import com.example.gameapplication.data.model.gameDetailModels.GameDetailWinner
import com.example.gameapplication.data.model.gameDetailModels.GamesResponse
import com.example.gameapplication.data.model.gameDetailModels.Player
import com.example.gameapplication.data.model.gameDetailModels.Winner
import com.example.gameapplication.data.model.leaderboardModels.LeaderboardModel
import com.example.gameapplication.data.model.roomModels.RoomsModel
import com.example.gameapplication.data.model.userModels.UserModel
import com.example.gameapplication.data.model.userModels.UserResponse
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.GameDetailWinnerUiModel
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.domain.uimodel.PlayerUiModel
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import com.example.gameapplication.domain.uimodel.UserUiModel
import com.example.gameapplication.domain.uimodel.WinnerUiModel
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
fun Winner.toUiModel() : WinnerUiModel = WinnerUiModel(
    id = this.id.orEmpty(),
    name = this.name.orEmpty(),
    score = this.score ?: 0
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

fun Game.toUiModel() : GamesUiModel = GamesUiModel(
            id = this.id.orEmpty(),
            roomId = this.roomId.orEmpty(),
            difficulty = this.difficulty.orEmpty(),
            language = this.language.orEmpty(),
            word = this.word.orEmpty(),
            players = this.players?.map { it.toUiModel() }.orEmpty(),
            winner = this.winner?.toUiModel() ?: WinnerUiModel(
                id = "",
                name = "",
                score = 0
            ),
            createdAt = this.createdAt.orEmpty()
        )

fun LeaderboardModel.toUiModel() : LeaderBoardUiModel = LeaderBoardUiModel(
    rank = this.rank ?: 0,
    userId = this.userId.orEmpty(),
    username = this.username.orEmpty(),
    totalScore = this.totalScore ?: 0
)

fun UserModel.toUiModel() : UserUiModel = UserUiModel(
    userId = this.userId.orEmpty(),
    username = this.username.orEmpty(),
    totalScore = this.totalScore,
    totalGames = this.totalGames ?:0,
    wins = this.wins ?:0,
    losses = this.losses ?:0
)

