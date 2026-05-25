package com.example.gameapplication.common.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.gameapplication.presentation.core.BaseTheme

@Composable
fun CustomTopBar(
    modifier: Modifier = Modifier,
    containerColor : Color,
    onNavigation: @Composable () -> Unit,
    titleSection: @Composable ColumnScope.() -> Unit,
    actions: @Composable RowScope.() -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = containerColor)
            .padding(horizontal = BaseTheme.dimens.dp08)
            .padding(top = BaseTheme.dimens.dp15)
            .padding(bottom = BaseTheme.dimens.dp04),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            onNavigation()
        }

        Column(
            modifier = Modifier.weight(3f),
            horizontalAlignment = Alignment.Start
        ) {
            titleSection()
        }

        Box(modifier = Modifier.weight(1.5f), contentAlignment = Alignment.CenterEnd) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04),
                verticalAlignment = Alignment.CenterVertically
            ) {
                actions()
            }
        }
    }
}