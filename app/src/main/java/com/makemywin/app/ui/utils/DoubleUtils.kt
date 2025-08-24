package com.makemywin.app.ui.utils

import kotlin.math.roundToInt

fun Double.roundToTwoDecimal(): Double {
    return (this * 100).roundToInt() / 100.0
}