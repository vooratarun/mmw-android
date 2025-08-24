package com.makemywin.app.ui.profile.editProfile

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.ui.profile.ProfileViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import java.util.Calendar
import java.util.Date

@Destination(route = "edit-profile")
@Composable
fun EditProfileScreen(
    navigator: DestinationsNavigator,
) {
    val context = LocalContext.current
    val profileViewModel = hiltViewModel<ProfileViewModel>()
    val analytics = getAppAnalytics()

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
            profileViewModel.dob.value = "$mYear-${mMonth + 1}-$mDayOfMonth"
        }, mYear, mMonth, mDay
    )
    val cal = Calendar.getInstance()
    cal[cal[Calendar.YEAR] - 18, cal[Calendar.MONTH], cal[Calendar.DAY_OF_MONTH], cal[Calendar.HOUR_OF_DAY], cal[Calendar.MINUTE]] = 0
    dobPicker.datePicker.maxDate = cal.timeInMillis
    // --- DOB PICKER ENDS HERE

    EditProfileScreenUI(
        userInfoState = profileViewModel.profileFlow.collectAsState(),
        updateUserInfo = { userInfo ->
            profileViewModel.saveUserInfo(userInfo)
            navigator.popBackStack()
        },
        userDob = profileViewModel.dob,
        onDobClicked = {
            dobPicker.show()
        }
    )
}
