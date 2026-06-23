package com.example.gameapplication.presentation.dashboard.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import com.example.gameapplication.common.components.CustomTopBar
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.home.components.ContentPart
import com.example.gameapplication.presentation.dashboard.home.components.HeaderCardView
import com.example.gameapplication.presentation.dashboard.home.components.modalBottomSheet.HomeBottomSheetContent
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.flow.SharedFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
 onNavigateRoomCreate : () -> Unit,
 postIntent: (HomeContract.Intent) -> Unit,
 effect: SharedFlow<HomeContract.Effect>,
 state: HomeContract.State,
 navigateGame : (String,String, String, String, Int, Int) -> Unit,
 navigationHistory : () -> Unit
){
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val colors = LocalColors.current
    val context = LocalContext.current
    LaunchedEffect(effect) {
        effect.collect{
            when(it){
                is HomeContract.Effect.ShowError ->{
                    Toast.makeText(context,it.message, Toast.LENGTH_SHORT).show()

                }
                is HomeContract.Effect.NavigateGame -> {
                    navigateGame(it.roomId,it.userId,it.difficulty,it.language,it.currentPlayersCount, it.playersMaxCount)
                }
            }
        }
    }
    val annotatedString = buildAnnotatedString {
        withStyle(style = BaseTheme.textStyle.t10Medium.toSpanStyle().copy(color = colors.onBackgroundText)) {
            append(stringResource(Strings.welcome))
        }
        append(text = state.currentUserName)
    }
    Scaffold(
        modifier = Modifier.fillMaxSize().background(color = colors.background),
        topBar = {
            CustomTopBar(
                containerColor = colors.topBarColor,
                onNavigation = {
                    Icon(
                        painter = painterResource(Drawables.guest_icon),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.guestIcon),
                        tint = Color.Unspecified
                    )
                },
                titleSection = {
                    Text(text = stringResource(Strings.hanged),
                        style = BaseTheme.textStyle.t20Bold.copy(color = colors.onSecondaryColor))
                    Text(text = annotatedString)
                },
                actions = {
                    Icon(painter = painterResource(Drawables.history),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.actionIcon)
                            .clickable{
                                navigationHistory()
                            },
                        tint = Color.Unspecified)

                    Icon(painter = painterResource(Drawables.logout),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.actionIcon),
                        tint = Color.Unspecified)
                }

            )


            }

    ) { innerPadding ->

        Column(modifier = Modifier.padding(innerPadding)
            .padding(horizontal = BaseTheme.dimens.dp08, vertical = BaseTheme.dimens.dp08),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp10)) {

            HeaderCardView(
                onCreateRoomClick = onNavigateRoomCreate
            )
            if(state.filteredRooms.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(Drawables.empty_icon),
                            contentDescription = null,
                            modifier = Modifier.size(
                                width = BaseTheme.dimens.emptyIconWidth,
                                height = BaseTheme.dimens.emptyIconHeight
                            ),
                            tint = Color.Unspecified
                        )

                        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp08))

                        Text(
                            text = stringResource(Strings.empty_field_text),
                            modifier = Modifier.width(BaseTheme.dimens.emptyTextFieldWidth),
                            style = BaseTheme.textStyle.t12.copy(
                                color = colors.darkGray,
                                textAlign = TextAlign.Center
                            )
                        )

                    }
                }
            }
            else{
                ContentPart(
                   roomsList = state.filteredRooms,
                    selectedItem = state.selectedFilter,
                    onStatusSelected = { status ->
                        postIntent(HomeContract.Intent.OnFilterStatusChange(status))
                    },
                    postIntent = postIntent
                )
            }

            if(state.isBottomSheetVisible){
                ModalBottomSheet(
                    onDismissRequest ={
                        postIntent(HomeContract.Intent.OnClickInfo(visibility = false))
                    },
                    containerColor = Color(0xFF2E3740),
                    sheetState = sheetState,
                    shape = RoundedCornerShape(BaseTheme.dimens.dp08)
                ) {
                    HomeBottomSheetContent()
                }
            }

        }

    }
}