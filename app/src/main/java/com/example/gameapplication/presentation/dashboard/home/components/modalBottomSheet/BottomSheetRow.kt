package com.example.gameapplication.presentation.dashboard.home.components.modalBottomSheet


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun BottomSheetRow(
    modifier: Modifier = Modifier,
    icon: Int,
    title: String,
    titleColor: Color,
    description: String,
) {
    val colors = LocalColors.current
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp07)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = title,
            tint = Color.Unspecified,
            modifier = Modifier.size(BaseTheme.dimens.dp06)
        )

        Column {
            Text(
                text = title,
                color = titleColor,
                style = BaseTheme.textStyle.t12Bold
            )
            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp01))
            Text(
                text = description,
                color = colors.onBackgroundText,
                style = BaseTheme.textStyle.t10Medium
            )
        }
    }
}