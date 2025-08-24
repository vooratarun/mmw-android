package com.makemywin.app.ui.deposit.deposit_status

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.onBackPressed
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.Dimens

@Composable
fun DepositSuccessScreenUI(
    amount: Int,
    transactionId: String,
    openTransactionHistory: () -> Unit,
) {
    Surface(
        color = MaterialTheme.colors.primary
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.marginScreen),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.payment_success))

            LottieAnimation(
                composition = composition,
                iterations = 1,
                modifier = Modifier.fillMaxHeight(.4f),
                alignment = Alignment.BottomCenter)

            Text(
                text = "₹$amount",
                style = AppTypography._24.bold(),
                modifier = Modifier.padding(top = Dimens._32)
            )

            Text(
                text = stringResource(string.deposit_success_message),
                style = AppTypography._16.medium(),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = Dimens._8)
            )

            Text(
                text = stringResource(string.transaction_id),
                style = AppTypography._12.medium(color = LocalContentColor.current.copy(alpha = .7f)),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = Dimens._32)
            )
            Text(
                text = "#$transactionId",
                style = AppTypography._14.medium(),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = Dimens._8)
            )

            AppButton(
                onClick = openTransactionHistory,
                border = BorderStroke(Dimens._1, AppColors.Gray70),
                backgroundBrush = AppGradients.Gray.horizontalGradient,
                contentColor = LocalContentColor.current,
                modifier = Modifier
                    .padding(top = Dimens._32)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Transaction History",
                    style = AppTypography._14.medium(),
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_next),
                    contentDescription = ""
                )
            }

            Box(modifier = Modifier.weight(1f))
            AppButton(
                onClick = onBackPressed,
                contentPadding = PaddingValues(Dimens._12),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(string.done).uppercase(),
                    style = AppTypography._16.bold()
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun DepositSuccessScreenUIPreview() {
    MakeMyWinTheme {
        DepositSuccessScreenUI(
            amount = 1000,
            transactionId = "WTXNH202110367966415",
            openTransactionHistory = {}
        )
    }
}
