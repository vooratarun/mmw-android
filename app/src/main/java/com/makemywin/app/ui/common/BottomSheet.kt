package com.makemywin.app.ui.common

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ModalBottomSheetDefaults
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetState
import androidx.compose.material.ModalBottomSheetValue.Expanded
import androidx.compose.material.contentColorFor
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import kotlinx.coroutines.launch

@Composable
fun BottomSheet(
    modifier: Modifier = Modifier,
    allowAutoDismiss: Boolean = true,
    state: ModalBottomSheetState = rememberModalBottomSheetState(
        initialValue = Expanded,
        confirmStateChange = { allowAutoDismiss || it == Expanded }
    ),
    sheetShape: Shape = MaterialTheme.shapes.large,
    sheetElevation: Dp = ModalBottomSheetDefaults.Elevation,
    sheetBackgroundColor: Color = MaterialTheme.colors.surface,
    sheetContentColor: Color = contentColorFor(sheetBackgroundColor),
    scrimColor: Color = ModalBottomSheetDefaults.scrimColor,
    onDismiss: () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    ModalBottomSheetLayout(
        sheetContent = content,
        modifier = modifier,
        sheetState = state,
        sheetShape = sheetShape,
        sheetElevation = sheetElevation,
        sheetBackgroundColor = sheetBackgroundColor,
        sheetContentColor = sheetContentColor,
        scrimColor = scrimColor,
        content = {}
    )
    LaunchedEffect(state.currentValue) {
        if (!state.isVisible) {
            onDismiss()
        }
    }
    val coroutineScope = rememberCoroutineScope()
    BackHandler {
        if(allowAutoDismiss){
            coroutineScope.launch {
                state.hide()
            }
        }
    }
}
