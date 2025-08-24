package com.makemywin.app.ui.my_matches.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import com.makemywin.app.R.drawable
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.utils.Dimens

@Composable
fun MatchItemTop(
    format: String,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.Green20)
            .padding(vertical = Dimens._8, horizontal = Dimens._12),
    ) {
        Text(
            text = format,
            style = AppTypography._12,
            modifier = Modifier.weight(1f)
        )

        Image(
            painter = painterResource(id = drawable.ic_right_arrow_dark),
            contentDescription = "selector",
            colorFilter = ColorFilter.tint(AppColors.Gray80)
        )

    }
}