package com.makemywin.app.base

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.core.view.WindowCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.Factory
import com.makemywin.app.R
import com.makemywin.app.network.MyState
import com.makemywin.app.network.NetworkStatusTracker
import com.makemywin.app.network.NetworkStatusViewModel
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.ui.common.NoInternetPlaceHolder

abstract class ComposeActivity : FragmentActivity() {

    private val viewModel: NetworkStatusViewModel by lazy {
        ViewModelProvider(
            this,
            object : Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val networkStatusTracker = NetworkStatusTracker(this@ComposeActivity)
                    return NetworkStatusViewModel(networkStatusTracker) as T
                }
            },
        )[NetworkStatusViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)
        setContent {
            MakeMyWinTheme {
                viewModel.state.observe(this) { state ->
                    when (state) {
                        MyState.Connected ->  {
                            setContent {
                                MakeMyWinTheme {
                                    Content()
                                }
                            }
                        }
                        MyState.Disconnected -> {
                            setContent {
                                MakeMyWinTheme {
                                    NoInternetPlaceHolder()
                                }
                            }
                        }
                    }
                }

            }
        }
    }

    @Composable
    abstract fun Content()

}