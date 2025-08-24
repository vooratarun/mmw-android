package com.makemywin.app.ui.profile.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.debounceClick
import com.makemywin.app.utils.rememberMutableState

@Composable
fun ProfileItem(
    title: String,
    modifier: Modifier = Modifier,
    icon: Any? = null,
    onClick: suspend () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = debounceClick(block = onClick))
            .padding(horizontal = Dimens._16),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                AppImage(
                    model = icon,
                    contentDescription = "",
                    modifier = Modifier.padding(end = Dimens._16)
                )
            }
            Text(
                text = title,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = Dimens._16)
            )
            Icon(
                painter = painterResource(id = drawable.ic_next),
                contentDescription = "Next",
                modifier = Modifier.graphicsLayer {
                    rotationZ = 0f
                }
            )
        }
        Divider()
    }

}

@Composable
fun ProfileItem(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    icon: Any? = null,
) {
    var isExpanded by rememberMutableState(false)
    val arrowAngle: Float by animateFloatAsState(
        targetValue = if (isExpanded) 270f else 90f
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = { isExpanded = isExpanded.not() })
            .padding(horizontal = Dimens._16),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                AppImage(
                    model = icon,
                    contentDescription = "",
                    modifier = Modifier.padding(end = Dimens._16)
                )
            }
            Text(
                text = title,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = Dimens._16)
            )
            Icon(
                painter = painterResource(id = drawable.ic_next),
                contentDescription = "Next",
                modifier = Modifier
                    .graphicsLayer { rotationZ = arrowAngle }
            )
        }
        AnimatedVisibility(visible = isExpanded) {
            Text(
                text = description,
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .padding(bottom = Dimens._12)
            )
        }
        Divider()

    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun ProfileItemPreview() {
    MakeMyWinTheme {
        Card {
            Column {
                ProfileItem("Title",
                    icon = painterResource(id = drawable.ic_add_cash))
                ProfileItem(
                    "Title",
                    icon = painterResource(id = drawable.ic_add_cash)
                )
                ProfileItem(
                    "Title",
                    description = "adsfasd adsfasdf asdfasd fdsfadf asdfa dfasdads",
                    icon = painterResource(id = R.drawable.ic_add_cash),
                )
            }
        }
    }
}
