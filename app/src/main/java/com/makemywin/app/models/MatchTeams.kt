package com.makemywin.app.models

typealias MatchTeams = Pair<List<Player>, List<Player>>

val MatchTeams.totalSize: Int
    get() = first.size + second.size

fun MatchTeams.combinedGet(index: Int): Player {
    return first.getOrNull(index) ?: second[index - first.size]
}

fun MatchTeams.filter(predicate: (Player) -> Boolean): MatchTeams {
    return first.filter(predicate) to second.filter(predicate)
}

