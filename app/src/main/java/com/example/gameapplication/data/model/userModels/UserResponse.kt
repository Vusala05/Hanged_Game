package com.example.gameapplication.data.model.userModels

import kotlinx.serialization.Serializable
@Serializable
data class UserResponse(
    val success: Boolean,
    val data: UserData
)

@Serializable
data class UserData(
    val user: UserModel?
)
@Serializable
data class UserModel(
    val userId: String,
    val username: String,
    val totalScore: Int?,
    val totalGames: Int?,
    val wins: Int?,
    val losses: Int?
)