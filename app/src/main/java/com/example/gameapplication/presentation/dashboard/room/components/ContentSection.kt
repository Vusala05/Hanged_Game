package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun ContentSection(
    modifier: Modifier = Modifier,
    title: String,
    isInputRequired: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = LocalColors.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp07)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = BaseTheme.textStyle.t14.copy(color = colors.onBackgroundText)
            )
            if (isInputRequired) {
                Spacer(modifier = Modifier.width(BaseTheme.dimens.dp02))
                Icon(
                    painter = painterResource(Drawables.star),
                    contentDescription = null,
                    modifier = Modifier.size(width = BaseTheme.dimens.dp04, height = BaseTheme.dimens.dp09),
                    tint = Color.Unspecified
                )
            }
        }

        content()
    }
}