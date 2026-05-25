package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.room.RoomContract
import com.example.gameapplication.presentation.ui.theme.LocalColors


@Composable
fun PlayerSelectionSection(
    selectedCount: Int,
    postIntent: (RoomContract.Intent) -> Unit
) {
    val colors = LocalColors.current
    Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF2A303C),
                    shape = RoundedCornerShape(BaseTheme.dimens.cardRadius)
                )
                .border(
                    width = BaseTheme.dimens.dpHalf,
                    color = Color(0xFF2E3641),
                    shape = RoundedCornerShape(BaseTheme.dimens.cardRadius)
                )
               .padding(horizontal = BaseTheme.dimens.dp07)
                .padding(top = BaseTheme.dimens.dp10, bottom = BaseTheme.dimens.dp15),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04),
                verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp05),
                maxItemsInEachRow = 5,
                modifier = Modifier.fillMaxWidth()
            ) {
                (1..10).forEach { count ->
                    val isSlotActive = count <= selectedCount

                    CustomActionBackground(
                        modifier = Modifier.size(
                            width = BaseTheme.dimens.playerIconWidth,
                            height = BaseTheme.dimens.playerIconHeight
                        ),
                        isSelectingPerson = true,
                        radius = BaseTheme.dimens.dp04,
                        isSelected = isSlotActive,
                        onCLick = {
                            if (count >= 2) {
                                postIntent(RoomContract.Intent.SelectMaxPlayer(count))
                            }
                        },
                        content = {
                            Icon(
                                painter = painterResource(Drawables.person_icon),
                                contentDescription = null,
                                modifier = Modifier.size(
                                    width = BaseTheme.dimens.personIconWidth,
                                    height = BaseTheme.dimens.personIconHeight
                                )
                            )
                            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp03))
                            Text(
                                text = count.toString(),
                                style = BaseTheme.textStyle.t8
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp08))
            Text(
                text = stringResource(Strings.set_player_rule),
                color = colors.onBackgroundText,
                style = BaseTheme.textStyle.t12,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
