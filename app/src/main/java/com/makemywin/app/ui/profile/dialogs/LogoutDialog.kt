package com.makemywin.app.ui.profile.dialogs

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.R
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.utils.Dimens

@Composable
fun LogoutDialog(
    logout: suspend () -> Unit,
    onDismiss: () -> Unit,
) {
    BottomSheet(
        onDismiss = onDismiss
    ) {
        LogoutDialogUI(logout)
    }
}

@Composable
private fun LogoutDialogUI(
    logout: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(Dimens.marginScreen)) {
        Text(
            text = stringResource(id = R.string.logout_warning),
            style = AppTypography._20.medium(),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(alignment = Alignment.CenterHorizontally)
                .padding(bottom = Dimens._32)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens._16)
        ) {
            val backPressHandler = LocalOnBackPressedDispatcherOwner.current
            AppButtonOutlined(
                onClick = { backPressHandler?.onBackPressedDispatcher?.onBackPressed() },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(12.dp)
            ) {
                Text(
                    text = "No",
                    color = MaterialTheme.colors.secondaryVariant
                )
            }
            AppButtonOutlined(
                onClick = logout,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(12.dp)
            ) {
                Text(
                    text = "Yes",
                    color = MaterialTheme.colors.secondaryVariant
                )
            }
        }

    }

}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun LogoutDialogUIPreview() {
    LogoutDialogUI({

    })
}
