package com.example.gameapplication.presentation.auth.signin.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun DividerWithText() {
    val colors = LocalColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = BaseTheme.dimens.dp06),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            color = colors.onBackgroundText,
            thickness = 0.dp
        )
        Text(
            text = stringResource(Strings.or),
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t14.copy(fontWeight = FontWeight.W400),
            modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp08)
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            color = colors.onBackgroundText,
            thickness = 0.dp
        )
    }
}