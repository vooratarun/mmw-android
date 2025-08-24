package com.makemywin.app.ui.profile

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.UserInfo
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.repo.ProfileRepo
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepo: AuthRepo,
    private val profileRepo: ProfileRepo,
) : ViewModel() {

    val username = mutableStateOf("")
    val dob = mutableStateOf("")

    private val _profileTask = Task {
        profileRepo.fetchProfile().also {
            username.value = it.getUserName()
            dob.value = it.getUserDob()
        }
    }
    val profileFlow = _profileTask.taskStateFlow.stateIn(viewModelScope)

    suspend fun logout() {
        authRepo.clearData()
    }

    suspend fun saveUserInfo(user: UserInfo) {
        profileRepo.updateUserProfile(user)
    }

    fun refresh(){
        _profileTask.refresh()
    }

}