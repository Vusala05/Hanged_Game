package com.example.gameapplication.presentation.ui.theme

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.gameapplication.presentation.ui.navigation.AppRoutes
import com.example.gameapplication.presentation.ui.navigation.MainRoutes
import com.google.firebase.auth.FirebaseAuth

@Composable
fun App(
    firebaseAuth: FirebaseAuth
) {
    MainRoutes(
        firebaseAuth = firebaseAuth,
    )

}