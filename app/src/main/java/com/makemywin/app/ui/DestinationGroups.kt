package com.makemywin.app.ui

import com.makemywin.app.custom.DestinationGroup
import com.makemywin.app.ui.destinations.AutoCreateLoadingScreenDestination
import com.makemywin.app.ui.destinations.JoinMatchFlowScreenDestination
import com.makemywin.app.ui.destinations.PreviewPlayGroundScreenDestination
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.ui.destinations.SelectTeamScreenDestination
import com.makemywin.app.ui.destinations.TeamOverviewScreenDestination

object DestinationGroups {

    val teamCreation = DestinationGroup(
        groupName = "teamCreation",
        destinations = listOf(
            TeamOverviewScreenDestination,
            SelectPlayerScreenDestination,
            PreviewPlayGroundScreenDestination,
        )
    )

    val joinMatchFlow = DestinationGroup(
        groupName = "joinMatchFlow",
        destinations = listOf(
            JoinMatchFlowScreenDestination,
            TeamOverviewScreenDestination,
            AutoCreateLoadingScreenDestination,
            PreviewPlayGroundScreenDestination,
            SelectTeamScreenDestination
        )
    )

}