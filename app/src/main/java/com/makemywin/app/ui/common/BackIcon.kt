package com.makemywin.app.ui.common

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.theme.MakeMyWinTheme

val onBackPressed: () -> Unit
    @Composable
    get() = LocalOnBackPressedDispatcherOwner.current
        .let { { it?.onBackPressedDispatcher?.onBackPressed() } }

@Composable
fun BackIcon(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = onBackPressed,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = "back",
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun BackIconPreview() {
    MakeMyWinTheme {
        BackIcon()
    }
}
