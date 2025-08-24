package com.makemywin.app.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PagerIndicator(
    selectedIndex: Int,
    count: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) {
            val color = LocalContentColor.current.copy(if (it == selectedIndex) .6f else 1f)
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .background(color = color, shape = CircleShape)
            )
        }

    }
}
@Preview
@Composable
fun Preivew() {
    PagerIndicator(
        selectedIndex = 1,
        count =10,
    )
}

