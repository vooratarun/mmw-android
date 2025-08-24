package com.makemywin.app.ui.my_completed_match

import androidx.compose.runtime.Composable
import com.makemywin.app.models.MatchStatus.completed
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Composable
@Destination(route = "my-completed-match")
fun MyCompletedMatchScreen(
    matchId: String,
    navigator: DestinationsNavigator,
) {
    MyCompletedMatchOrLiveMatchScreen(
        matchId = matchId,
        matchStatus = completed,
        navigator = navigator
    )
}
