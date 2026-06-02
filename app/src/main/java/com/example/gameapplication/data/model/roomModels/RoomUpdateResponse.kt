package com.example.gameapplication.data.model.roomModels

import com.google.gson.annotations.SerializedName

data class RoomUpdateResponse(
    val roomId: String?,
    val userId: String?,
    val action: String?
)