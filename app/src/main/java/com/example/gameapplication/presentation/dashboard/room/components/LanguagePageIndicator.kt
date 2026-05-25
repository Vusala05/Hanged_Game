package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun LanguagePageIndicator(
    totalCount: Int,
    selectedIndex: Int,
    modifier: Modifier = Modifier
) {
    val colors = LocalColors.current
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalCount) { index ->
            val isSelected = index == selectedIndex

            Box(
                modifier = Modifier
                    .padding(horizontal = BaseTheme.dimens.dp01 )
                    .width(if (isSelected) BaseTheme.dimens.dp10 else BaseTheme.dimens.dp02)
                    .height(BaseTheme.dimens.dp02)
                    .background(
                        color = if (isSelected) colors.secondaryColor else colors.onBackgroundText ,
                        shape = RoundedCornerShape(BaseTheme.dimens.dp25)
                    )
            )
        }
    }
}