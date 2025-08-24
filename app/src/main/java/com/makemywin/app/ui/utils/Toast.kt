@file:OptIn(ExperimentalTime::class)

package com.makemywin.app.ui.utils

import android.widget.Toast
import com.makemywin.app.app.MakeMyWinApp
import com.makemywin.app.utils.applicationScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.time.ExperimentalTime
import kotlin.time.TimeSource

private var toastTimeMark = TimeSource.Monotonic.markNow()

fun showToast(message: String) {
    applicationScope.launch(Dispatchers.Main) {
        Toast.makeText(MakeMyWinApp.instance, message, Toast.LENGTH_SHORT).show()
        toastTimeMark = TimeSource.Monotonic.markNow()
    }
}