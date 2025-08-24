package com.makemywin.app.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import kotlinx.coroutines.flow.map

@Composable
fun NavController.collectCurrentRouteAsState(): State<String> {
    return remember(this) {
        currentBackStackEntryFlow.map {
            it.destination.route ?: ""
        }
    }.collectAsState(initial = "")
}