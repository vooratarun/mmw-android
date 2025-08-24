package com.makemywin.app.utils

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

fun <K, V> Flow<Map<K, V>>.collectAsSnapshotStateMap(coroutineScope: CoroutineScope): Map<K, V> {
    val snapshotStateMap = mutableStateMapOf<K, V>()
    coroutineScope.launch {
        collect {
            snapshotStateMap.clear()
            snapshotStateMap.putAll(it)
        }
    }
    return snapshotStateMap
}

fun <E> Flow<List<E>>.collectAsSnapshotStateList(coroutineScope: CoroutineScope): List<E> {
    val snapshotStateList = mutableStateListOf<E>()
    coroutineScope.launch {
        collect {
            snapshotStateList.clear()
            snapshotStateList.addAll(it)
        }
    }
    return snapshotStateList
}

fun <T> StateFlow<T>.collectAsState(coroutineScope: CoroutineScope): State<T> {
    val state = mutableStateOf(value)
    coroutineScope.launch {
        collect {
            state.value = it
        }
    }
    return state
}
