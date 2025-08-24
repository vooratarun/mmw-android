package com.makemywin.app.ui.common

import androidx.compose.material.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.utils.Dimens

@Composable
fun AppDivider(
    thickness: Dp = Dimens._1,
    color: Color = AppColors.Gray20
) {
    Divider(thickness = thickness, color = color)
}

@Preview
@Composable
fun AppDividerPreview(){
    MakeMyWinTheme {
        AppDivider(
            Dimens._1
        )
    }
}