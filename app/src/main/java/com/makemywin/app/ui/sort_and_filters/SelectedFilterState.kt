package com.makemywin.app.ui.sort_and_filters

import androidx.compose.runtime.Stable

@Stable
class SelectedFilterState(
    var invest: ArrayList<Pair<Int, Int>> = ArrayList(),
    var contestType: ArrayList<String> = ArrayList(),
    var riskType: ArrayList<String> = ArrayList(),
    var spots: ArrayList<Pair<Int, Int>> = ArrayList(),
)

