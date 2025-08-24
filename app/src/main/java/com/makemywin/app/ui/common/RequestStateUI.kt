package com.makemywin.app.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import com.makemywin.app.utils.TaskState

@Composable
inline fun <T> TaskState<T>.Render(
    crossinline onError: @Composable (Throwable) -> Unit = {},
    crossinline onLoading: @Composable () -> Unit = {},
    crossinline onSuccess: @Composable (T) -> Unit,
) {
    when (this) {
        is TaskState.Success -> onSuccess(data)
        is TaskState.Error -> onError(error)
        is TaskState.Loading -> onLoading()
        is TaskState.Idle -> {}
    }
}

@Composable
inline fun <T> State<TaskState<T>>.Render(
    crossinline onError: @Composable (Throwable) -> Unit = {},
    crossinline onLoading: @Composable () -> Unit = {},
    crossinline onSuccess: @Composable (T) -> Unit,
) {
    value.Render(
        onError = onError,
        onLoading = onLoading,
        onSuccess = onSuccess
    )
}
