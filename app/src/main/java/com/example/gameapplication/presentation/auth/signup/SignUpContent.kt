package com.example.gameapplication.presentation.auth.signup

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.gameapplication.presentation.auth.common.components.SignContent
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun SignUpContent(
    state : SignUpContract.State,
    effect: SharedFlow<SignUpContract.Effect>,
    postIntent: (SignUpContract.Intent) -> Unit,
    navigateToSignIn : () -> Unit,
    navigateHome : () -> Unit
) {
    val isFormValid = state.email.isNotEmpty() && state.password.isNotEmpty() && state.username.isNotEmpty()
    val context = LocalContext.current
    LaunchedEffect(effect) {
        effect.collect {
            when(it){
                 SignUpContract.Effect.NavigateHome ->  navigateHome()

                is SignUpContract.Effect.ShowError -> {
                    Toast.makeText(context,it.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    SignContent(
        email = state.email,
        password = state.password,
        username = state.username,
        onEmailChange = {
            postIntent(SignUpContract.Intent.SetEmail(it))
        },
        onPasswordChange = {
            postIntent(SignUpContract.Intent.SetPassword(it))
        },
        onUsernameChange = {
            postIntent(SignUpContract.Intent.SetUsername(it))
        },
        onNavigate = {navigateToSignIn()},
        isFormValid = isFormValid,
        onSubmitWithAuth = {
            postIntent(SignUpContract.Intent.Submit)
        },
        onSubmitWithGuest = {},
        isLoading = state.isLoading,
        isSignUp = true,
    )


}