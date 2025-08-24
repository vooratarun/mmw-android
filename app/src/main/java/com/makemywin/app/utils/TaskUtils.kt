package com.makemywin.app.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combineTransform
import kotlinx.coroutines.flow.stateIn

fun combineRefreshing(vararg flows: Flow<Boolean>): Flow<Boolean> =
    combineTransform(flows = flows) { array ->
        emit(array.all { it })
    }

fun Flow<Boolean>.stateIn(coroutineScope: CoroutineScope): StateFlow<Boolean> =
    stateIn(
        scope = coroutineScope,
        started = SharingStarted.Lazily,
        initialValue = false
    )
