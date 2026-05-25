package com.example.gameapplication.presentation.dashboard.room

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RoomView(
    onBack : () -> Unit,
    viewModel: RoomViewModel = hiltViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()
    RoomContent(
        navigateBack = {onBack()},
        postIntent = viewModel::onIntent,
        effect = viewModel.effect,
        state = state

    )

}