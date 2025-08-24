package com.makemywin.app.ui.wallet.balance_card

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.analytics.models.EventName.WALLET_ICON
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.models.CashInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.deposit.DepositActivity
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.debounceClick
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun BalanceCardUI(
    balanceInfoState: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val appAnalytics = AnalyticsHelper.getAppAnalytics()
    Surface(
        color = MaterialTheme.colors.background,
        shape = RoundedCornerShape(50),
        onClick = debounceClick {
            appAnalytics.sendEventForAnalytics(USER_CLICK, WALLET_ICON, mapOf())
            DepositActivity.launch(context = context, depositAmount = 0)
        },
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = Dimens._12, vertical = Dimens._6),
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_wallet_colored),
                contentDescription = "wallet"
            )
            Spacer(modifier = Modifier.width(Dimens._6))

            balanceInfoState.Render(
                onLoading = {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(horizontal = Dimens._4)
                            .size(Dimens._12),
                        strokeWidth = Dimens._2,
                        color = MaterialTheme.colors.secondaryVariant
                    )
                }
            ) { cashInfo ->
                Text(
                    text = "₹${cashInfo.getDisplayAmount()}",
                    style = AppTypography._12.medium()
                )
            }

        }
    }
}

@Preview(showBackground = true, backgroundColor = 0x000)
@Composable
private fun BalanceCardUIPreview() {
    MakeMyWinTheme {
        BalanceCardUI(
            balanceInfoState = rememberTaskStateSuccess(value = CashInfo(1000)),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0x000)
@Composable
private fun BalanceCardUILoadingPreview() {
    MakeMyWinTheme {
        BalanceCardUI(
            balanceInfoState = rememberMutableState(TaskState.Loading),
        )
    }
}
