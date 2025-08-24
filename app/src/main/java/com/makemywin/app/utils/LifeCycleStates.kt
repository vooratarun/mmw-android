package com.makemywin.app.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle.Event.ON_ANY
import androidx.lifecycle.Lifecycle.Event.ON_CREATE
import androidx.lifecycle.Lifecycle.Event.ON_DESTROY
import androidx.lifecycle.Lifecycle.Event.ON_PAUSE
import androidx.lifecycle.Lifecycle.Event.ON_RESUME
import androidx.lifecycle.Lifecycle.Event.ON_START
import androidx.lifecycle.Lifecycle.Event.ON_STOP
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

@Composable
fun LifeCycleStates(
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
    onLifeCycleStateChanged: (LifeCycleState) -> Unit,
) {
    // Safely update the current lambdas when a new one is provided
    val currentLifeCycleState by rememberUpdatedState(onLifeCycleStateChanged)

    // If `lifecycleOwner` changes, dispose and reset the effect
    DisposableEffect(lifecycleOwner) {
        // Create an observer that triggers our remembered callbacks
        // for sending analytics events
        val observer = LifecycleEventObserver { _, event ->

            when (event) {
                ON_START -> currentLifeCycleState(LifeCycleState.ON_START)
                ON_CREATE -> currentLifeCycleState(LifeCycleState.ON_CREATE)
                ON_RESUME -> currentLifeCycleState(LifeCycleState.ON_RESUME)
                ON_PAUSE -> currentLifeCycleState(LifeCycleState.ON_PAUSE)
                ON_STOP -> currentLifeCycleState(LifeCycleState.ON_STOP)
                ON_DESTROY -> currentLifeCycleState(LifeCycleState.ON_DESTROY)

                ON_ANY -> {
                    //do nothing
                }
            }
        }

        // Add the observer to the lifecycle
        lifecycleOwner.lifecycle.addObserver(observer)

        // When the effect leaves the Composition, remove the observer
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}

enum class LifeCycleState {
    ON_CREATE, ON_START, ON_RESUME, ON_PAUSE, ON_STOP, ON_DESTROY
}