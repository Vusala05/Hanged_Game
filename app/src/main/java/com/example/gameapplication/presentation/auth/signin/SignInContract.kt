package com.example.gameapplication.presentation.auth.signin

import com.example.gameapplication.presentation.auth.signup.SignUpContract

object SignInContract {

    sealed interface Intent {

        data class SetEmail (val email : String) : Intent

        data class SetPassword(val password : String ) : Intent

        data object Submit : Intent

        data object SubmitWithGuest : Intent


    }

    sealed interface Effect {
        data class ShowError(val message : String) : Effect
        data object NavigateHome : Effect
    }

    data class State(
        val isSubmitLoading : Boolean = false,
        val isGuestLoading : Boolean = false,
        val email : String = "",
        val password : String = "",

    )
}