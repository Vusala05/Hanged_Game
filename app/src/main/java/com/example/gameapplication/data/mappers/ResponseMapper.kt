package com.example.gameapplication.data.mappers

import com.example.gameapplication.data.model.roomModels.RoomsModel
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import kotlin.String

fun RoomsModel.toUiModel(): RoomsUiModel = RoomsUiModel(
    roomId = this.roomId ?: "",
    roomName = this.roomName ?:"unknown room",
    createdAt = this.createdAt ?: " " ,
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