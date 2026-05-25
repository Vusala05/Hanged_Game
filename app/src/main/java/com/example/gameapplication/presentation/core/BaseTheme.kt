package com.example.gameapplication.presentation.core

import com.example.gameapplication.presentation.core.constants.BaseTextStyle
import com.example.gameapplication.presentation.core.constants.Dimens

abstract class BaseTheme {

    companion object{
        val dimens : Dimens
            get() = Dimens

        val textStyle : BaseTextStyle
            get() = BaseTextStyle


    }
}
