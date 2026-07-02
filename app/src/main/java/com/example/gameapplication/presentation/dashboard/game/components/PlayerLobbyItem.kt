package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun PlayerLobbyItem(
    modifier: Modifier = Modifier,
    userName : String?,
    eliminated : Boolean,
    currentState : Boolean,
) {
    val colors = LocalColors.current
    val statusText = when{
        eliminated -> "Eliminated"
        currentState -> "Ready"
        else -> "UnReady"
    }
    val statusColor = when {
        eliminated -> Color(0xFFADAFAE)
        currentState -> Color(0xFF3EB481)
        else -> Color(0xFFC40100)
    }
        Box(modifier = modifier.fillMaxWidth().background(color = Color.Transparent),contentAlignment = Alignment.Center,) {
        if (userName != null) {
            Row(
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp05),
            verticalAlignment = Alignment.CenterVertically
        ) {
                Text(
                    text = userName,
                    color = colors.onBackgroundText,
                    style = BaseTheme.textStyle.t12
                )


                Text(
                    text = statusText,
                    color = statusColor,
                    style = BaseTheme.textStyle.t12
                )
            }

        } else {
            Text(
                text = stringResource(Strings.waiting),
                color = Color(0xFFADAFAE),
                style = BaseTheme.textStyle.t12
            )
        }
    }
}
