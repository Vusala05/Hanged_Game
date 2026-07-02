package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun LetterSpaceSection(
    state : GameContract.State
) {
    val colors = LocalColors.current
    val repeatedCount = if(state.isGameStarted) state.wordLength else 7
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp08, alignment = Alignment.CenterHorizontally),
        contentPadding = PaddingValues(horizontal = BaseTheme.dimens.dp21)
    ) {
        items(repeatedCount) { index ->
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(
                BaseTheme.dimens.dp02)) {
                Text(
                    text =  if(state.discoveredWord.isNotEmpty() && state.discoveredWord[index]!="_")
                                state.discoveredWord[index].uppercase() else "",
                    style = BaseTheme.textStyle.t32,
                    color = colors.onSecondaryColor
                        )


                Box(
                    modifier = Modifier
                        .width(BaseTheme.dimens.dp14)
                        .height(BaseTheme.dimens.dpHalf)
                        .background(colors.onBackgroundText)
                )
            }
        }
    }
}