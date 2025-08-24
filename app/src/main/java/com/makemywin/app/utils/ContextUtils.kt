package com.makemywin.app.utils

import android.content.Context
import android.content.ContextWrapper
import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalContext

@ReadOnlyComposable
@Composable
fun getActivity(): ComponentActivity {
    var context: Context = LocalContext.current
    while (context !is ComponentActivity) {
        if (context is ContextWrapper) {
            context = context.baseContext
        } else {
            throw IllegalStateException("Cannot find ComponentActivity")
        }
    }
    return context
}