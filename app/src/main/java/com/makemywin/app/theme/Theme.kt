package com.makemywin.app.theme

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Shapes
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat

@SuppressLint("ConflictingOnColor")
private val LightColorScheme = lightColors(
    primary = AppColors.Black,
    primaryVariant = AppColors.Black,
    secondary = AppColors.Green80,
    secondaryVariant = AppColors.Green90,
    background = AppColors.Green10,
    surface = AppColors.White,
    error = AppColors.Red,
    onPrimary = AppColors.Green10,
    onSecondary = AppColors.Black,
    onBackground = AppColors.BlackLight,
    onSurface = AppColors.Black,
    onError = AppColors.White

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

val Shapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun MakeMyWinTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            (view.context as Activity).window.statusBarColor = colorScheme.primary.toArgb()
            ViewCompat.getWindowInsetsController(view)?.isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colors = LightColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}