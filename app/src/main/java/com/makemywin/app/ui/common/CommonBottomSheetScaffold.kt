package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.*
import androidx.compose.material.BottomSheetValue.Expanded
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.makemywin.app.theme.bottomSheetShape
import com.makemywin.app.utils.Dimens
import me.onebone.toolbar.CollapsingToolbarScaffold
import me.onebone.toolbar.CollapsingToolbarScaffoldState
import me.onebone.toolbar.ScrollStrategy
import me.onebone.toolbar.rememberCollapsingToolbarScaffoldState

@Stable
class CommonBottomSheetScaffoldState(
    val bottomSheetScaffoldState: BottomSheetScaffoldState,
    val collapsingToolbarScaffoldState: CollapsingToolbarScaffoldState,
)

@Composable
@ExperimentalMaterialApi
fun rememberCommonBottomSheetScaffoldState(
    bottomSheetScaffoldState: BottomSheetScaffoldState =
        rememberBottomSheetScaffoldState(
            bottomSheetState = rememberBottomSheetState(initialValue = Expanded)
        ),
    collapsingToolbarScaffoldState: CollapsingToolbarScaffoldState =
        rememberCollapsingToolbarScaffoldState(),
): CommonBottomSheetScaffoldState {
    return remember(bottomSheetScaffoldState, collapsingToolbarScaffoldState) {
        CommonBottomSheetScaffoldState(
            bottomSheetScaffoldState = bottomSheetScaffoldState,
            collapsingToolbarScaffoldState = collapsingToolbarScaffoldState,
        )
    }
}

/**
 * Combination of [BottomSheetScaffold] & [CollapsingToolbarScaffold]
 * */
@Composable
fun CommonBottomSheetScaffold(
    appBar: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    appBarExtra: (@Composable () -> Unit)? = null,
    bottomSheetContent: @Composable ColumnScope.() -> Unit = {},
    commonBottomSheetScaffoldState: CommonBottomSheetScaffoldState = rememberCommonBottomSheetScaffoldState(),
    snackbarHost: @Composable (SnackbarHostState) -> Unit = { SnackbarHost(it) },
    floatingActionButton: (@Composable () -> Unit)? = null,
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    appBarBackgroundColor: Color = MaterialTheme.colors.primary,
    appBarContentColor: Color = contentColorFor(appBarBackgroundColor),
    sheetGesturesEnabled: Boolean = false,
    sheetShape: Shape = MaterialTheme.shapes.bottomSheetShape,
    sheetElevation: Dp = BottomSheetScaffoldDefaults.SheetElevation,
    sheetBackgroundColor: Color = MaterialTheme.colors.surface,
    sheetContentColor: Color = contentColorFor(sheetBackgroundColor),
    sheetPeekHeight: Dp = BottomSheetScaffoldDefaults.SheetPeekHeight,
    drawerContent: @Composable (ColumnScope.() -> Unit)? = null,
    drawerGesturesEnabled: Boolean = true,
    drawerShape: Shape = MaterialTheme.shapes.large,
    drawerElevation: Dp = DrawerDefaults.Elevation,
    drawerBackgroundColor: Color = MaterialTheme.colors.surface,
    drawerContentColor: Color = contentColorFor(drawerBackgroundColor),
    drawerScrimColor: Color = DrawerDefaults.scrimColor,
    backgroundColor: Color = MaterialTheme.colors.background,
    contentColor: Color = contentColorFor(backgroundColor),
    body: @Composable () -> Unit,
) {
    Column(modifier = modifier.fillMaxSize()) {
        Surface(color = appBarBackgroundColor) {
            appBar()
        }
        BottomSheetScaffold(
            sheetContent = bottomSheetContent,
            modifier = Modifier.fillMaxSize(),
            scaffoldState = commonBottomSheetScaffoldState.bottomSheetScaffoldState,
            topBar = null,
            snackbarHost = snackbarHost,
            floatingActionButton = floatingActionButton,
            floatingActionButtonPosition = floatingActionButtonPosition,
            sheetGesturesEnabled = sheetGesturesEnabled,
            sheetShape = sheetShape,
            sheetElevation = sheetElevation,
            sheetBackgroundColor = sheetBackgroundColor,
            sheetContentColor = sheetContentColor,
            sheetPeekHeight = sheetPeekHeight,
            drawerContent = drawerContent,
            drawerGesturesEnabled = drawerGesturesEnabled,
            drawerShape = drawerShape,
            drawerElevation = drawerElevation,
            drawerBackgroundColor = drawerBackgroundColor,
            drawerContentColor = drawerContentColor,
            drawerScrimColor = drawerScrimColor,
            backgroundColor = backgroundColor,
            contentColor = contentColor,
            content = {
                CollapsingToolbarScaffold(
                    state = commonBottomSheetScaffoldState.collapsingToolbarScaffoldState,
                    scrollStrategy = ScrollStrategy.EnterAlways,
                    modifier = modifier.fillMaxSize(),
                    toolbarModifier = Modifier.background(appBarBackgroundColor),
                    toolbar = {
                        CompositionLocalProvider(
                            LocalContentColor provides appBarContentColor,
                        ) {
                            appBarExtra?.invoke()
                        }
                    },
                    body = {
                        Surface(
                            color = backgroundColor,
                            contentColor = contentColor
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(appBarBackgroundColor)
                                    .background(
                                        color = backgroundColor,
                                        shape = MaterialTheme.shapes.large.copy(bottomEnd = CornerSize(0),
                                            bottomStart = CornerSize(0))
                                    )
                                    .fillMaxWidth()
                                    .height(Dimens._16)
                            )
                            body()
                        }
                    }
                )
            }
        )
    }

}
