package com.makemywin.app.ui.revised.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.ui.my_teams.MyTeamUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState

@Composable
fun MyTeamsListUI(
    myTeamDisplayItems: State<TaskState<List<MyTeamDisplayItem>>>,
    onMyTeamClicked: (MyTeamDisplayItem) -> Unit,
    isMyTeamsRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isMyTeamsRefreshing.value),
        onRefresh = onRefresh
    ) {
        Box(modifier = modifier){
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(Dimens.marginScreen),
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
}
