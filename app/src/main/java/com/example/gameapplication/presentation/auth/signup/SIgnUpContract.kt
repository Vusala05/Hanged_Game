package com.example.gameapplication.presentation.auth.signup

object SignUpContract {

    sealed interface Intent {
        data class SetEmail (val email : String) : Intent

        data class SetPassword(val password : String ) : Intent

        data class SetUsername(val username : String) : Intent

        data object Submit : Intent

    }

    sealed interface Effect {
        data class ShowError(val message : String) : Effect
        data object NavigateHome : Effect
    }

    data class State(
        val isLoading : Boolean = false,
        val email : String = "",
        val password : String = "",
        val username : String = ""

    )


}