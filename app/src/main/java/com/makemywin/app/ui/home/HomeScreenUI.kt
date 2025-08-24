package com.makemywin.app.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.preview.sampleBanners
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.SportsTabRow
import com.makemywin.app.ui.common.getHomeTimeCountDown
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.ui.common.rememberCommonScaffoldState
import com.makemywin.app.ui.home.components.Banners
import com.makemywin.app.ui.home.components.ExpandableMatchCard
import com.makemywin.app.ui.profile.components.UserProfileImage
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.safeParse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flowOf
import me.onebone.toolbar.ExperimentalToolbarApi

@OptIn(ExperimentalMaterialApi::class, ExperimentalToolbarApi::class)
@Composable
fun HomeScreenUI(
    bannerUrlsState: State<TaskState<List<Pair<String, Int>>>>,
    matchInfoState: State<TaskState<List<MatchInfo>>>,
    balanceInfo: State<TaskState<CashInfo>>,
    expandedCardId: MutableState<String>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    onUserIconClick: () -> Unit,
    onSportsSelected: (Int) -> Unit,
    onCardClicked: (String) -> Unit,
    manualTeamCreate: suspend (matchId: String, checkRules: Boolean) -> Unit,
    autoTeamCreate: suspend (matchId: String, checkRules: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val commonScaffoldState = rememberCommonScaffoldState()
    CommonScaffold(
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
                onUserIconClick = onUserIconClick,
                onSportsSelected = onSportsSelected
            )
        },
        appBarExtra = {
            bannerUrlsState.Render {
                LaunchedEffect(Unit) {
                    delay(2000)
                    commonScaffoldState.collapsingToolbarScaffoldState.toolbarState.expand()
                }
                Banners(bannerUrls = it)
            }
        },
        commonScaffoldState = commonScaffoldState,
        modifier = modifier
    ) {
        SwipeRefresh(
            state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
            onRefresh = onRefresh,
            modifier = Modifier.fillMaxSize()
        ) {
            FrontLayer(
                matchInfoState = matchInfoState,
                manualTeamCreate = manualTeamCreate,
                autoTeamCreate = autoTeamCreate,
                expandedCardId = expandedCardId,
                onCardClicked = onCardClicked,
                toggleExpansion = {
                    expandedCardId.value = if (expandedCardId.value != it) it else ""
                }
            )
        }
    }
}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    onSportsSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column {
        val currentPage = rememberMutableState(value = 0)
        TopAppBar(
            modifier = modifier,
            backgroundColor = MaterialTheme.colors.primary,
            elevation = Dimens._0,
            title = {
                AppImage(
                    model = painterResource(id = drawable.logo_home),
                    contentDescription = "Logo"
                )
            },
            actions = {
                BalanceCardUI(
                    balanceInfoState = balanceInfo,
                    modifier = Modifier.align(Alignment.CenterVertically),
                )
                Spacer(modifier = Modifier.width(Dimens._12))
                Box {
                    UserProfileImage(
                        imageUrl = "",
                        modifier = Modifier
                            .size(Dimens._32)
                            .clip(CircleShape)
                            .clickable(onClick = onUserIconClick)
                    )
                    Image(
                        painter = painterResource(id = drawable.ic_profile),
                        contentDescription = "",
                        modifier = Modifier
                            .size(Dimens._12)
                            .align(Alignment.BottomStart)
                    )
                }
                Spacer(modifier = Modifier.width(Dimens.marginScreen))
            }
        )
        val tabsNames = listOf(
            "All Games",
            "Cricket",
            "Football"
        )
        SportsTabRow(
            selectedTabIndex = currentPage.value,
            tabTextList = tabsNames,
            tabIconsList = listOf(
                painterResource(id = drawable.ic_all),
                painterResource(id = drawable.ic_cricket_bat),
                painterResource(id = drawable.ic_football)
            ),
            onTabSelected = { index ->
                currentPage.value = index
                when(index){
                    0 -> onSportsSelected(0)
                    1 -> onSportsSelected(1)
                    2 -> onSportsSelected(2)
                }
            },
            modifier = Modifier
                .padding(horizontal = Dimens.marginScreen)
                .padding(vertical = Dimens._16)
        )
    }
}

@Composable
private fun FrontLayer(
    matchInfoState: State<TaskState<List<MatchInfo>>>,
    manualTeamCreate: suspend (matchId: String, checkRules: Boolean) -> Unit,
    autoTeamCreate: suspend (matchId: String, checkRules: Boolean) -> Unit,
    toggleExpansion: (String) -> Unit,
    expandedCardId: MutableState<String>,
    onCardClicked: (String) -> Unit, // matchId
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.marginScreen),
        contentPadding = PaddingValues(top = Dimens._16, bottom = Dimens._100),
        verticalArrangement = Arrangement.spacedBy(Dimens._12)
    ) {
        itemsTaskSate(
            taskState = matchInfoState.value,
            key = { it.matchId }
        ) { matchInfo ->

            val isExpanded = remember {
                derivedStateOf {
                    false
                }
            }
            val countdownStringState = remember(matchInfo.startTime) {
                DateFormats.ServerDateTimeFormat
                    .safeParse(matchInfo.startTime)
                    ?.getHomeTimeCountDown() ?: flowOf()
            }.collectAsState(initial = "")

            val showCardState = remember {
                derivedStateOf {
                    countdownStringState.value.isNotBlank()
                }
            }

            if (showCardState.value) {
                ExpandableMatchCard(
                    matchInfo = matchInfo,
                    isExpanded = isExpanded,
                    onCardClicked = onCardClicked,
                    countdownStringState = countdownStringState,
                    manualTeamCreate = { manualTeamCreate(matchInfo.matchId, matchInfo.teamCreateRules) },
                    autoTeamCreate = { autoTeamCreate(matchInfo.matchId, matchInfo.teamCreateRules) },
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun HomeScreenUIPreview() {
    MakeMyWinTheme {
        HomeScreenUI(
            bannerUrlsState = rememberTaskStateSuccess(sampleBanners),
            matchInfoState = rememberTaskStateSuccess(sampleMatchInfo),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
            isRefreshing = rememberMutableState(value = false),
            expandedCardId = rememberMutableState(value = ""),
            onRefresh = {},
            onUserIconClick = {},
            manualTeamCreate = {_,_->},
            onSportsSelected = {},
            onCardClicked = {},
            autoTeamCreate = {_,_->}
        )
    }
}