package com.makemywin.app.utils

import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchSquadResponse
import com.makemywin.app.models.TeamInfo

fun MatchSquadResponse.getMatchInfo(): MatchInfo {
    return MatchInfo(
        format = "",
        matchId = matchId,
        startTime = startTime,
        autoTeamsBeforeToss = false,
        playing11Announced = false,
        tossTime = "",
        venue = "",
        teamCreateRules = false,
        sportsId = sportsId,
        team1 = TeamInfo(
            id = team1.id,
            imageUrl = team1.imageUrl,
            name = team1.name,
            shortName = team1.shortName,
            topSquad = listOf()
        ),
        team2 = TeamInfo(
            id = team2.id,
            imageUrl = team2.imageUrl,
            name = team2.name,
            shortName = team2.shortName,
            topSquad = listOf()
        ),
        tournamentInfo = tournamentInfo
    )
}