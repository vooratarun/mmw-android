package com.makemywin.app.utils.auth

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts.StartIntentSenderForResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import com.google.android.gms.auth.api.Auth
import com.google.android.gms.auth.api.credentials.Credential
import com.google.android.gms.auth.api.credentials.HintRequest
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.GoogleApiClient.Builder
import com.google.android.gms.tasks.Task
import com.makemywin.app.receivers.MySMSBroadcastReceiver
import com.makemywin.app.utils.getActivity
import kotlinx.coroutines.launch
import timber.log.Timber

@Composable
fun LaunchPhoneNumberHintRequest(
    onNumberSelected: (String) -> Unit,
) {

    val activity = getActivity()
    val googleApiClient = remember {
        Builder(activity)
            .addApi(Auth.CREDENTIALS_API)
            .build()
    }
    val phoneNumberHintLauncher = rememberLauncherForActivityResult(StartIntentSenderForResult()) {
        try {
            val credential: Credential = it.data?.getParcelableExtra(Credential.EXTRA_KEY)
                ?: return@rememberLauncherForActivityResult
            onNumberSelected(credential.id.takeLast(10))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    LaunchedEffect(Unit) {
        val hintRequest = HintRequest.Builder()
            .setPhoneNumberIdentifierSupported(true)
            .build()

        val pendingIntent = Auth.CredentialsApi.getHintPickerIntent(googleApiClient, hintRequest)
        phoneNumberHintLauncher.launch(IntentSenderRequest.Builder(pendingIntent).build())
    }

}

@Composable
fun LaunchOtpListener(
    onOtpReceived: suspend (String) -> Unit,
) {

    // Starts SmsRetriever, which waits for ONE matching SMS message until timeout
    // (5 minutes). The matching SMS message will be sent via a Broadcast Intent with
    // action SmsRetriever#SMS_RETRIEVED_ACTION.

    val activity = getActivity()
    LaunchedEffect(key1 = activity) {
        launch {
            MySMSBroadcastReceiver.otpFlow.collect {
                onOtpReceived(it)
            }
        }
        val client = SmsRetriever.getClient(activity/* context */)
        val task: Task<Void> = client.startSmsRetriever()

        // Listen for success/failure of the start Task. If in a background thread, this
        // can be made blocking using Tasks.await(task, [timeout]);
        task.addOnSuccessListener {
            // Successfully started retriever, expect broadcast intent
            // ...

        }

        task.addOnFailureListener {
            // Failed to start retriever, inspect Exception for more details
            // ...
            Timber.e(it)
        }
    }

}
