package com.makemywin.app.custom

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.makemywin.app.utils.getActivity

@Composable
inline fun <reified VM : ViewModel> activityViewModel(): VM {
    return hiltViewModel(viewModelStoreOwner = getActivity())
}
