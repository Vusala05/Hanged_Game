package com.example.gameapplication.presentation.auth.splash

import androidx.compose.runtime.Composable

@Composable
fun SplashView(
    navigateSignIn: () -> Unit
){
    SplashContent{
       navigateSignIn()
    }
}