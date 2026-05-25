package com.example.gameapplication.presentation.auth.signin

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.gameapplication.presentation.auth.common.components.SignContent

import kotlinx.coroutines.flow.SharedFlow


@Composable
fun SignInContent(
    state : SignInContract.State,
    postIntent: (SignInContract.Intent) -> Unit,
    navigateToSignUp : () -> Unit,
    effect: SharedFlow<SignInContract.Effect>,
    navigateHome : () -> Unit
) {
    val isFormValid = state.email.isNotEmpty() && state.password.isNotEmpty()
    val context = LocalContext.current
    LaunchedEffect(effect) {
        effect.collect {
            when(it){
                is SignInContract.Effect.NavigateHome -> {
                    navigateHome()
                }
                is SignInContract.Effect.ShowError -> {
                    Toast.makeText(context,it.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    SignContent(
        email = state.email,
        password = state.password,
        onEmailChange = {
            postIntent(SignInContract.Intent.SetEmail(it))
        },
        onPasswordChange = {
            postIntent(SignInContract.Intent.SetPassword(it))
        },
        onNavigate = {navigateToSignUp()},
        isFormValid = isFormValid,
        onSubmitWithAuth = {
            postIntent(SignInContract.Intent.Submit)
        },
        onSubmitWithGuest = {
            postIntent(SignInContract.Intent.SubmitWithGuest)
        },
        isLoading = state.isSubmitLoading,
        isSignUp = false,
        onUsernameChange = {}
    )


}