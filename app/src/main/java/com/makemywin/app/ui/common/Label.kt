package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.normal
import com.makemywin.app.utils.Dimens

@Composable
fun Label(
    text: String,
    dotColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .size(Dimens._4)
                .background(dotColor, CircleShape)
        )
        Spacer(modifier = Modifier.width(Dimens._4))
        Text(
            text = text,
            style = AppTypography._10.normal(),
        )
    }
}

@Composable
fun LabelLarge(
    text: String,
    dotColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .size(Dimens._8)
                .background(dotColor, CircleShape)
        )
        Spacer(modifier = Modifier.width(Dimens._12))
        Text(
            text = text,
            style = AppTypography._14.normal(),
        )
    }
}