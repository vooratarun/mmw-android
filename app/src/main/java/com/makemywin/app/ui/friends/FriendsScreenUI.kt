package com.makemywin.app.ui.friends

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.models.CashInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun FriendsScreenUI(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    ) {

    CommonScaffold(
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
                onUserIconClick = onUserIconClick,
            )
        }, modifier = modifier
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painter = painterResource(id = R.drawable.coming_soon), contentDescription = "Coming soon" )
        }
    }
}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        title = {
            Text(
                text = stringResource(id = string.private_contests),
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
        }
    )
}



@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ReferralScreenUIPreview() {
    MakeMyWinTheme {
        FriendsScreenUI(
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
            onUserIconClick = {},
            modifier = Modifier
        )
    }
}