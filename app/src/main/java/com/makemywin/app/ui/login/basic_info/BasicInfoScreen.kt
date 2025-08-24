package com.makemywin.app.ui.login.basic_info

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavOptionsBuilder
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.VERIFY_REFER_CODE
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.ui.NavGraphs
import com.makemywin.app.ui.destinations.HomeScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date

@Destination(route = "basic-info", navGraph = "login")
@Composable
fun BasicInfoScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<BasicInfoViewModel>()
    val analytics = getAppAnalytics()
    val scope = rememberCoroutineScope()

    /* --- DOB PICKER */
    val mContext = LocalContext.current
    val mYear: Int
    val mMonth: Int
    val mDay: Int
    val mCalendar = Calendar.getInstance()
    mYear = mCalendar.get(Calendar.YEAR)
    mMonth = mCalendar.get(Calendar.MONTH)
    mDay = mCalendar.get(Calendar.DAY_OF_MONTH)
    mCalendar.time = Date()
    val dobPicker = DatePickerDialog( mContext,
        { _: DatePicker, mYear: Int, mMonth: Int, mDayOfMonth: Int ->
            viewModel.onDobChanged("$mYear-${mMonth + 1}-$mDayOfMonth")
        }, mYear, mMonth, mDay
    )
    val cal = Calendar.getInstance()
    cal[cal[Calendar.YEAR] - 18, cal[Calendar.MONTH], cal[Calendar.DAY_OF_MONTH], cal[Calendar.HOUR_OF_DAY], cal[Calendar.MINUTE]] = 0
    dobPicker.datePicker.maxDate = cal.timeInMillis
    // --- DOB PICKER ENDS HERE

    Surface(color = MaterialTheme.colors.primary) {
        BasicInfoScreenUI(
            name = viewModel.nameFlow.collectAsState(),
            dob = viewModel.dob.collectAsState(),
            onNameChanged = viewModel::onNameChanged,
            onDobClicked = {
                dobPicker.show()
            },
            referCode = viewModel.referCodeFlow.collectAsState(),
            referStatus = viewModel.referralStatus.collectAsState(),
            onReferCodeChanged = viewModel::onReferCodeChanged,
            stateList = viewModel.statesList,
            selectedState = viewModel.stateFlow.collectAsState(),
            onChangeStateChanged = viewModel::onStateChanged,
            onNextClicked = {
                analytics.setUserInAnalytics(userName = viewModel.nameFlow.value)
                onNextClicked(viewModel, navigator)
            },
            onVerifyReferCodeClicked = {
                analytics.sendEventForAnalytics(USER_CLICK, VERIFY_REFER_CODE)
                scope.launch {
                    viewModel.verifyReferralKey()
                }
            }
        )
    }
}

private suspend fun onNextClicked(
    viewModel: BasicInfoViewModel,
    navigator: DestinationsNavigator,
) {
    viewModel.updateOnBoardingInfo()
    val options: NavOptionsBuilder.() -> Unit = {
        popUpTo(NavGraphs.login.route) {
            inclusive = true
        }
    }
    navigator.navigate(
        direction = HomeScreenDestination,
        builder = options
    )
}