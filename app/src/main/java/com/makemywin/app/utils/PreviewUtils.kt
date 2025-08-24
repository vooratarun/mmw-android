package com.makemywin.app.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.makemywin.app.utils.TaskState.Success

@Composable
fun <T> rememberTaskStateSuccess(value: T): MutableState<TaskState<T>> =
    rememberMutableState(Success(value))

@Composable
fun <T> rememberMutableState(value: T): MutableState<T> =
    remember { mutableStateOf(value) }
