package com.makemywin.app.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.makemywin.app.ui.utils.MutableHolder
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
inline fun debounceClick(
    debounceMillis: Long = 2000,
    crossinline block: suspend () -> Unit,
): () -> Unit {
    val jobHolder: MutableHolder<Job?> = remember {
        MutableHolder(null)
    }
    val coroutineScope = rememberCoroutineScope()
    return {
        if (jobHolder.value == null) {
            jobHolder.value = coroutineScope.launch {
                safeTry(block = block)
                delay(debounceMillis)
                jobHolder.value = null
            }
        }
    }
}