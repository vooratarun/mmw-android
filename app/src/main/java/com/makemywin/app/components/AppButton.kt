package com.makemywin.app.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize.Max
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.debounceClick

@Composable
private inline fun AppButtonImpl(
    crossinline onClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    elevation: ButtonElevation? = ButtonDefaults.elevation(),
    shape: Shape = MaterialTheme.shapes.small,
    border: BorderStroke? = null,
    colors: ButtonColors = ButtonDefaults.buttonColorsApp(),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    crossinline content: @Composable RowScope.() -> Unit,
) {
    Button(
        onClick = debounceClick(block = onClick),
        modifier = modifier.defaultMinSize(1.dp, 1.dp),
        enabled = enabled,
        interactionSource = interactionSource,
        elevation = elevation,
        shape = shape,
        border = border,
        colors = colors,
        contentPadding = contentPadding,
        content = {
            content()
        },
    )
}

@Composable
fun AppButton(
    onClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    elevation: ButtonElevation? = ButtonDefaults.elevation(),
    shape: Shape = MaterialTheme.shapes.small,
    border: BorderStroke? = null,
    backgroundBrush: Brush = AppGradients.Green.horizontalGradient,
    contentColor: Color = contentColorFor(backgroundColor = LocalContentColor.current),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit,
) {
    AppButtonImpl(
        onClick = onClick,
        modifier = modifier.width(Max),
        enabled = enabled,
        interactionSource = interactionSource,
        elevation = elevation,
        shape = shape,
        colors = ButtonDefaults.buttonTransparent(contentColor = contentColor),
        border = border,
        contentPadding = PaddingValues(0.dp),
        content = {
            Row(
                content = content,
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .weight(1f)
                    .alpha(if (enabled) 1f else .4f)
                    .background(backgroundBrush, shape)
                    .padding(contentPadding),
            )
        }
    )
}

@Composable
fun AppButtonOutlined(
    onClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    elevation: ButtonElevation? = null,
    shape: Shape = MaterialTheme.shapes.small,
    border: BorderStroke? = BorderStroke(
        width = 2.dp,
        brush = AppGradients.Green.horizontalGradient
    ),
    colors: ButtonColors = ButtonDefaults.buttonTransparent(
        contentColor = LocalContentColor.current
    ),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit,
) {
    AppButtonImpl(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        interactionSource = interactionSource,
        elevation = elevation,
        shape = shape,
        border = border,
        colors = colors,
        contentPadding = contentPadding,
        content = content
    )
}

@Composable
private fun ButtonDefaults.buttonTransparent(
    backgroundColor: Color = Color.Transparent,
    contentColor: Color = contentColorFor(backgroundColor = LocalContentColor.current),
    disabledBackgroundColor: Color = Color.Transparent,
    disabledContentColor: Color = contentColor,
): ButtonColors = buttonColors(
    backgroundColor = backgroundColor,
    contentColor = contentColor,
    disabledBackgroundColor = disabledBackgroundColor,
    disabledContentColor = disabledContentColor
)

@Composable
fun ButtonDefaults.buttonColorsApp(
    backgroundColor: Color = MaterialTheme.colors.secondaryVariant,
    contentColor: Color = contentColorFor(backgroundColor),
    disabledBackgroundColor: Color = backgroundColor.copy(alpha = 0.40f),
    disabledContentColor: Color = MaterialTheme.colors.onSecondary,
): ButtonColors = buttonColors(
    backgroundColor = backgroundColor,
    contentColor = contentColor,
    disabledBackgroundColor = disabledBackgroundColor,
    disabledContentColor = disabledContentColor
)

@Composable
fun ButtonDefaults.outlinedButtonColorsApp(
    backgroundColor: Color = MaterialTheme.colors.secondary.copy(alpha = .05f),
    contentColor: Color = MaterialTheme.colors.secondaryVariant,
    disabledContentColor: Color = MaterialTheme.colors.onSurface
        .copy(alpha = ContentAlpha.disabled),
): ButtonColors = buttonColors(
    backgroundColor = backgroundColor,
    contentColor = contentColor,
    disabledBackgroundColor = backgroundColor,
    disabledContentColor = disabledContentColor
)