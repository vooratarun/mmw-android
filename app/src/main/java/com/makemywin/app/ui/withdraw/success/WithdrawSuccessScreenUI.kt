package com.makemywin.app.ui.withdraw.success

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.drawable
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun WithdrawSuccessScreenUI(
    modifier: Modifier = Modifier,
    goToTransactionHistory: () -> Unit,
    goToHome: () -> Unit,
    transactionId: String,
    amount: String,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.Black)
            .padding(horizontal = Dimens._20),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Image(
            painterResource(id = drawable.ic_withdraw_success),
            contentDescription = "success image",
        )
        Text(
            text = "₹ $amount",
            style = AppTypography._34.bold(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier.padding(top = Dimens._32)
        )
        Text(
            text = "Withdrawal Successful",
            style = AppTypography._16.medium(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier.padding(top = Dimens._6)
        )

        Text(
            text = "It may take up to 24 hours for it to reflect in your bank account",
            style = AppTypography._14.normal(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier.padding(top = Dimens._20)
        )

        Text(
            modifier = Modifier
                .alpha(0.7f)
                .padding(top = Dimens._40),
            text = "Transaction ID",
            style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
        )


        Text(
            text = transactionId,
            style = AppTypography._14.medium(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier.padding(top = Dimens._6)
        )

        Card(
            border = BorderStroke(
                width = Dimens._1,
                color = AppColors.Gray20
            ),
            backgroundColor = AppColors.BlueishGray,
            modifier = Modifier.padding(top = Dimens._32),
            onClick = goToTransactionHistory,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {

                Text(
                    modifier = Modifier.padding(horizontal = Dimens._16),
                    text = "Transaction History",
                    style = AppTypography._14.medium(color = MaterialTheme.colors.onPrimary)
                )


                Image(
                    modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._8),
                    painter = painterResource(id = drawable.ic_arrow_otline),
                    contentDescription = "arrow"
                )

            }
        }

        AppButton(
            onClick = {
                goToHome()
            },
            modifier = modifier
                .fillMaxWidth()
                .padding(vertical = Dimens._64),
            contentPadding = PaddingValues(Dimens._12)
        ) {
            Text(
                text = "BACK TO HOME",
                style = AppTypography._16.semiBold(color = MaterialTheme.colors.onPrimary)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun WithdrawUIPreview() {
    MakeMyWinTheme {
        WithdrawSuccessScreenUI(
            goToTransactionHistory = {},
            goToHome = {},
            transactionId = "gibernlsnfjsfssd",
            amount = "47.5"
        )
    }
}