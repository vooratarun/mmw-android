package com.makemywin.app.ui.deposit.deposit_status

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec.RawRes
import com.airbnb.lottie.compose.rememberLottieComposition
import com.makemywin.app.R.drawable
import com.makemywin.app.R.raw
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.ui.common.onBackPressed
import com.makemywin.app.utils.Dimens

@Composable
fun DepositFailedBottomSheet(
    onDismiss: () -> Unit,
    openTransactionHistory: () -> Unit,
) {
    BottomSheet(
        onDismiss = onDismiss,
        sheetBackgroundColor = MaterialTheme.colors.background
    ) {
        DepositFailedBottomSheetUI(
            openTransactionHistory = openTransactionHistory
        )
    }
}

@Composable
fun DepositFailedBottomSheetUI(
    openTransactionHistory: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = Dimens.marginScreen)
            .padding(Dimens.marginScreen),
    ) {

        val composition by rememberLottieComposition(RawRes(raw.failed))

        LottieAnimation(
            composition = composition,
            iterations = 10,
            alignment = Alignment.BottomCenter)

        Text(
            text = stringResource(string.deposit_failed),
            style = AppTypography._20.medium(),
            modifier = Modifier.padding(top = Dimens._16),
        )
        Text(
            text = stringResource(string.deposit_failed_message),
            style = AppTypography._16.medium(),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._20),
        )

        AppButton(
            onClick = openTransactionHistory,
            border = BorderStroke(Dimens._1, AppColors.Gray70),
            backgroundBrush = SolidColor(MaterialTheme.colors.surface),
            contentColor = LocalContentColor.current,
            modifier = Modifier
                .padding(top = Dimens._40)
                .fillMaxWidth()
        ) {
            Text(
                text = "Transaction History",
                style = AppTypography._14.medium(),
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(id = drawable.ic_next),
                contentDescription = ""
            )
        }

        AppButton(
            onClick = onBackPressed,
            contentPadding = PaddingValues(Dimens._12),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._52),
        ) {
            Text(
                text = stringResource(string.try_again),
                style = AppTypography._16.bold()
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun DepositFailedBottomSheetUIPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.background
        ) {
            DepositFailedBottomSheetUI({})
        }
    }
}

