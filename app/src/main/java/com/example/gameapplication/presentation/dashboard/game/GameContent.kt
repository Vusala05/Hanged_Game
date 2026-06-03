package com.example.gameapplication.presentation.dashboard.game

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.gameapplication.common.components.CustomTopBar
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.home.HomeContract
import com.example.gameapplication.presentation.ui.theme.LocalColors
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun GameContent(
    state: GameContract.State,
    postIntent: (GameContract.Intent) -> Unit,
    effect: SharedFlow<GameContract.Effect>,
    onNavigateBack : () -> Unit
){
    val colors = LocalColors.current
    val context = LocalContext.current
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
                            .clickable{
                                onNavigateBack()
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
                        //Api la gelen
                        Text(text = stringResource(Strings.easy),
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
                        //Api la gelen
                        Text(text = "En",
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText ))

                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(
                        BaseTheme.dimens.dp01)) {
                        Icon(
                            painter = painterResource(Drawables.user_group_icon),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.iconSize),
                            tint = Color.Unspecified
                        )
                        //Api la gelen
                        Text(text = "4/4",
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
                        //Api la gelen
                        Text(text = "30s",
                            style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText ))

                    }




                }

            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

        }

    }

}
