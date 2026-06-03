package com.example.gameapplication.presentation.dashboard.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun GameView(
    onBack : () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
    ){
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        //viewModel.onIntent(GameContract.Intent.GetGameId())
    }
      GameContent(
          state = state,
          effect = viewModel.effect,
          postIntent = viewModel::onIntent
      ){}
}