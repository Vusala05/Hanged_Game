package com.example.gameapplication.domain.uimodel

data class LeaderBoardUiModel(
    val rank : Int,
    val userId : String,
    val username : String,
    val totalScore : Int
)