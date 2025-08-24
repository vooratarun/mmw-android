package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import com.makemywin.app.utils.Dimens
import me.onebone.toolbar.CollapsingToolbarScaffold
import me.onebone.toolbar.CollapsingToolbarScaffoldState
import me.onebone.toolbar.CollapsingToolbarScope
import me.onebone.toolbar.ScrollStrategy
import me.onebone.toolbar.rememberCollapsingToolbarScaffoldState

@Stable
class CommonScaffoldState(
    val scaffoldState: ScaffoldState,
    val collapsingToolbarScaffoldState: CollapsingToolbarScaffoldState,
)

@Composable
@ExperimentalMaterialApi
fun rememberCommonScaffoldState(
    scaffoldState: ScaffoldState = rememberScaffoldState(),
    collapsingToolbarScaffoldState: CollapsingToolbarScaffoldState =
        rememberCollapsingToolbarScaffoldState(),
): CommonScaffoldState {
    return remember(scaffoldState, collapsingToolbarScaffoldState) {
        CommonScaffoldState(
            scaffoldState = scaffoldState,
            collapsingToolbarScaffoldState = collapsingToolbarScaffoldState,
        )
    }
}

/**
 * Combination of [BottomSheetScaffold] & [CollapsingToolbarScaffold]
 * */
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CommonScaffold(
    appBar: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    appBarExtra: (@Composable CollapsingToolbarScope.() -> Unit)? = null,
    commonScaffoldState: CommonScaffoldState = rememberCommonScaffoldState(),
    snackbarHost: @Composable (SnackbarHostState) -> Unit = { SnackbarHost(it) },
    floatingActionButton: (@Composable () -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    appBarBackgroundColor: Color = MaterialTheme.colors.primary,
    appBarContentColor: Color = contentColorFor(appBarBackgroundColor),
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
    Scaffold(
        modifier = modifier,
        scaffoldState = commonScaffoldState.scaffoldState,
        topBar = {
            Surface(color = appBarBackgroundColor) {
                appBar()
            }
        },
        snackbarHost = snackbarHost,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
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
                state = commonScaffoldState.collapsingToolbarScaffoldState,
                scrollStrategy = ScrollStrategy.EnterAlways,
                modifier = modifier.fillMaxSize(),
                toolbarModifier = Modifier
                    .fillMaxWidth()
                    .background(appBarBackgroundColor),
                toolbar = {
                    if (appBarExtra != null) {
                        CompositionLocalProvider(
                            LocalContentColor provides appBarContentColor,
                        ) {
                            appBarExtra()
                        }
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
