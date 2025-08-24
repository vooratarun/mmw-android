package com.makemywin.app.utils

fun String.uppercaseFirstLetter(): String {
    if(isBlank()) return this
    return "${this[0].uppercase()}${substring(1)}"
}