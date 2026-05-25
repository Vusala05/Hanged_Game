package com.example.gameapplication.presentation.auth.common.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun ClickableText(
    onClick : () -> Unit,
    text : String,
    actionText : String
){
    val colors = LocalColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t15Bold
        )
        Spacer(modifier = Modifier.width(BaseTheme.dimens.dp02))
        Text(
            text = actionText,
            color = colors.secondaryColor,
            style = BaseTheme.textStyle.t15Bold,
            modifier = Modifier.clickable { onClick()}
        )
    }
}