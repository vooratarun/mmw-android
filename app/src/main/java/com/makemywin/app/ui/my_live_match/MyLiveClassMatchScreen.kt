package com.makemywin.app.ui.my_live_match

import androidx.compose.runtime.Composable
import com.makemywin.app.models.MatchStatus.live
import com.makemywin.app.ui.my_completed_match.MyCompletedMatchOrLiveMatchScreen
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Composable
@Destination(route = "my-live-match")
fun MyLiveClassMatchScreen(
    matchId: String,
    navigator: DestinationsNavigator,
) {
    MyCompletedMatchOrLiveMatchScreen(
        matchId = matchId,
        matchStatus = live,
        navigator = navigator
    )
}
