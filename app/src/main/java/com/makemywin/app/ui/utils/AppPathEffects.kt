package com.makemywin.app.ui.utils

import androidx.compose.ui.graphics.PathEffect

object AppPathEffects {
    val dottedLine = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
}