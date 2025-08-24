package com.makemywin.app.ui.create_team.utils

import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid
import com.makemywin.app.models.Role.wk
import com.makemywin.app.models.SelectedTeamInfo
import com.makemywin.app.ui.create_team.model.SelectedPlayersState

fun SelectedPlayersState.getSelectedTeamInfo() = SelectedTeamInfo(
    captain = captain.value,
    viceCaptain = viceCaptain.value,
    wk = selectedPlayerIds.filterValues { it == wk }.keys.toList(),
    bat = selectedPlayerIds.filterValues { it == bat }.keys.toList(),
    bowl = selectedPlayerIds.filterValues { it == bowl }.keys.toList(),
    ar = selectedPlayerIds.filterValues { it == ar }.keys.toList(),
    gk = selectedPlayerIds.filterValues { it == gk }.keys.toList(),
    mid = selectedPlayerIds.filterValues { it == mid }.keys.toList(),
    def = selectedPlayerIds.filterValues { it == def }.keys.toList(),
    frwd = selectedPlayerIds.filterValues { it == frwd }.keys.toList(),
)
