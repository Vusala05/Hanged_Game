package com.example.gameapplication.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UserInfoModel(
    val userName : String,
    val userId : String
) {
}