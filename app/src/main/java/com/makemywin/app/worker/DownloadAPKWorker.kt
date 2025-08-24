package com.makemywin.app.worker

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import androidx.core.content.FileProvider
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.makemywin.app.utils.await
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL
import java.util.UUID

@HiltWorker
class DownloadAPKWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParameters: WorkerParameters,
) : CoroutineWorker(context, workerParameters) {

    @Suppress("BlockingMethodInNonBlockingContext")
    override suspend fun doWork(): Result {

        val apkURL = inputData.getString(APK_URL)
        val fileName = inputData.getString(APK_NAME)

        val data = Data.Builder()

        apkURL.toURLOrNull() ?: return Result.failure(
            data.putString(FAILURE_MESSAGE, "URL is not valid").build()
        )

        return try {
            withContext(Dispatchers.IO) {

                val path = applicationContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).toString() + "/"

                val outputFile = File("$path$fileName.apk")

                if (outputFile.exists()) {
                    setProgress(workDataOf(Progress to 100))
                    openNewVersion(outputFile.path)
                    Result.success(
                        data.putString(SUCCESS_MESSAGE, "APK Downloaded Successfully").build()
                    )
                } else {

                    val directory = File(path)

                    if (!directory.exists()) {
                        directory.mkdirs()
                    }

                    val url = URL(apkURL)
                    val connection = url.openConnection() as HttpURLConnection
                    connection.requestMethod = "GET"
                    connection.connect()

                    val fileOutputStream = FileOutputStream(outputFile)
                    val inputStream = connection.inputStream
                    val totalSize = connection.contentLength.toFloat() //size of apk

                    val buffer = ByteArray(1024)
                    var length: Int
                    var percentageCompleted = 0f
                    var downloaded = 0f

                    launch {
                        while (percentageCompleted < 100f){
                            setProgress(workDataOf(Progress to percentageCompleted.toInt()))
                            delay(500)
                        }
                    }
                    while (inputStream.read(buffer).also { length = it } != -1) {
                        fileOutputStream.write(buffer, 0, length)
                        downloaded += length
                        percentageCompleted = (downloaded * 100 / totalSize)
                    }

                    fileOutputStream.close()
                    inputStream.close()

                    // Open New Version
                    openNewVersion(outputFile.path)
                    Result.success(
                        data.putString(SUCCESS_MESSAGE, "APK Downloaded Successfully").build()
                    )
                }
            }
        } catch (e: MalformedURLException) {
            e.printStackTrace()
            Result.failure(data.putString(FAILURE_MESSAGE, "URL is not valid").build())
        } catch (e: IOException) {
            e.printStackTrace()
            Result.failure(data.putString(FAILURE_MESSAGE, e.message ?: "Unable to install new apk").build())
        }
    }

    private fun openNewVersion(location: String) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.setDataAndType(
            getUriFromFile(location),
            "application/vnd.android.package-archive"
        )
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        applicationContext.startActivity(intent)
    }

    private fun getUriFromFile(filePath: String): Uri {
        return if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
            Uri.fromFile(File(filePath))
        } else {
            FileProvider.getUriForFile(
                applicationContext, applicationContext.packageName + ".provider",
                File(filePath)
            )
        }
    }

    @Suppress("BlockingMethodInNonBlockingContext")
    suspend fun String?.toURLOrNull(): URL? = withContext(Dispatchers.IO) {
        try {
            URL(this@toURLOrNull)
        } catch (e: Exception) {
            null
        }
    }

    companion object {
        private const val APK_URL = "apkURL"
        private const val APK_NAME = "apkName"
        const val Progress = "progress"
        const val FAILURE_MESSAGE = "failureMessage"
        const val SUCCESS_MESSAGE = "successMessage"

        private const val TAG = "DownloadAPKWorker"

        suspend fun getCurrentWorkInfoId(context: Context): UUID? {
            val workFlows = WorkManager.getInstance(context).getWorkInfosByTag(TAG).await()
            val onGoingWorkInfo = workFlows.find {
                !it.state.isFinished
            }
            return onGoingWorkInfo?.id
        }

        fun enqueue(context: Context, apkName: String, url: String): UUID {
            val data = Data.Builder()
                .putString(APK_NAME, apkName)
                .putString(APK_URL, url)
                .build()

            val constraints: Constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val uploadWorkRequest: OneTimeWorkRequest =
                OneTimeWorkRequestBuilder<DownloadAPKWorker>()
                    .setInputData(data)
                    .addTag(TAG)
                    .setConstraints(constraints)
                    .build()

            WorkManager.getInstance(context).enqueue(uploadWorkRequest)

            return uploadWorkRequest.id
        }

    }
}