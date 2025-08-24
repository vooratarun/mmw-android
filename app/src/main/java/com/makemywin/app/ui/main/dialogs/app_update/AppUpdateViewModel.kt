package com.makemywin.app.ui.main.dialogs.app_update

import android.annotation.SuppressLint
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo.State
import androidx.work.WorkManager
import com.makemywin.app.BuildConfig
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.models.AppUpdateResponse
import com.makemywin.app.repo.AppUpdateCheckRepo
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.DownloadAppUpdate
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.DownloadingAppUpdate
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateStatus.NoAppUpdate
import com.makemywin.app.utils.asFlow
import com.makemywin.app.utils.log
import com.makemywin.app.utils.taskStateFlow
import com.makemywin.app.utils.unWrapTaskState
import com.makemywin.app.worker.DownloadAPKWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import java.util.UUID
import javax.inject.Inject

@SuppressLint("StaticFieldLeak")
@HiltViewModel
class AppUpdateViewModel @Inject constructor(
    appUpdateCheckRepo: AppUpdateCheckRepo,
    @ApplicationContext private val context: Context,
    private val analytics: AppAnalytics,
) : ViewModel() {

    private val _appUpdateStatusFlow = MutableStateFlow(NoAppUpdate as AppUpdateStatus)
    val appUpdateStatusFlow = _appUpdateStatusFlow.asStateFlow()

    init {
        taskStateFlow { appUpdateCheckRepo.checkAppUpdate(BuildConfig.VERSION_CODE) }
            .unWrapTaskState()
            .onEach {
                if (it.installedVersion < it.latestVersion) {
                    checkAndStartApkDownload(it)
                } else {
                    _appUpdateStatusFlow.value = NoAppUpdate
                }
            }.launchIn(viewModelScope)
    }

    private suspend fun checkAndStartApkDownload(appUpdateResponse: AppUpdateResponse) {
        val runningWorkInfoId = DownloadAPKWorker.getCurrentWorkInfoId(context)
        if (runningWorkInfoId != null) {
            listenForAppInstall(runningWorkInfoId, false)
        } else {
            setAppUpdateStatus(DownloadAppUpdate(
                apkName = appUpdateResponse.apkName,
                url = appUpdateResponse.appLink,
                isOptional = !appUpdateResponse.mandatoryUpdate
            ))
        }
    }

    fun startAppUpdateWorker(appUpdateStatus: DownloadAppUpdate) {
        val id = DownloadAPKWorker.enqueue(
            context = context,
            apkName = appUpdateStatus.apkName,
            url = appUpdateStatus.url
        )
        listenForAppInstall(id, appUpdateStatus.isOptional)
    }

    fun ignoreAppUpdate(){
        setAppUpdateStatus(NoAppUpdate)
    }

    private fun listenForAppInstall(
        workInfoId: UUID,
        isOptional: Boolean,
    ) {
        setAppUpdateStatus(DownloadingAppUpdate(0f, isOptional))
        WorkManager.getInstance(context)
            .getWorkInfoByIdLiveData(workInfoId)
            .asFlow()
            .onEach { workInfo ->
                log(workInfo.toString())
                when (workInfo.state) {
                    State.SUCCEEDED -> {
                        setAppUpdateStatus(NoAppUpdate)
                        analytics.logUpdateEvent()
                    }
                    State.FAILED -> {
                        setAppUpdateStatus(NoAppUpdate)
                    }
                    State.RUNNING -> {
                        val progressData = workInfo.progress
                        val progressValue = progressData.getInt(DownloadAPKWorker.Progress, 0)

                        setAppUpdateStatus(DownloadingAppUpdate(progressValue / 100f, isOptional))
                    }
                    else -> {
                        //do nothing
                    }
                }

            }.launchIn(viewModelScope)
    }

    private fun setAppUpdateStatus(appUpdateStatus: AppUpdateStatus) {
        _appUpdateStatusFlow.value = appUpdateStatus
    }

}

sealed class AppUpdateStatus {
    object NoAppUpdate : AppUpdateStatus()
    sealed class HasAppUpdate(val isOptional: Boolean): AppUpdateStatus()
    class DownloadAppUpdate(val apkName: String, val url: String, isOptional: Boolean) : HasAppUpdate(isOptional)
    class DownloadingAppUpdate(val progress: Float, isOptional: Boolean) : HasAppUpdate(isOptional)
    class ReadyToInstallAppUpdate(val apkName: String, val filePath: String, isOptional: Boolean) : HasAppUpdate(isOptional)
}
