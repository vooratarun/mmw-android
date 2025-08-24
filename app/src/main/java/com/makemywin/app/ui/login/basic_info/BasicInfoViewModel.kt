package com.makemywin.app.ui.login.basic_info

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.models.REFERRAL_CODE_STATUS.DEFAULT
import com.makemywin.app.models.REFERRAL_CODE_STATUS.NOT_VERIFIED
import com.makemywin.app.models.REFERRAL_CODE_STATUS.VERIFIED
import com.makemywin.app.models.StateInfo
import com.makemywin.app.models.UpdateOnBoardingRequest
import com.makemywin.app.models.VerifyReferralKeyRequest
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.repo.OnBoardingRepo
import com.makemywin.app.utils.DisplayException
import com.makemywin.app.utils.collectAsSnapshotStateList
import com.makemywin.app.utils.taskStateFlow
import com.makemywin.app.utils.unWrapTaskState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class BasicInfoViewModel @Inject constructor(
    private val onBoardingRepo: OnBoardingRepo,
    private val authRepo: AuthRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    val statesList = taskStateFlow {
        onBoardingRepo.fetchOnBoardingInfo().states
    }.unWrapTaskState()
        .collectAsSnapshotStateList(viewModelScope)

    suspend fun updateOnBoardingInfo() {
        _nameFlow.value = _nameFlow.value.ifEmpty { "Optimus Prime#${(0..9999).random()}#" }
        onBoardingRepo.updateOnBoardingInfo(
            updateOnBoardingRequest = UpdateOnBoardingRequest(
                name = _nameFlow.value,
                stateId = _stateFlow.value.id,
                dob = _dob.value,
                deviceToken = authRepo.getDeviceId(),
                referralKey = _referCodeFlow.value
            )
        )

        analytics.setUserSignUpEvent(_nameFlow.value, stateSelected = _stateFlow.value.id)
        authRepo.setIsBasicInfoSaved(true)
    }

    suspend fun verifyReferralKey(){
        try {
            val response = authRepo.verifyReferralKey(VerifyReferralKeyRequest(referralKey = _referCodeFlow.value))
            if(response)
                _referralStatus.value = VERIFIED
        }catch (e: DisplayException){
            _referralStatus.value = NOT_VERIFIED
        }
    }

    private val _nameFlow = MutableStateFlow("")
    val nameFlow = _nameFlow.asStateFlow()

    private val _dob = MutableStateFlow("")
    val dob = _dob.asStateFlow()

    private val _referCodeFlow = MutableStateFlow("")
    val referCodeFlow = _referCodeFlow.asStateFlow()

    private val _referralStatus = MutableStateFlow(DEFAULT)
    val referralStatus = _referralStatus.asStateFlow()

    private val _stateFlow = MutableStateFlow(StateInfo.EMPTY)
    val stateFlow = _stateFlow.asStateFlow()

    fun onNameChanged(name: String) {
        _nameFlow.value = name
    }

    fun onDobChanged(dob: String) {
        _dob.value = dob
    }

    fun onReferCodeChanged(referCode: String) {
        _referCodeFlow.value = referCode
        _referralStatus.value = DEFAULT
    }

    fun onStateChanged(stateInfo: StateInfo) {
        _stateFlow.value = stateInfo
    }

}