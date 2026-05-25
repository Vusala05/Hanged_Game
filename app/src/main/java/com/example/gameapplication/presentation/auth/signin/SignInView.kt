package com.example.gameapplication.presentation.auth.signin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

@Composable
fun SignInView(
    navigateSignUp: () -> Unit,
    navigateHome : () -> Unit,
    viewModel: SignInViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    SignInContent(
        navigateToSignUp = navigateSignUp,
        postIntent = viewModel::onIntent,
        state = state,
        effect = viewModel.effect,
        navigateHome = navigateHome
    )
}