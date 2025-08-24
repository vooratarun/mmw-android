package com.makemywin.app.ui.create_team.select_players.dialogs

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.LocalContentColor
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BottomButtons
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.ui.common.onBackPressed
import com.makemywin.app.utils.Dimens

@Composable
fun ResetTeamDialog(
    onResetTeamClick: suspend () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BottomSheet(
        onDismiss = onDismiss,
        modifier = modifier,
    ) {

        Text(
            text = stringResource(string.reset_confirmation),
            style = AppTypography._16.medium(),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = Dimens.marginScreen)
        )
        Spacer(modifier = Modifier.height(Dimens._16))
        AppImage(
            model = painterResource(id = R.drawable.ic_reset_confirmation),
            contentDescription = "Reset",
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(Dimens._16))
        Text(
            text = stringResource(string.reset_warning),
            style = AppTypography._12.medium(color = LocalContentColor.current.copy(alpha = .7f)),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        val backPress = onBackPressed
        BottomButtons(
            positiveButtonText = stringResource(string.no_create_team),
            onPositiveButtonClick = backPress,
            negativeButtonText = stringResource(string.yes_reset_team),
            onNegativeButtonClick = {
                onResetTeamClick()
                backPress()
            },
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ResetTeamDialogPreview() {
    MakeMyWinTheme {
        ResetTeamDialog(
            onResetTeamClick = {},
            onDismiss = {}
        )
    }
}