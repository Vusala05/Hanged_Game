package com.example.gameapplication.presentation.dashboard.history.util

import com.example.gameapplication.presentation.dashboard.home.util.SegmentItem
import org.w3c.dom.Text

enum class Tab( override val text : String) : SegmentItem {
    HISTORY("History"),
    LEADERBOARD("LeaderBoard")
}