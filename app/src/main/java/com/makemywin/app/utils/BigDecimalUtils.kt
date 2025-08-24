package com.makemywin.app.utils

import java.math.BigDecimal

fun BigDecimal.toDisplayString(): String {
    val string = toFloat().toString()
    return if(string.endsWith(".0")){
        string.dropLast(2)
    }else{
        string
    }
}