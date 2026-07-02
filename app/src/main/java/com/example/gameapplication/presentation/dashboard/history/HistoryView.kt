package com.example.gameapplication.presentation.dashboard.history

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.gameapplication.presentation.dashboard.game.GameViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun HistoryView(
    onBack : () -> Unit,
    viewModel: HistoryViewModel = hiltViewModel(),
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    HistoryContent(
        state = state,
        effect = viewModel.effect,
        postIntent = viewModel::onIntent
    ) {
        onBack()
    }

}