package com.example.gameapplication.presentation.dashboard.home.util



enum class RoomStatus( override val text: String, val code : Int) : SegmentItem {
    WAITING("Waiting", 0),
    PLAYING("Playing",1),
    FULL("Full",2);

    companion object{
        fun getStatusFRomServerString(serverStatus : String?) : RoomStatus{
          return when(serverStatus?.lowercase()){
               "waiting" -> WAITING
               "game" -> PLAYING
               "full" -> FULL
                else -> WAITING
          }
        }
    }
}