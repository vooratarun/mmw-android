package com.makemywin.app.animationUtils

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically

val slideInFromBottom = slideInVertically(
    animationSpec = tween(
        durationMillis = 300,
        easing = LinearOutSlowInEasing
    ),
    initialOffsetY = {100}
)

val slideOutToBottom = slideOutVertically (
    animationSpec = tween(
        durationMillis = 300,
        easing = LinearEasing
    ),
    targetOffsetY = {100}
)