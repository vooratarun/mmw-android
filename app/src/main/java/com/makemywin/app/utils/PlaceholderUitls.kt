package com.makemywin.app.utils

import androidx.compose.material.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material.placeholder
import com.google.accompanist.placeholder.material.shimmer

@Composable
fun Modifier.shimmer(visible: Boolean) = this.placeholder(
    visible = visible,
    color = LocalContentColor.current,
    highlight = PlaceholderHighlight.shimmer()
)