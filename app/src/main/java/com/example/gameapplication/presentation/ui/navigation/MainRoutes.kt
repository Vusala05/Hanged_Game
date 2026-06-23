package com.example.gameapplication.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.gameapplication.presentation.auth.signin.SignInView
import com.example.gameapplication.presentation.auth.signup.SignUpView
import com.example.gameapplication.presentation.auth.splash.SplashView
import com.example.gameapplication.presentation.dashboard.game.GameView
import com.example.gameapplication.presentation.dashboard.history.HistoryView
import com.example.gameapplication.presentation.dashboard.home.HomeView
import com.example.gameapplication.presentation.dashboard.room.RoomView
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MainRoutes(
    firebaseAuth: FirebaseAuth,
){
    val currentUser = firebaseAuth.currentUser
    val startDestination = if(currentUser==null) AppRoutes.Auth.Splash else AppRoutes.DashBoard.Home
    val backStack = remember { mutableStateListOf<AppRoutes>(startDestination) }
    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<AppRoutes.Auth.SignIn> {
                SignInView(
                    navigateSignUp = {backStack.add(AppRoutes.Auth.SignUp)},
                    navigateHome = {backStack.add(AppRoutes.DashBoard.Home)}
                )
            }
            entry<AppRoutes.Auth.SignUp>{
                SignUpView(
                    navigateSignIn = {backStack.add(AppRoutes.Auth.SignIn)},
                    navigateHome = {backStack.add(AppRoutes.DashBoard.Home)}
                )
            }
            entry<AppRoutes.Auth.Splash> {
                SplashView(
                    navigateSignIn = {backStack.add(AppRoutes.Auth.SignIn)}
                )
            }
           entry<AppRoutes.DashBoard.Home> {
               HomeView(
                   navigateGame = { roomId,userId, language,difficulty,currentPlayersCount, maxPlayersCount  ->
                       backStack.add(AppRoutes.DashBoard.Game(roomId,userId,language,difficulty, currentPlayersCount,maxPlayersCount))
                                  },
                   navigateHistory = {backStack.add(AppRoutes.DashBoard.History)},
                   navigateCreateRoom = {backStack.add(AppRoutes.DashBoard.CreateRoom)}
               )
           }
            entry<AppRoutes.DashBoard.Game> { args ->
                GameView(
                    onBack = {backStack.removeLastOrNull()},
                    userId = args.userId,
                    roomId = args.roomId,
                    difficulty = args.difficulty,
                    language = args.language,
                    currentPlayersCount = args.currentPlayersCount,
                    maxPlayersCount = args.maxPlayersCount
                )
            }
            entry<AppRoutes.DashBoard.CreateRoom> {
                RoomView(
                    onBack = { backStack.removeLastOrNull() }
                )
            }
            entry<AppRoutes.DashBoard.History> {
                HistoryView(
                    onBack = {backStack.removeLastOrNull()}
                )
            }

    }
    )




}