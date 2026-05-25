package com.example.gameapplication.presentation.dashboard.room.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun CustomActionBackground(
    modifier: Modifier = Modifier,
    onCLick:  () -> Unit,
    isSelected: Boolean = false,
    isSelectingPerson : Boolean = false,
    radius: Dp,
    verticalArrangement: Arrangement.Vertical = Arrangement.Center,
    horizontalAlignment : Alignment.Horizontal = Alignment.CenterHorizontally,
    horizontalPadding: Dp = 0.dp,
    verticalPadding: Dp = 0.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = LocalColors.current

    val bgColor = if (isSelected) colors.secondaryColor.copy(alpha = 0.15f) else colors.roomItemColor
    val contentColor = if (isSelected) colors.secondaryColor else Color(0xFF9D9FA1)
    val borderColor = if (isSelected) colors.secondaryColor else Color(0xFFAEB0B2)
   Box(modifier = modifier ,contentAlignment = Alignment.TopEnd) {
       if (isSelectingPerson) {
           if (isSelected) {
               Box(contentAlignment = Alignment.TopEnd) {
                   Icon(
                       painter = painterResource(Drawables.circle),
                       contentDescription = null,
                       modifier = Modifier.size(BaseTheme.dimens.dp05),
                       tint = Color.Unspecified
                   )
               }
           }
       }
       Surface(
           color = bgColor,
           shape = RoundedCornerShape(radius),
           contentColor = contentColor,
           border = BorderStroke(0.5.dp, color = borderColor),
           modifier = Modifier
               .clickable { onCLick() }
               .fillMaxSize()

       ) {

           Column(
               modifier = Modifier
                   .padding(horizontal = horizontalPadding, vertical = verticalPadding)
                   .fillMaxSize(),
               horizontalAlignment = horizontalAlignment,
               verticalArrangement = verticalArrangement
           ) {
               content()
           }
       }
   }
}

