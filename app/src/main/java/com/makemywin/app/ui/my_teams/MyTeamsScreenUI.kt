package com.makemywin.app.ui.my_teams

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.makemywin.app.R.string
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState

@Composable
fun MyTeamsScreenUI(
    myTeamDisplayItems: State<TaskState<List<MyTeamDisplayItem>>>,
    onMyTeamClicked: (MyTeamDisplayItem) -> Unit,
    balanceInfo: State<TaskState<CashInfo>>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {

    CommonScaffold(
        appBar = {

            Column {
                AppBar(
                    balanceInfo = balanceInfo,
                    modifier = modifier
                )
                Spacer(modifier = Modifier.height(Dimens._8))
            }
        },
    ) {
        MyTeamsUI(
            myTeamDisplayItems = myTeamDisplayItems,
            onMyTeamClicked = onMyTeamClicked,
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
        )
    }
}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier,
) {
    TopAppBar(
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        title = {
            Text(
                text = stringResource(id = string.my_teams),
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
        },
        modifier = modifier
    )
}