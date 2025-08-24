package com.makemywin.app.ui.main.dialogs.app_update

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.HasAppUpdate
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.NoAppUpdate
import com.makemywin.app.ui.utils.rememberMutableHolder

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun AppUpdateBottomSheet() {
    val viewModel = viewModel<AppUpdateViewModel>()

    val appUpdateState = viewModel.appUpdateStatusFlow.collectAsState()
    if (appUpdateState.value is NoAppUpdate) return

    val storagePermissionState = rememberPermissionState(
        android.Manifest.permission.WRITE_EXTERNAL_STORAGE
    )
    val updateHolder = rememberMutableHolder<AppUpdateStatus.DownloadAppUpdate?>(value = null)
    BottomSheet(
        modifier = Modifier,
        allowAutoDismiss = appUpdateState.value.let {
            it is HasAppUpdate && it.isOptional
        },
        onDismiss = viewModel::ignoreAppUpdate
    ) {
        AppUpdateBottomSheetUI(
            updateStatusState = appUpdateState,
            startDownload = {
                if (storagePermissionState.hasPermission) {
                    viewModel.startAppUpdateWorker(it)
                } else {
                    updateHolder.value = it
                    storagePermissionState.launchPermissionRequest()
                }
            }
        )
    }

    LaunchedEffect(storagePermissionState.hasPermission) {
        if (storagePermissionState.hasPermission && updateHolder.value != null) {
            viewModel.startAppUpdateWorker(updateHolder.value ?: return@LaunchedEffect)
            updateHolder.value = null
        }
    }
}

