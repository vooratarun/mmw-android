package com.makemywin.app.utils

import com.makemywin.app.ui.utils.showToast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.*
import timber.log.Timber

sealed class TaskState<out V> {
    object Idle : TaskState<Nothing>()
    object Loading : TaskState<Nothing>()
    data class Success<out T>(val data: T) : TaskState<T>()
    data class Error(val error: Throwable) : TaskState<Nothing>()
}

fun <V> TaskState<V>.getDataOrNull(): V? {
    return if (this is TaskState.Success) {
        data
    } else {
        null
    }
}

inline fun <T : Any> taskStateFlow(
    start: TaskStart = TaskStart.Eagerly,
    crossinline block: suspend () -> T,
): Flow<TaskState<T>> {
    return Task(start = start, block = { block() }).taskStateFlow
}

fun <T : Any> Flow<TaskState<T>>.stateIn(
    scope: CoroutineScope,
    started: SharingStarted = SharingStarted.Eagerly,
) = stateIn(scope, started, TaskState.Loading)

fun <T : Any> Flow<T>.asTaskState(): Flow<TaskState<T>> = map<T, TaskState<T>> {
    TaskState.Success(it)
}.onStart {
    emit(TaskState.Loading)
}.catch {
    emit(TaskState.Error(it))
}

inline fun <T, R> Flow<TaskState<T>>.mapOnSuccess(
    crossinline transform: suspend (value: T) -> R,
): Flow<TaskState<R>> = map {
    when (it) {
        is TaskState.Success -> {
            TaskState.Success(transform(it.data))
        }
        is TaskState.Error -> {
            it
        }
        is TaskState.Loading -> {
            it
        }
        is TaskState.Idle -> {
            it
        }
    }
}

fun <T : Any> Flow<TaskState<T>>.unWrapTaskState() = transform {
    if (it is TaskState.Success) {
        emit(it.data)
    }
}

fun <T : Any> Flow<TaskState<T>>.onEachErrorShowToast() = onEach {
    if (it is TaskState.Error) {
        val throwable = it.error
        if (throwable is DisplayException) {
            showToast(throwable.message ?: "Something went wrong")
        }
        Timber.e(throwable)
    }
}

