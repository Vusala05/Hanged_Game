package com.example.gameapplication.presentation.dashboard.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gameapplication.common.components.CustomSegmentControl
import com.example.gameapplication.domain.uimodel.RoomsUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.dashboard.home.HomeContract
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun ContentPart(
    modifier: Modifier = Modifier,
    roomsList: List<RoomsUiModel>,
    selectedItem : RoomStatus,
    postIntent : (HomeContract.Intent) -> Unit,
    onStatusSelected : (RoomStatus) -> Unit,
){
    val colors = LocalColors.current
    Column(modifier = modifier.fillMaxSize()
        ,horizontalAlignment = Alignment.CenterHorizontally) {

        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp15)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painter = painterResource(Drawables.door),
                    contentDescription = null,
                    modifier = Modifier.size(BaseTheme.dimens.contentIconSize),
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(BaseTheme.dimens.dp01))
                Text(text = roomsList.size.toString(),
                    style = BaseTheme.textStyle.t12.copy(color = colors.iconColor))
            }
             CustomSegmentControl(
                 modifier = Modifier.weight(1f),
                 items = RoomStatus.entries.toList() ,
                 selectedItem = selectedItem,
                 onItemSelected = { status ->
                     onStatusSelected(status)
                 }
             )

            Icon(
                painter = painterResource(Drawables.detail),
                contentDescription = null,
                modifier = Modifier.size(BaseTheme.dimens.contentIconSize)
                    .clickable{
                        postIntent(HomeContract.Intent.OnClickInfo(visibility = true))
                    },
                tint = Color.Unspecified
            )

        }
        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp06))

        LazyColumn(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06)) {

            items(count = roomsList.size,
                key = {index -> roomsList[index].roomId} ){ index->

                val room = roomsList[index]

                RoomItem(
                    room = room,
                    status = RoomStatus.getStatusFRomServerString(room.status),
                    onRoomClick = {
                        postIntent(HomeContract.Intent.OnClickRoom(it))

            }
                )

        }



    }


}
}