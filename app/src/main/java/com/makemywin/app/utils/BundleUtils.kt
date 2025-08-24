package com.makemywin.app.utils

import android.os.Bundle
import android.util.ArrayMap

fun Bundle.toMap() = buildMap {
    keySet().forEach { key ->
        put(key, this@toMap.get(key) ?: return@forEach)
    }
}

fun Bundle.toMutableMap(): MutableMap<String, Any> = ArrayMap<String, Any>().apply {
    keySet().forEach { key ->
        put(key, this@toMutableMap.get(key) ?: return@forEach)
    }
}