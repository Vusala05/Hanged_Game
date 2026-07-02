package com.example.gameapplication.presentation.dashboard.game

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gameapplication.common.components.AppButton
import com.example.gameapplication.common.components.AppTextField
import com.example.gameapplication.common.components.CustomTopBar
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.game.components.ExitGameBottomSheetContent
import com.example.gameapplication.presentation.dashboard.game.components.FinalGameStatusContent
import com.example.gameapplication.presentation.dashboard.game.components.GuessNotificationList
import com.example.gameapplication.presentation.dashboard.game.components.KeyboardSection
import com.example.gameapplication.presentation.dashboard.game.components.LetterSpaceSection
import com.example.gameapplication.presentation.dashboard.game.components.LobbyBottomSheetContent
import com.example.gameapplication.presentation.dashboard.game.components.TimerProgressBar
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharedFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameContent(
    state: GameContract.State,
    postIntent: (GameContract.Intent) -> Unit,
    effect: SharedFlow<GameContract.Effect>,
    onNavigateBack : () -> Unit
){
    val colors = LocalColors.current
    val context = LocalContext.current
    val lobbySheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val exitSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    val gameFinalSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    var remainingSeconds by remember(state.currentTurnId) { mutableStateOf(30) }
    LaunchedEffect(state.currentTurnId) {
        if (state.isGameStarted) {
            remainingSeconds = 30
            while (remainingSeconds > 0) {
                delay(1000)
                remainingSeconds--
            }
        }
    }
    LaunchedEffect(effect) {
        effect.collect {
            when(it){
                is GameContract.Effect.ShowError -> {
                    Toast.makeText(context,it.message, Toast.LENGTH_SHORT).show()
                }
                is GameContract.Effect.NavigateBack -> {
                    onNavigateBack()
                }
            }
        }
    }
    Scaffold(
        topBar = {
            CustomTopBar(
                containerColor = Color(0xFF222830),
                onNavigation = {
                    Icon(
                        painter = painterResource(Drawables.back),
                        contentDescription = null,
                        modifier = Modifier
                            .size(BaseTheme.dimens.iconSize)
                            .clickable {
                                postIntent(GameContract.Intent.OnBackClickBottomSheet(visibility = true))
                            },
                        tint = Color.Unspecified
                    )
                },
                titleSection = {
                    Text(text = stringResource(Strings.leave),
                        style = BaseTheme.textStyle.t16.copy(color = colors.lightGray ))
                },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(
                        BaseTheme.dimens.dp01)) {
                        Icon(
                            painter = painterResource(Drawables.level_icon),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.iconSize),
                            tint = Color.Unspecified
                        )
                        Text(text = state.difficulty,
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText ))

                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(
                        BaseTheme.dimens.dp01)) {
                        Icon(
                            painter = painterResource(Drawables.language_icon),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.iconSize),
                            tint = Color.Unspecified
                        )
                        Text(text = state.language,
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText ))

                    }

                    Row( modifier = Modifier.clickable{
                        postIntent(GameContract.Intent.OnGroupClick(visibility = true))
                    },
                        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(
                        BaseTheme.dimens.dp01)) {
                        Icon(
                            painter = painterResource(Drawables.user_group_icon),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.iconSize),
                            tint = Color.Unspecified
                        )
                        Text(text = "${state.currentPlayersCount}/${state.maxPlayersCount}",
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText ))

                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(
                        BaseTheme.dimens.dp01)) {
                        Icon(
                            painter = painterResource(Drawables.clock),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.iconSize),
                            tint = colors.onBackgroundText
                        )
                        Text(
                            text = "${remainingSeconds}s",
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText)
                        )

                    }




                }

            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp08))

            Box(
                modifier = Modifier
                    .wrapContentWidth()
                    .background(
                        color = if (state.isMyTurn) colors.secondaryColor else Color(
                            0xFFADAFAF
                        ), RoundedCornerShape(BaseTheme.dimens.dp03)
                    )
                    .padding(horizontal = BaseTheme.dimens.dp09, vertical = BaseTheme.dimens.dp02),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text =
                        if(!state.isGameStarted) {
                            stringResource(state.statusMessage)
                        } else{
                            "${state.currentTurnName} turn"
                        },
                    color = colors.onSecondaryColor,
                    style = BaseTheme.textStyle.t12Bold
                )
            }

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp03))

            TimerProgressBar(
                totalSeconds = 30,
                isTimerRunning = state.isGameStarted,
                currentTurnId = state.currentTurnId,
                onTimeUp = {
                    //oyun qurtaranda olacaq action
                },
            )
            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp12))

            Box(
                modifier = Modifier
                    .size(
                        width = BaseTheme.dimens.gameContainerWidth,
                        height = BaseTheme.dimens.gameContainerHeight
                    )
                    .background(Color(0xFF2E3740), RoundedCornerShape(BaseTheme.dimens.dp08)),
                contentAlignment = Alignment.Center
            ) {
                Icon(painter = painterResource(if(state.isGameStarted) Drawables.hanged else Drawables.waiting),
                       contentDescription = null,
                       modifier = Modifier.size(BaseTheme.dimens.gameContainerIconWidth, BaseTheme.dimens.gameContainerIconHeight))
            }

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp35))

            LetterSpaceSection(state)

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp10))
            Box(modifier = Modifier.fillMaxWidth()) {
                GuessNotificationList(
                    notifications = state.guessedLetterNotificationList,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = BaseTheme.dimens.dp08),
                    postIntent = postIntent
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = BaseTheme.dimens.dp05),
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp05),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val buttonColor =
                    if (state.isUserReady) Color(0xFFA00100).copy(alpha = 0.5f) else Color(0xFFC40001)
                val buttonText = if (state.isUserReady) stringResource(Strings.cancel) else stringResource(Strings.ready)
                val buttonTextColor = if (state.isUserReady) colors.onSecondaryColor.copy(alpha = 0.5f) else colors.onSecondaryColor
                Box(modifier = Modifier.weight(1f)) {
                    if (!state.isGameStarted) {
                        AppButton(
                            modifier = Modifier
                                .height(BaseTheme.dimens.dp21)
                                .fillMaxWidth(),
                            text = buttonText,
                            textColor = buttonTextColor,
                            borderColor = colors.secondaryColor,
                            enabled = true,
                            buttonContainerColor = buttonColor,
                            buttonDisableContainerColor = null,
                            action = {
                                postIntent(GameContract.Intent.OnReadyUpdateClick(state.isUserReady))
                            }
                        )
                    }
                    if (state.userCanGuessWord) {
                        AppTextField(
                            value = state.guessedWord,
                            onValueChange = {
                                postIntent(GameContract.Intent.GuessWord(guessedWord = it))
                            },
                            modifier = Modifier
                                .height(BaseTheme.dimens.dp21)
                                .fillMaxWidth(),
                            placeholder = stringResource(Strings.guess_word),
                            color = colors.onSecondaryColor,
                            unselectedTextFieldColor = Color.Unspecified
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .size(BaseTheme.dimens.circleIconSize)
                        .background(
                            if (state.isGuessWordTime) Color(0xFFA00100) else Color(0xFFA00100).copy(
                                alpha = 0.5f
                            ), RoundedCornerShape(
                                BaseTheme.dimens.dp25
                            )
                        )
                        .border(
                            width = BaseTheme.dimens.dpHalf,
                            color = if (state.isGuessWordTime) colors.secondaryColor else colors.secondaryColor.copy(
                                alpha = 0.5f
                            ),
                            shape = CircleShape
                        )
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = if(state.userCanGuessWord)painterResource(Drawables.send)
                        else painterResource(Drawables.question),
                        contentDescription = null,
                        modifier = Modifier
                            .size(width = BaseTheme.dimens.questionSignWidth, height = BaseTheme.dimens.questionSignHeight)
                            .clickable{
                                postIntent(GameContract.Intent.SendGuessedWord)
                            },
                        tint = if(state.isGuessWordTime) colors.onSecondaryColor else colors.onSecondaryColor.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp06))

            KeyboardSection (
                state = state,
                onKeyClick = { keyBoardKey ->
                    postIntent(GameContract.Intent.KeyClick(keyBoardKey = keyBoardKey))
                })
            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp04))

            if(state.isLobbyBottomSheetVisible){
                ModalBottomSheet(
                    onDismissRequest ={
                        postIntent(GameContract.Intent.OnGroupClick(visibility = false))
                    },
                    containerColor = Color(0xFF2E3740),
                    sheetState = lobbySheetState,
                    shape = RoundedCornerShape(BaseTheme.dimens.dp08)
                ) {
                    LobbyBottomSheetContent(playersList = state.players, state = state,maxPlayers = state.maxPlayersCount)
                }
            }
            if(state.isExitBottomSheetVisible){
                ModalBottomSheet(
                    onDismissRequest ={
                        postIntent(GameContract.Intent.OnBackClickBottomSheet(visibility = false))
                    },
                    containerColor = Color(0xFF2E3740),
                    sheetState = exitSheetState,
                    shape = RoundedCornerShape(BaseTheme.dimens.dp08)
                ) {
                    ExitGameBottomSheetContent(
                        postIntent = postIntent,
                        onStayClick = {
                            postIntent(GameContract.Intent.OnBackClickBottomSheet(visibility = false))
                        },

                    )
                }
            }
            if(state.isGameFinalStateBottomSheetExist){
                ModalBottomSheet(
                    onDismissRequest ={},
                    containerColor = Color(0xFF2E3740),
                    sheetState = gameFinalSheetState,
                    shape = RoundedCornerShape(BaseTheme.dimens.dp08)
                ) {
                    FinalGameStatusContent(
                        state = state,
                        onExitClick = {},
                        onViewResultsClick = {}
                    )
                }
            }
        }

    }
        }




