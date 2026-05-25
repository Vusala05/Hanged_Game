package com.example.gameapplication.presentation.dashboard.home.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun HeaderCardView(
    modifier: Modifier = Modifier,
    onCreateRoomClick: () -> Unit
) {
    val colors = LocalColors.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.homeCardHeight),
        shape = RoundedCornerShape(BaseTheme.dimens.cardRadius),
        colors = CardDefaults.cardColors(containerColor = colors.secondaryColor)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            Column(modifier = Modifier.padding(top = BaseTheme.dimens.dp15, start = BaseTheme.dimens.dp10, bottom = BaseTheme.dimens.dp10 )) {
                Text(text = stringResource(Strings.ready_play),
                    style = BaseTheme.textStyle.t22.copy(color = colors.onSecondaryColor))
                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp05))
                Text(text = stringResource(Strings.info_text),
                    modifier = Modifier.width(BaseTheme.dimens.cardTextWidth),
                    style = BaseTheme.textStyle.t12Bold.copy(color = colors.onSecondaryColor))
                Spacer(modifier = Modifier.height(BaseTheme.dimens.dp10))

                Button(modifier = Modifier.size(width = BaseTheme.dimens.createButtonWidth,
                    height = BaseTheme.dimens.createButtonHeight),
                    contentPadding = PaddingValues(horizontal = BaseTheme.dimens.dp05,
                        vertical = BaseTheme.dimens.dp03),
                    onClick = onCreateRoomClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.onSecondaryColor.copy(alpha = 0.7f),
                        contentColor = colors.buttonTextColor
                    )
                    ) {
                    Text(text = stringResource(Strings.new_room),
                        style = BaseTheme.textStyle.t10Bold)
                }
            }
        }
    }
}