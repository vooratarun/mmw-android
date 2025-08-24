package com.makemywin.app.network

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.Dispatchers

sealed class MyState {
    object Connected : MyState()
    object Disconnected : MyState()
}

class NetworkStatusViewModel(
    networkStatusTracker: NetworkStatusTracker,
) : ViewModel() {

    val state =
        networkStatusTracker.networkStatus
            .map(
                onUnavailable = { MyState.Disconnected },
                onAvailable = { MyState.Connected },
            )
            .asLiveData(Dispatchers.IO)
}