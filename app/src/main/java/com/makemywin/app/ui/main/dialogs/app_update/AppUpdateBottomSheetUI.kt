package com.makemywin.app.ui.main.dialogs.app_update

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.components.AppButton
import com.makemywin.app.custom.LinearProgressIndicator
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.DownloadAppUpdate
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.DownloadingAppUpdate
import com.makemywin.app.ui.utils.AppGradients.Green
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun AppUpdateBottomSheetUI(
    updateStatusState: State<AppUpdateStatus>,
    startDownload: suspend (DownloadAppUpdate) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.marginScreen)
            .padding(Dimens.marginScreen),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        when (val updateStatus = updateStatusState.value) {
            is DownloadAppUpdate -> {
                Text(
                    text = "Please update the app, to continue using",
                    style = AppTypography._20.medium()
                )
                Spacer(modifier = Modifier.height(Dimens._32))

                AppButton(
                    onClick = { startDownload(updateStatus) }
                ) {
                    Text(text = "Update", style = AppTypography._14.medium())
                }
            }
            is DownloadingAppUpdate -> {
                Text(
                    text = "Downloading the update",
                    style = AppTypography._20.medium()
                )
                Spacer(modifier = Modifier.height(Dimens._32))

                val progressValue = animateFloatAsState(
                    targetValue = updateStatus.progress,
                    animationSpec = tween(durationMillis = 500, easing = LinearEasing)
                )
                Box {
                    LinearProgressIndicator(
                        progress = progressValue.value,
                        modifier = Modifier.fillMaxWidth(0.92f),
                        brush = Green.horizontalProgressGradient,
                    )
                }

            }
            else -> {}
        }

        Spacer(modifier = Modifier.height(Dimens._8))
    }

}

@Preview
@Composable
private fun AppUpdateBottomSheetUIPreview() {
    MakeMyWinTheme {
        Surface {
            AppUpdateBottomSheetUI(
                updateStatusState = rememberMutableState(value = DownloadAppUpdate("", "", false)),
                startDownload = {},
            )
        }
    }
}
@Preview
@Composable
private fun AppUpdateDownloadingBottomSheetUIPreview() {
    MakeMyWinTheme {
        Surface {
            AppUpdateBottomSheetUI(
                updateStatusState = rememberMutableState(value = DownloadingAppUpdate(.2f, false)),
                startDownload = {},
            )
        }
    }
}
