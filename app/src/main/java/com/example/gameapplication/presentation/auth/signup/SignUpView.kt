package com.example.gameapplication.presentation.auth.signup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.gameapplication.presentation.auth.signin.SignInViewModel

@Composable
fun SignUpView(
    navigateSignIn: () -> Unit,
    navigateHome: () -> Unit,
    viewModel: SignUpViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
     SignUpContent(
         navigateToSignIn = navigateSignIn,
         effect = viewModel.effect,
         state = state,
         postIntent = viewModel ::onIntent,
         navigateHome = navigateHome

     )
}