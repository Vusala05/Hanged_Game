package com.example.gameapplication.presentation.dashboard.home.components

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import com.example.gameapplication.presentation.dashboard.home.util.getStatusColor
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable

fun RoomItem(
    modifier: Modifier = Modifier,
    room : RoomsUiModel,
    status: RoomStatus,
    onRoomClick: (RoomsUiModel) -> Unit,
) {
    val context  = LocalContext.current
    val colors = LocalColors.current
    val (btnBg, btnText) = getStatusColor(status, colors)

    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(BaseTheme.dimens.cardRadius),
        colors = CardDefaults.cardColors(
            containerColor = colors.roomItemColor
        ),
        border = BorderStroke(1.dp, Color.DarkGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BaseTheme.dimens.dp08, vertical = BaseTheme.dimens.dp06),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column (
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp03),
                modifier = Modifier.weight(1f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(
                             if (status == RoomStatus.WAITING)
                                 Drawables.clock
                                 else if(status == RoomStatus.PLAYING) Drawables.game_icon
                                 else Drawables.user_group
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(BaseTheme.dimens.iconSize),
                        tint = Color.Unspecified
                    )
                    Spacer(modifier = Modifier.width(BaseTheme.dimens.dp04))
                    Text(
                        text = room.roomName,
                        style = BaseTheme.textStyle.t18.copy(color = colors.onSecondaryColor)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04)) {

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painter = painterResource(Drawables.user_group_icon), contentDescription = null, modifier = Modifier.size(
                                BaseTheme.dimens.iconSize), tint = colors.onBackgroundText)
                            Spacer(modifier = Modifier.width(BaseTheme.dimens.dp01))
                            Text(text = "${room.playerCount}/${room.maxPlayers}", style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText))
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painter = painterResource(Drawables.clock), contentDescription = null, modifier = Modifier.size(
                                BaseTheme.dimens.iconSize), tint = colors.onBackgroundText)
                            Spacer(modifier = Modifier.width(BaseTheme.dimens.dp01))
                            Text(text = room.createdAt,style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painter = painterResource(Drawables.level_icon), contentDescription = null, modifier = Modifier.size(
                                BaseTheme.dimens.iconSize), tint = colors.onBackgroundText)
                            Spacer(modifier = Modifier.width(BaseTheme.dimens.dp01))
                            Text(text = room.difficulty,style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(painter = painterResource(Drawables.language_icon), contentDescription = null, modifier = Modifier.size(
                                BaseTheme.dimens.iconSize), tint = colors.onBackgroundText)
                            Spacer(modifier = Modifier.width(BaseTheme.dimens.dp01))
                            Text(text = room.language,style = BaseTheme.textStyle.t12.copy(color = colors.onBackgroundText))
                        }
                    }
                }


            Button(
                onClick = {

                    if (status == RoomStatus.WAITING) {
                        onRoomClick(room)
                    }
                          },
                colors = ButtonDefaults.buttonColors(
                    containerColor = btnBg,
                    contentColor = btnText
                ),
                shape = RoundedCornerShape(BaseTheme.dimens.dp03),
                modifier = Modifier
                    .height(BaseTheme.dimens.dp12)
                    .wrapContentWidth(),
                contentPadding = PaddingValues(vertical = BaseTheme.dimens.dp02, horizontal = BaseTheme.dimens.dp05)
            ) {
                Text(
                    text = status.text,
                    style = BaseTheme.textStyle.t12Bold
                )
            }
        }
    }
}