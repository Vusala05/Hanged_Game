package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardKey
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardKeyStatus
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun KeyboardSection(
    state: GameContract.State,
    onKeyClick: (KeyboardKey) -> Unit
) {
    val colors = LocalColors.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        state.keyList.forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp02)
            ) {

                row.forEach { key ->
                    val backgroundColor = when (key.keyboardKeyStatus) {
                        KeyboardKeyStatus.DEFAULT -> colors.defaultKeyColor
                        KeyboardKeyStatus.CORRECT -> colors.correctKeyColor
                        KeyboardKeyStatus.WRONG -> colors.wrongKeyColor
                    }

                    Box(
                        modifier = Modifier
                            .size(BaseTheme.dimens.keyBtnWidth, BaseTheme.dimens.keyBtnHeight)
                            .clip(RoundedCornerShape(BaseTheme.dimens.cardRadius))
                            .background(backgroundColor)
                            .clickable {
                                onKeyClick(key)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = key.char,
                            style = BaseTheme.textStyle.t15Bold,
                            color = colors.onSecondaryColor

                        )
                    }
                }
            }
        }
    }
}