package com.example.gameapplication.presentation.dashboard.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeView(
    navigateGame : (String, String, String, String, Int, Int)-> Unit,
    navigateCreateRoom : () -> Unit,
    navigateHistory : () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
HomeContent(
    postIntent = viewModel::onIntent,
    effect = viewModel.effect,
    state = state,
    navigateGame = { roomId,userId, difficulty,language,currentPlayersCount, maxPlayersCount ->
        navigateGame(roomId,userId,difficulty,language,currentPlayersCount, maxPlayersCount)},
    onNavigateRoomCreate = {navigateCreateRoom()},
    navigationHistory = {navigateHistory()}
)

}
