package com.example.gameapplication.presentation.ui.theme

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color


val LocalColors = compositionLocalOf<AppColors> {
    error("No colors provided")
}

data class AppColors(
    val background : Color,
    val onBackgroundText : Color,
    val primaryColor : Color,
    val secondaryColor : Color,
    val iconColor : Color,
    val onSecondaryColor : Color,
    val red : Color,
    val green : Color,
    val yellow : Color,
    val stateSurfaceColor : Color,
    val buttonTextColor : Color,
    val topBarColor : Color,
    val darkGray : Color,
    val roomItemColor : Color,
    val segmentLabelColor : Color,
    val lightGray : Color,
    val defaultKeyColor : Color,
    val correctKeyColor : Color,
    val wrongKeyColor : Color

)

val darkModeColor = AppColors(
    background = darkBackgroundColor,
    onBackgroundText = darkOnBackgroundColor,
    primaryColor = primaryColor,
    secondaryColor = secondaryColor,
    iconColor = iconColor,
    onSecondaryColor = onSecondaryColor,
    red = red,
    green = green,
    yellow = yellow,
    stateSurfaceColor = stateSurfaceColor,
    buttonTextColor = btnTextColor,
    topBarColor = topBarColor,
    darkGray = darkGrey,
    roomItemColor = roomItemColor,
    segmentLabelColor = SegmentLabelColor,
    lightGray = lightGray,
    defaultKeyColor = defaultKey,
    correctKeyColor = correctKey,
    wrongKeyColor = wrongKey
)

val lightColorMode = AppColors(
    background = darkBackgroundColor,
    onBackgroundText = darkOnBackgroundColor,
    primaryColor = primaryColor,
    secondaryColor = secondaryColor,
    iconColor = iconColor,
    onSecondaryColor = onSecondaryColor,
    red = red,
    green = green,
    yellow = yellow,
    stateSurfaceColor = stateSurfaceColor,
    buttonTextColor = btnTextColor,
    topBarColor = topBarColor,
    darkGray = darkGrey,
    roomItemColor = roomItemColor,
    segmentLabelColor = SegmentLabelColor,
    lightGray = lightGray,
    defaultKeyColor = defaultKey,
    correctKeyColor = correctKey,
    wrongKeyColor = wrongKey

)