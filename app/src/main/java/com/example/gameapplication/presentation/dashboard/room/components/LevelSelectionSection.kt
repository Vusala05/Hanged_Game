package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.room.RoomContract
import com.example.gameapplication.presentation.dashboard.room.util.DifficultyLevel

@Composable
fun LevelSelectionSection(
   selectedLevel: DifficultyLevel,
   postIntent : (RoomContract.Intent) -> Unit

){
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp10)) {
        DifficultyLevel.entries.forEach { level ->
            val isSelected = selectedLevel == level
            CustomActionBackground(
                onCLick = {
                    postIntent(RoomContract.Intent.SelectLevel(level))
                },
                modifier = Modifier.height(BaseTheme.dimens.dp37).weight(1f),
                isSelected = isSelected,
                radius = BaseTheme.dimens.cardRadius,
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Top,
                horizontalPadding = BaseTheme.dimens.dp03,
                verticalPadding = BaseTheme.dimens.dp05,
                content = {
                    Text(
                        text = level.text,
                        style = BaseTheme.textStyle.t14,
                    )

                    Spacer(modifier = Modifier.height(BaseTheme.dimens.dp03))

                    Text(
                        text = level.description,
                        style = BaseTheme.textStyle.t8,
                        maxLines = 2
                    )
                }


            )
        }
    }

}