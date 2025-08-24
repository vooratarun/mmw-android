package com.makemywin.app.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

class MutableHolder<T>(initialValue: T) : Holder<T> {
    override var value: T = initialValue
}

interface Holder<T> {
    val value: T
}

@Composable
fun <T> rememberMutableHolder(value: T): MutableHolder<T> = remember {
    MutableHolder(value)
}

@Composable
fun <T> rememberHolder(value: T): Holder<T> = remember {
    MutableHolder(value)
}