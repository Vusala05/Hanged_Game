package com.example.gameapplication.presentation.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface AppRoutes : NavKey {

    sealed interface Auth : AppRoutes {

        @Serializable
        object Splash : Auth

        @Serializable
        object SignIn : Auth

        @Serializable
        object SignUp : Auth
    }


    sealed interface DashBoard : AppRoutes{

        @Serializable
        object Home : DashBoard

        @Serializable
        data class Game(val roomId : String, val userId : String, val language : String, val difficulty : String, val currentPlayersCount : Int, val maxPlayersCount : Int) : DashBoard

        @Serializable
        object History : DashBoard

        @Serializable
        object LeaderBoard : DashBoard

        @Serializable
        object CreateRoom : DashBoard
    }

}