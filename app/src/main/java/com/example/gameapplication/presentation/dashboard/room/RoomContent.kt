package com.example.gameapplication.presentation.dashboard.room

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.gameapplication.common.components.AppTextField
import com.example.gameapplication.common.components.CustomTopBar
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.room.components.ContentSection
import com.example.gameapplication.presentation.dashboard.room.components.LanguageSelectionSection
import com.example.gameapplication.presentation.dashboard.room.components.LevelSelectionSection
import com.example.gameapplication.presentation.dashboard.room.components.PlayerSelectionSection
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun RoomContent(
    navigateBack : () -> Unit,
    postIntent: (RoomContract.Intent) -> Unit,
    effect: SharedFlow<RoomContract.Effect>,
    state: RoomContract.State,
) {
    val colors = LocalColors.current
    val context = LocalContext.current
    LaunchedEffect(effect) {
        effect.collect(){
            when(it){
                is RoomContract.Effect.ShowError -> {
                    Toast.makeText(context,it.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize().background(color = colors.background),
        topBar = {
            CustomTopBar(
                containerColor = colors.topBarColor,
                onNavigation = {
                    Icon(
                        painter = painterResource(Drawables.create_icon),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.guestIcon),
                        tint = Color.Unspecified
                    )
                },
                titleSection = {
                    Text(
                        text = stringResource(Strings.create_new_room),
                        style = BaseTheme.textStyle.t16.copy(color = colors.onSecondaryColor)
                    )
                },
                actions = {
                    Icon(
                        painter = painterResource(Drawables.exit),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.exitIconSize)
                            .clickable {
                                navigateBack()
                            },
                        tint = Color.Unspecified
                    )

                }
            )
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(colors.background)
                .padding(vertical = BaseTheme.dimens.dp10, horizontal = BaseTheme.dimens.dp08),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp10)
        ) {

            ContentSection(title = stringResource(Strings.room_name), isInputRequired = true) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    AppTextField(
                        value = state.roomName,
                        onValueChange = {
                            postIntent(RoomContract.Intent.SetRoomName(it))
                        },
                        placeholder = stringResource(Strings.enter_room_name),
                        unselectedTextFieldColor = Color(0xFF2A303C),
                        color = colors.onBackgroundText
                    )
                    Spacer(modifier = Modifier.height(BaseTheme.dimens.dp02))
                    Text(
                        "${state.roomName.length}${stringResource(Strings.max_character)}",
                        textAlign = TextAlign.End,
                        style = BaseTheme.textStyle.t8,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
                    ContentSection(title = stringResource(Strings.max_players)) {
                        PlayerSelectionSection(
                            selectedCount = state.maxPlayers,
                            postIntent = postIntent
                        )
                    }



            ContentSection(title = stringResource(Strings.language)) {
                LanguageSelectionSection(
                    selectedIndex = state.selectedLanguageIndex,
                    postIntent = postIntent
                )
            }

            ContentSection(title = stringResource(Strings.difficulty)) {
                LevelSelectionSection(
                    selectedLevel = state.selectedDifficulty,
                    postIntent = postIntent
                )
            }
        }
    }
}