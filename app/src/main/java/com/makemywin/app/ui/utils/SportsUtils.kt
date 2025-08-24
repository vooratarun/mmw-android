package com.makemywin.app.ui.utils

import com.makemywin.app.R.drawable

fun getSportsIcon(sportsId: Int): Int {
    return when(sportsId){
        1 -> drawable.ic_cricket_bat
        2 -> drawable.ic_football
        else -> { drawable.ic_cricket_bat }
    }
}