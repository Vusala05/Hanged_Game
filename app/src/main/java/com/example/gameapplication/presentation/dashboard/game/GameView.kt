package com.example.gameapplication.presentation.dashboard.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun GameView(
    onBack : () -> Unit,
    viewModel: GameViewModel = hiltViewModel(),
    roomId : String,
    userId : String,
    difficulty : String,
    language : String,
    currentPlayersCount : Int,
    maxPlayersCount : Int
    ){
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.onIntent(GameContract.Intent.LoadInitialState(roomId = roomId, userId = userId, language = language,
            difficulty = difficulty, currentPlayersCount = currentPlayersCount, maxPlayersCount = maxPlayersCount))
    }
      GameContent(
          state = state,
          effect = viewModel.effect,
          postIntent = viewModel::onIntent,
          onNavigateBack = {onBack()}
      )
}