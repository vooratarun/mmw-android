package com.makemywin.app.ui.my_teams

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.preview.myTeamDisplayItems
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun MyTeamsUI(
    myTeamDisplayItems: State<TaskState<List<MyTeamDisplayItem>>>,
    onMyTeamClicked: (MyTeamDisplayItem) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        LazyColumn(
            modifier = modifier.fillMaxSize().padding(Dimens.marginScreen),
            contentPadding = PaddingValues(bottom = Dimens._100),
            verticalArrangement = Arrangement.spacedBy(Dimens._12)
        ) {
            itemsTaskSate(
                taskState = myTeamDisplayItems.value,
                key = { it.teamId }
            ) { myTeamDisplayItem ->
                MyTeamUI(
                    myTeamDisplayItem = myTeamDisplayItem,
                    onMyTeamClicked = onMyTeamClicked,
                )
            }
        }
    }
}

@Composable
@Preview
private fun MyTeamsUIPreview() {
    MakeMyWinTheme {
        MyTeamsUI(
            myTeamDisplayItems = rememberTaskStateSuccess(value = myTeamDisplayItems),
            onMyTeamClicked = {},
            onRefresh = {},
            isRefreshing = rememberMutableState(value = false)
        )
    }
}