package com.makemywin.app.ui.seriesLeaderboard.leaderboardScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.custom.CircularProgressIndicator
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.TournamentInfoItem
import com.makemywin.app.models.TournamentLeaderboardItem
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.light
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.rememberCommonBottomSheetScaffoldState
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState

@Composable
fun SeriesLeaderboardScreenUI(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    onClickTournament: (TournamentInfoItem) -> Unit,
    onClickTournamentItem: (TournamentLeaderboardItem) -> Unit,
    tournamentInfoState: State<TaskState<List<TournamentInfoItem>>>,
    tournamentLeaderboardState: State<TaskState<List<TournamentLeaderboardItem>>>,
    selectedTournamentName: MutableState<String>,
    isRefreshing: State<Boolean>
) {
    val commonScaffoldState = rememberCommonBottomSheetScaffoldState()
    val mExpanded = remember { mutableStateOf(false) }

    CommonBottomSheetScaffold(
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
                onUserIconClick = onUserIconClick,
            )
        }, modifier = modifier,
        commonBottomSheetScaffoldState = commonScaffoldState,
        drawerGesturesEnabled = false,
        bottomSheetContent = {
            if(mExpanded.value) {
                tournamentInfoState.Render { tournamentInfo ->
                    TournamentBottomSheet(
                        tournamentInfo = tournamentInfo,
                        onSelectTournament = {
                            mExpanded.value = false
                            onClickTournament(it)
                        }
                    )
                }
            }
        }
    ){
        Column {
            Box(modifier = modifier
                .padding(Dimens.marginScreen)
                .clickable {
                    mExpanded.value = true
                }) {
                val colors = TextFieldDefaults.outlinedTextFieldColors(disabledTextColor = AppColors.Black)
                OutlinedTextField(
                    value = selectedTournamentName.value,
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            mExpanded.value = true
                        },
                    readOnly = true,
                    enabled = false,
                    singleLine = true,
                    textStyle = TextStyle.Default.copy(color = colors.textColor(enabled = false).value),
                    trailingIcon = {
                        AppImage(model = painterResource(id = drawable.ic_down_arrow_head))
                    },
                    label = {
                        Text(
                            text = "Select a Series",
                            style = AppTypography._14.semiBold(color = Color.Black)
                        )
                    }
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .height(Dimens._48)
                    .background(color = AppColors.Orange.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "Team",
                    style = AppTypography._16.medium(color = Color.Black),
                    modifier = Modifier
                        .weight(2f)
                        .padding(start = Dimens.marginScreen)
                )
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Rank",
                        style = AppTypography._16.medium(color = Color.Black),
                    )
                }
            }
            if(isRefreshing.value){
                Box(
                    modifier
                        .fillMaxSize()
                        .padding(bottom = Dimens._56),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }else {
                val scrollState = rememberScrollState()
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(bottom = Dimens._100)
                ) {
                    tournamentLeaderboardState.Render() { list ->
                        list.forEachIndexed { index, item ->
                            TournamentRankItem(
                                item = item,
                                index = index,
                                onClickTournamentItem = onClickTournamentItem
                            )
                            Divider()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TournamentBottomSheet(tournamentInfo: List<TournamentInfoItem>, onSelectTournament: (TournamentInfoItem) -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .verticalScroll(scrollState)
            .padding(Dimens.marginScreen)
            .padding(bottom = Dimens._56)
    ) {
        Text(
            text = "Select a tournament",
            style = AppTypography._20.semiBold()
        )
        Spacer(modifier = Modifier.height(Dimens._12))
        tournamentInfo.forEach { item ->
            Text(
                text = item.name,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .padding(vertical = Dimens._12)
                    .clickable { onSelectTournament(item) }
            )
            Divider()
        }
    }
}

@Composable
private fun TournamentRankItem(
    item: TournamentLeaderboardItem,
    onClickTournamentItem: (TournamentLeaderboardItem) -> Unit,
    index: Int,
){
    val background  = if(index==0) AppColors.Green95.copy(alpha = 0.2f) else AppColors.Transparent
    Box(modifier = Modifier.background(background)) {
        Row(
            modifier = Modifier
                .padding(horizontal = Dimens.marginScreen)
                .padding(vertical = Dimens._16)
                .clickable {
                    onClickTournamentItem(item)
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppImage(
                model = drawable.ic_user,
                modifier = Modifier.size(Dimens._32)
            )
            Spacer(modifier = Modifier.width(Dimens._12))
            Column(
                modifier = Modifier.weight(2f)
            ) {
                Text(
                    text = item.getValidName(),
                    style = AppTypography._14.light()
                )
                Spacer(modifier = Modifier.height(Dimens._4))
                Text(
                    text = "${item.totalPoints} Points",
                    style = AppTypography._12.light()
                )
            }
            Text(
                text = "#${item.rank}",
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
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
        navigationIcon = { BackIcon() },
        title = {
            Text(
                text = "Series Leaderboard",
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