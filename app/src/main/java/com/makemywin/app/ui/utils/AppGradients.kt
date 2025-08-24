package com.makemywin.app.ui.utils

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.makemywin.app.theme.AppColors

object AppGradients {
    object Green {
        val horizontalGradient: Brush
            @Composable
            get() = Brush.horizontalGradient(
                listOf(
                    AppColors.Green95,
                    MaterialTheme.colors.secondaryVariant,

                    )
            )

        val horizontalProgressGradient: Brush
            @Composable
            get() = Brush.horizontalGradient(
                listOf(
                    AppColors.Green70,
                    AppColors.Green90,
                )
            )

        val crossGradient: Brush
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(
                    MaterialTheme.colors.secondaryVariant,
                    AppColors.Green95
                ),
                start = Offset(0.0f, 0.0f),
                end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
            )
    }

    object Gray {
        val horizontalGradient: Brush
            @Composable
            get() = Brush.verticalGradient(
                listOf(
                   AppColors.ColoredGray60,
                    AppColors.ColoredGray40,
                )
            )

    }

    object Orange {
        val horizontalGradient: Brush
            @Composable
            get() = Brush.horizontalGradient(
                listOf(
                    Color(0xffff819c),
                    Color(0xffffbb28),
                )
            )
    }
}
