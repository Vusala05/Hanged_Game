package com.example.gameapplication.common.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.home.util.SegmentItem
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun <T : SegmentItem> CustomSegmentControl(
    modifier: Modifier = Modifier,
    items : List<T>,
    selectedItem : T,
    onItemSelected : (T) -> Unit
    ){
    val colors = LocalColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.SegmentLabelHeight)
            .background(
                color = colors.roomItemColor,
                shape = RoundedCornerShape(BaseTheme.dimens.segmentLabelRadius)
            )
            .border(width = 0.3.dp, color = Color.DarkGray,
                shape = RoundedCornerShape(BaseTheme.dimens.segmentLabelRadius)),
           //.padding(BaseTheme.dimens.dp02),
        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp07),
        verticalAlignment = Alignment.CenterVertically
    ){
        items.forEach { item ->
            val isSelected = selectedItem==item

            val backgroundColor by animateColorAsState(
                targetValue = if (isSelected) colors.onSecondaryColor else Color.Transparent
            )

            val textColor by animateColorAsState(
                targetValue = if(isSelected) colors.background else colors.onSecondaryColor
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(
                        color = backgroundColor,
                        shape = RoundedCornerShape(BaseTheme.dimens.segmentLabelRadius)
                    )
                    .clickable{onItemSelected(item)},
                contentAlignment = Alignment.Center
            ){
                Text(text = item.text,
                    style = BaseTheme.textStyle.t14,
                    color = textColor)
            }
        }
    }

}