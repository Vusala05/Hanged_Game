package com.example.gameapplication.presentation.dashboard.home.components.modalBottomSheet

import androidx.compose.runtime.Composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors


@Composable
fun HomeBottomSheetContent(
    modifier: Modifier = Modifier
) {
    val colors = LocalColors.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            //.clip(RoundedCornerShape(16.dp))
 /*.border(
                width = 1.dp,
                color = Color(0xFFACAFB1).copy(alpha = 0.5f), // Figma kənar xətt rəngi
                shape = RoundedCornerShape(16.dp)
            )*/

            .background(Color.Unspecified)
            .padding(top = BaseTheme.dimens.dp06, bottom = BaseTheme.dimens.dp12),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(width = BaseTheme.dimens.dp12, height = BaseTheme.dimens.dp02)
                .clip(RoundedCornerShape(BaseTheme.dimens.segmentLabelRadius))
                .background(Color(0xFF5A6270))
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp08))

        Text(
            text = stringResource(Strings.room_status_guide),
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t14
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp12))

        Column(
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp10)
        ) {

            BottomSheetRow(
                icon = Drawables.clock,
                title = stringResource(Strings.waiting_T),
                titleColor = colors.green,
                description = stringResource(Strings.waiting_status)
            )

            BottomSheetRow(
                icon = Drawables.game_icon,
                title = stringResource(Strings.playing_T),
                titleColor = colors.yellow,
                description = stringResource(Strings.playing_status)
            )

            BottomSheetRow(
                icon = Drawables.user_group,
                title = stringResource(Strings.full_T),
                titleColor = colors.red,
                description = stringResource(Strings.full_status)
            )
        }
    }
}

