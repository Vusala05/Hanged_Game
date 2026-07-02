package com.example.gameapplication.domain.uimodel

data class SocketPlayerUiModel(
    val userId : String,
    val userName : String,
    val isReady : Boolean,
    val socketId : String?=null,
    val eliminated: Boolean?=null,
    val score: Int?=null

)