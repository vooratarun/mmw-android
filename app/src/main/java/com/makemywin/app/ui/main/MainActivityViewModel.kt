package com.makemywin.app.ui.main

import androidx.lifecycle.ViewModel
import com.makemywin.app.repo.AuthRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    authRepo: AuthRepo,
) : ViewModel() {

    val isLoggedInFlow = authRepo.isLoggedInFlow()
}