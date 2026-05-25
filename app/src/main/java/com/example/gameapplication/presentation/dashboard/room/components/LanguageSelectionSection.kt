package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.dashboard.room.RoomContract
import com.example.gameapplication.presentation.dashboard.room.util.Language
import kotlin.enums.EnumEntries

@Composable
fun LanguageSelectionSection(
    languages: EnumEntries<Language> = Language.entries,
    selectedIndex: Int,
    postIntent: (RoomContract.Intent) -> Unit
) {
    val currentLanguage = Language.getLanguageFromIndex(selectedIndex)


    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = BaseTheme.dimens.dp20),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CustomActionBackground(
                modifier = Modifier.size(BaseTheme.dimens.dp15),
                onCLick = {
                    postIntent(RoomContract.Intent.PreviousClick)
                },
                radius = BaseTheme.dimens.dp04,
                content = {
                    Icon(
                        painter = painterResource(Drawables.prev_icon),
                        contentDescription = null,
                        modifier = Modifier.size(width = BaseTheme.dimens.dp02, height = BaseTheme.dimens.dp04)
                    )
                }
            )

            CustomActionBackground(
                modifier = Modifier
                    .height(BaseTheme.dimens.dp32)
                    .weight(1f),
                  onCLick = {},
                  isSelected = true,
                  radius = BaseTheme.dimens.cardRadius,
                  content = {
                      Text(text = currentLanguage.text,
                          style = BaseTheme.textStyle.t14.copy(fontWeight = FontWeight.W800))
                  }
              )

            CustomActionBackground(
                modifier = Modifier.size(BaseTheme.dimens.dp15),
                onCLick = {
                    postIntent(RoomContract.Intent.NextClick)
                },
                radius = BaseTheme.dimens.dp04,
                content = {
                    Icon(
                        painter = painterResource(Drawables.next_icon),
                        contentDescription = null,
                        modifier = Modifier.size(width = BaseTheme.dimens.dp02, height = BaseTheme.dimens.dp04)
                    )
                }
            )


        }

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp04))
           LanguagePageIndicator(
               totalCount = languages.size,
               selectedIndex = selectedIndex
           )




    }
}