package com.example.gameapplication.presentation.dashboard.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.gameapplication.presentation.ui.navigation.AppRoutes

@Composable
fun HomeView(
    navigateGame : (String, String)-> Unit,
    navigateCreateRoom : () -> Unit,
    navigateHistory : () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
HomeContent(
    postIntent = viewModel::onIntent,
    effect = viewModel.effect,
    state = state,
    navigateGame = { navigateGame("","")},
    onNavigateRoomCreate = {navigateCreateRoom()},
    navigationHistory = {navigateHistory()}
)

}
