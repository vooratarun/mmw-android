package com.makemywin.app.ui.main.models

import androidx.compose.runtime.Immutable
import com.makemywin.app.ui.destinations.Destination

@Immutable
data class BottomNavItem(
    val name: String,
    val selectedRes: Int,
    val unselectedRes: Int,
    val destination: Destination,
)