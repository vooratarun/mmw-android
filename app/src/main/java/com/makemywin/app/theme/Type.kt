package com.makemywin.app.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.toFontFamily
import androidx.compose.ui.unit.sp
import com.makemywin.app.R

private val metropolisFontFamily = Font(R.font.metropolis_medium).toFontFamily()

// Set of Material typography styles to start with
val Typography = Typography(
    defaultFontFamily = metropolisFontFamily,
    h1 = TextStyle(
        fontWeight = FontWeight.Light,
        fontSize = 96.sp,
        letterSpacing = (-1.5).sp
    ),
    h2 = TextStyle(
        fontWeight = FontWeight.Light,
        fontSize = 60.sp,
        letterSpacing = (-0.5).sp
    ),
    h3 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 48.sp,
        letterSpacing = 0.sp
    ),
    h4 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 34.sp,
        letterSpacing = 0.sp
    ),
    h5 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        letterSpacing = 0.sp
    ),
    h6 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        letterSpacing = 0.sp
    ),
    subtitle1 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        letterSpacing = 0.sp
    ),
    subtitle2 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        letterSpacing = 0.sp
    ),
    body1 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        letterSpacing = 0.sp
    ),
    body2 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        letterSpacing = 0.sp
    ),
    button = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        letterSpacing = 0.sp
    ),
    caption = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        letterSpacing = 0.sp
    ),
    overline = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        letterSpacing = 0.sp
    )
)

object AppTypography {

    val _96: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h1

    val _60: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h2

    val _48: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h3

    val _34: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h4

    val _24: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h5

    val _20: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.h6

    val _16: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.body1

    val _14: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.body2

    val _12: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.caption

    val _11: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.caption

    val _10: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.overline

    val _8: TextStyle
        @ReadOnlyComposable
        @Composable
        get() = MaterialTheme.typography.overline.copy(fontSize = 8.sp)

}

fun TextStyle.bold(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.ExtraBold,
)

fun TextStyle.semiBold(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.Bold,
)

fun TextStyle.medium(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.SemiBold,
)

fun TextStyle.normal(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.Medium,
)

fun TextStyle.light(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.Normal,
)

fun TextStyle.extraLight(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.Light,
)

fun TextStyle.thin(color: Color = this.color) = copy(
    color = color,
    fontWeight = FontWeight.ExtraLight,
)
