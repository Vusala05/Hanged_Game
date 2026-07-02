package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.example.gameapplication.presentation.core.BaseTheme

@Composable
fun TimerProgressBar(
    totalSeconds: Int,
    isTimerRunning: Boolean,
    currentTurnId : String,
    onTimeUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progressAnimation = remember { Animatable(1f) }

    LaunchedEffect(currentTurnId) {
        if (isTimerRunning) {
            progressAnimation.snapTo(1f)
            progressAnimation.animateTo(
                targetValue = 0f,
                animationSpec = tween(
                    durationMillis = totalSeconds * 1000,
                    easing = LinearEasing
                )
            )
            onTimeUp()
        } else {
            progressAnimation.snapTo(1f)
        }
    }

    LinearProgressIndicator(
        progress = { progressAnimation.value },
        modifier = modifier
            .size(width = BaseTheme.dimens.linearProgressIndicatorWidth, height = BaseTheme.dimens.linearProgressIndicatorHeight )
            .clip(RoundedCornerShape(BaseTheme.dimens.dp10)),
        trackColor = Color(0xFFD9D9D9),
        color = Color(0xFF949699)
    )
}