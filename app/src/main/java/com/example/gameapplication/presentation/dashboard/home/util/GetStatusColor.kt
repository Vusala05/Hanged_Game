package com.example.gameapplication.presentation.dashboard.home.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.gameapplication.presentation.ui.theme.AppColors


@Composable
fun getStatusColor(status: RoomStatus , colors: AppColors) : Pair<Color, Color>{
    return when (status){
     RoomStatus. WAITING -> colors.secondaryColor to colors.onSecondaryColor
        RoomStatus. PLAYING -> colors.secondaryColor.copy(alpha = 0.6f) to colors.onSecondaryColor.copy(alpha = 0.6f)
        RoomStatus. FULL -> colors.secondaryColor.copy(alpha = 0.6f) to colors.onSecondaryColor.copy(alpha = 0.6f)

    }

}

