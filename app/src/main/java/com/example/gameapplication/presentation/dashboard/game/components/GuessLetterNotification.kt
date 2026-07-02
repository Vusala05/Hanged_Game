package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.dashboard.game.util.LetterNotification
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.delay

@Composable
fun GuessNotificationList(
    notifications: List<LetterNotification>,
    postIntent : (GameContract.Intent) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalColors.current
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        notifications.forEach { notification ->
            val visible = remember { MutableTransitionState(false).apply { targetState = true } }

            AnimatedVisibility(
                visibleState = visible,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut() + slideOutVertically()
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp02)
                ) {
                    Text(
                        text = "${notification.guessedBy?.replaceFirstChar { it.uppercase()} ?:""} guessed: ",
                        style = BaseTheme.textStyle.t12,
                        color = colors.onSecondaryColor
                    )
                    Text(
                        text = notification.guessedLetter?.uppercase() ?: "",
                        style = BaseTheme.textStyle.t12Bold,
                        color = if (notification.correct) Color(0xFF3EB481) else Color(0xFFD61A0C)
                    )
                }
            }

            LaunchedEffect(notification) {
                delay(2000)
                postIntent(GameContract.Intent.RemoveGuessedLetter)
            }
        }
    }
}