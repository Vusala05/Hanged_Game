package com.example.gameapplication.presentation.auth.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.delay

@Composable
fun SplashContent(
    navigateSignIn : () -> Unit
){

    LaunchedEffect(Unit) {
        delay(2000)
        navigateSignIn()
    }
    val color = LocalColors.current

    Box(
        modifier = Modifier.fillMaxSize()
            .background(color = color.background),
        contentAlignment = Alignment.Center){

        Icon(
            painter = painterResource(Drawables.app_icon),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(BaseTheme.dimens.splashIconWidth, BaseTheme.dimens.splashIconHeight)
        )
    }
}