package com.makemywin.app.utils

import timber.log.Timber

fun log(message: String, tag: String = "asgasdfglkjsf") {
    Timber.tag(tag).e(message)
}