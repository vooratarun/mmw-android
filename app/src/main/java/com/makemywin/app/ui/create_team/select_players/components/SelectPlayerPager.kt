package com.makemywin.app.ui.create_team.select_players.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Tab
import androidx.compose.material.TabRow
import androidx.compose.material.TabRowDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.PagerState
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.models.Role
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.create_team.model.SelectedPlayerCounts
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import kotlinx.coroutines.launch

val tabsCricket = listOf(
    Role.wk,
    Role.bat,
    Role.ar,
    Role.bowl
)

val tabsFootball = listOf(
    Role.gk,
    Role.mid,
    Role.def,
    Role.frwd
)
var tabsList = emptyList<Role>()

@OptIn(ExperimentalPagerApi::class)
@Composable
fun SelectPlayersPager(
    selectedPlayersCounts: State<SelectedPlayerCounts>,
    modifier: Modifier = Modifier,
    pagerState: PagerState = rememberPagerState(),
    sportsId: Int,
) {
    tabsList = if(sportsId==1) tabsCricket else tabsFootball
    Column(modifier = modifier) {

        val coroutineScope = rememberCoroutineScope()

        TabRow(
            selectedTabIndex = pagerState.currentPage,
            backgroundColor = MaterialTheme.colors.background,
            contentColor = MaterialTheme.colors.secondary,
            divider = {
                TabRowDefaults.Divider(thickness = Dimens._4)
            },
        ) {
            repeat(if(sportsId==1) tabsCricket.size else tabsFootball.size) { index ->
                val isSelected = index == pagerState.currentPage
                Tab(
                    selected = isSelected,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.scrollToPage(index)
                        }
                    }
                ) {
                    Text(
                        text = selectedPlayersCounts.value.getTabText(if(sportsId==1) tabsCricket[index] else tabsFootball[index]),
                        style = AppTypography._14.medium(
                            color = MaterialTheme.colors.primary.copy(
                                alpha = if (isSelected) 1f else .7f
                            )
                        ),
                        modifier = Modifier.padding(Dimens._6)
                    )
                }
            }
        }

    }

}

private fun SelectedPlayerCounts.getTabText(role: Role): String {
    val selectedCount = when (role) {
        Role.wk -> t1
        Role.bat -> t2
        Role.ar -> t3
        Role.bowl -> t4

        Role.gk -> t1
        Role.mid -> t2
        Role.def -> t3
        Role.frwd -> t4
    }
    return "${role.name.uppercase()} ($selectedCount)"
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun SelectPlayersPagerPreview() {
    MakeMyWinTheme {
        SelectPlayersPager(
            selectedPlayersCounts = rememberMutableState(
                value = SelectedPlayerCounts(
                    t1 = 2,
                    t2 = 2,
                    t3 = 2,
                    t4 = 2
                )
            ),
            modifier = Modifier.padding(Dimens._16),
            sportsId = 2
        )
    }
}
