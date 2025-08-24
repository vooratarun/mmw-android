package com.makemywin.app.utils

import com.makemywin.app.ui.utils.showToast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.transform
import timber.log.Timber

interface TaskRequest<T> {
    fun refresh()
}

interface TaskResponse<T> {
    val isRunningFlow: StateFlow<Boolean>
    val taskStateFlow: Flow<TaskState<T>>
}

open class Task<T>(
    start: TaskStart = TaskStart.Eagerly,
    private val block: suspend () -> T,
) : TaskRequest<T>, TaskResponse<T> {

    private val refreshChannel = MutableSharedFlow<Unit>(
        replay = 1,
        onBufferOverflow = BufferOverflow.DROP_LATEST
    ).apply {
        if (start == TaskStart.Eagerly) {
            tryEmit(Unit)
        }
    }

    private val _isRunningFlow = MutableStateFlow(false)
    override val isRunningFlow = _isRunningFlow.asStateFlow()

    private var hasLoadedData = false

    override val taskStateFlow: Flow<TaskState<T>> = refreshChannel.transform {
        _isRunningFlow.value = true
        try {
            if (!hasLoadedData) {
                emit(TaskState.Loading)
            }
            emit(TaskState.Success(block()))
            hasLoadedData = true
        } catch (e: Exception) {
            Timber.e(e)
            if(!hasLoadedData){
                emit(TaskState.Error(e))
            }
            if (e is DisplayException) {
                showToast(e.message ?: "Something went wrong")
            }
        } finally {
            _isRunningFlow.value = false
        }
    }.flowOn(Dispatchers.Default)

    override fun refresh() {
        refreshChannel.tryEmit(Unit)
    }
}

enum class TaskStart {
    Lazy, Eagerly
}

fun <T> Task<T>.asTaskResponse(): TaskResponse<T> = this
