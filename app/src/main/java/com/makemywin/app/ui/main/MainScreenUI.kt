package com.makemywin.app.ui.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomSheetScaffold
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.bottomSheetShape
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.main.models.BottomNavItem
import com.makemywin.app.utils.Dimens

@Composable
fun MainScreenUI(
    bottomNavItems: List<BottomNavItem>,
    currentRoute: State<String>,
    onItemSelected: (BottomNavItem) -> Unit,
    content: @Composable () -> Unit,
) {
    val sheetState = rememberBottomSheetScaffoldState()
    LaunchedEffect(currentRoute.value) {
        if (bottomNavItems.any { it.destination.route == currentRoute.value }) {
            sheetState.bottomSheetState.expand()
        } else {
            sheetState.bottomSheetState.collapse()
        }
    }
    BottomSheetScaffold(
        scaffoldState = sheetState,
        sheetShape = MaterialTheme.shapes.bottomSheetShape,
        sheetPeekHeight = 0.dp,
        sheetBackgroundColor = Color.White,
        sheetGesturesEnabled = false,
        sheetContent = {
            BottomNav(
                bottomNavItems = bottomNavItems,
                currentRoute = currentRoute,
                onItemSelected = onItemSelected,
            )
        },
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.padding(it),
        ) {
            content()
        }
    }

}

@Composable
private fun BottomNav(
    bottomNavItems: List<BottomNavItem>,
    currentRoute: State<String>,
    onItemSelected: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    BottomNavigation(
        backgroundColor = Color.White,
        elevation = 0.dp,
        modifier = modifier.padding(horizontal = Dimens.marginScreen),
    ) {
        bottomNavItems.forEach {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable {
                        onItemSelected(it)
                    }
            ) {
                val isSelected by remember {
                    derivedStateOf { currentRoute.value == it.destination.route }
                }
                AppImage(
                    model = painterResource(
                        id = if (isSelected) it.selectedRes else it.unselectedRes
                    ),
                    contentDescription = it.name
                )
                Text(
                    text = it.name,
                    style = AppTypography._10.medium(
                        color = LocalContentColor.current.copy(
                            alpha = if (isSelected) 1f else .6f
                        )
                    )
                )
            }
        }
    }
}
