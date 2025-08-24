package com.makemywin.app.ui.profile.editProfile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.models.UserAddress
import com.makemywin.app.models.UserGender
import com.makemywin.app.models.UserInfo
import com.makemywin.app.preview.sampleUserInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.rememberCommonBottomSheetScaffoldState
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getPinCode
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun EditProfileScreenUI(
    userInfoState: State<TaskState<UserInfo>>,
    updateUserInfo: suspend (UserInfo) -> Unit,
    onDobClicked: () -> Unit,
    userDob: MutableState<String>,
) {

    val showGenderSelection = rememberMutableState(value = false)
    val selectedGender = rememberMutableState(value = UserGender.Male)
    val commonBottomSheetScaffoldState = rememberCommonBottomSheetScaffoldState()
    BottomSheetScaffold(
        topBar = { AppBar(modifier = Modifier) },
        scaffoldState = commonBottomSheetScaffoldState.bottomSheetScaffoldState,
        sheetGesturesEnabled = true,
        sheetPeekHeight = Dimens._0,
        sheetContent = {
            AnimatedVisibility(visible = showGenderSelection.value) {
                SelectGenderBottomSheet(
                    selectedGender = selectedGender,
                    onGenderSelected = {
                        selectedGender.value = it
                        showGenderSelection.value = false
                    }
                )
            }
        }
    ) {
        ChangeInfoUI(
            userInfoState = userInfoState,
            userDob = userDob,
            updateUserInfo = updateUserInfo,
            selectedGender = selectedGender,
            showGenderSelection = showGenderSelection,
            onDobClicked = onDobClicked
        )
    }
}

@Composable
private fun SelectGenderBottomSheet(
    onGenderSelected: (UserGender) -> Unit,
    selectedGender: MutableState<UserGender>
){
    Column(
        modifier = Modifier.padding(Dimens.marginScreen)
    ) {
        Text(
            text = "Select your gender",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = AppTypography._16.semiBold(color = AppColors.Black)
        )
        Spacer(modifier = Modifier.height(Dimens._16))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onGenderSelected(UserGender.Male) }
        ) {
            RadioButton(
                selected = selectedGender.value==UserGender.Male,
                colors = RadioButtonDefaults.colors(selectedColor = AppColors.Green95),
                onClick = { onGenderSelected(UserGender.Male) }
            )
            Text(
                text = UserGender.Male.name,
                modifier = Modifier.fillMaxWidth(),
                style = AppTypography._16.medium()
            )
        }
        Spacer(modifier = Modifier.height(Dimens._6))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onGenderSelected(UserGender.Male) }
        ) {
            RadioButton(
                selected = selectedGender.value==UserGender.Female,
                onClick = { onGenderSelected(UserGender.Female) },
                colors = RadioButtonDefaults.colors(selectedColor = AppColors.Green95)
            )
            Text(
                text = UserGender.Female.name,
                modifier = Modifier.fillMaxWidth(),
                style = AppTypography._16.medium()
            )
        }
        Spacer(modifier = Modifier.height(Dimens._6))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onGenderSelected(UserGender.Male) }
        ) {
            RadioButton(
                selected = selectedGender.value==UserGender.Other,
                onClick = { onGenderSelected(UserGender.Other) },
                colors = RadioButtonDefaults.colors(selectedColor = AppColors.Green95)
            )
            Text(
                text = UserGender.Other.name,
                modifier = Modifier.fillMaxWidth(),
                style = AppTypography._16.medium()
            )
        }
    }
}

@Composable
private fun AppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = stringResource(string.edit_profile),
                style = AppTypography._16.semiBold()
            )
        },
        modifier = modifier
    )
}



@Composable
private fun ChangeInfoUI(
    userInfoState: State<TaskState<UserInfo>>,
    updateUserInfo: suspend (UserInfo) -> Unit,
    modifier: Modifier = Modifier,
    selectedGender: MutableState<UserGender>,
    showGenderSelection: MutableState<Boolean>,
    onDobClicked: () -> Unit,
    userDob: MutableState<String>,
) {
    userInfoState.Render { userInfo ->

        val userName = rememberMutableState(value = userInfo.name)
        val email = rememberMutableState(value = userInfo.email)
        val addressLine = rememberMutableState(value = userInfo.address?.getUserAddressLine())
        val addressPin = rememberMutableState(value = userInfo.address?.getUserAddressPin())
        val addressCity = rememberMutableState(value = userInfo.address?.getUserAddressCity())
        val addressCountry = rememberMutableState(value = userInfo.address?.getUserAddressCountry())
        val softKeyboardController = LocalSoftwareKeyboardController.current
        val colors = TextFieldDefaults.outlinedTextFieldColors(disabledTextColor = AppColors.Black)

        val scrollState = rememberScrollState()
        Column(
            modifier = modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(Dimens.marginScreen)
        ) {
            OutlinedTextField(
                value = userName.value?:"",
                onValueChange = {
                    userName.value = it
                },
                singleLine = true,
                label = {
                    Text(
                        text = stringResource(string.name)+"(As per Aadhar)"
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = email.value?:"",
                onValueChange = {
                    email.value = it
                },
                label = {
                    Text(
                        text = stringResource(string.email),
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = userInfo.mobileNo,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text(
                        text = stringResource(string.phone_number)+"*",
                    )
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Text(
                text = stringResource(string.can_not_change_number),
                style = AppTypography._12.normal(),
            )
            Spacer(modifier = Modifier.height(Dimens._20))
            OutlinedTextField(
                value = userDob.value,
                onValueChange = {},
                enabled = false,
                readOnly = true,
                textStyle = TextStyle.Default.copy(color = colors.textColor(enabled = false).value),
                placeholder = {
                    Text(
                        text = "YYYY-MM-DD",
                    )
                },
                label = {
                    Text(
                        text = stringResource(string.date_of_birth)+"*",
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .clickable { onDobClicked() }
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = selectedGender.value.name,
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showGenderSelection.value = true },
                readOnly = true,
                enabled = false,
                singleLine = true,
                textStyle = TextStyle.Default.copy(color = colors.textColor(enabled = false).value),
                label = {
                    Text(
                        text = "Gender"
                    )
                }
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = addressLine.value?:"",
                onValueChange = {
                    addressLine.value = it
                },
                label = {
                    Text(
                        text = "Address line",
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = addressPin.value?:"",
                onValueChange = {
                    addressPin.value = it.getPinCode()
                },
                label = {
                    Text(
                        text = "Pin code",
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number).copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = addressCity.value?:"",
                onValueChange = {
                    addressCity.value = it
                },
                label = {
                    Text(
                        text = "City",
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            OutlinedTextField(
                value = addressCountry.value?:"",
                onValueChange = {
                   addressCountry.value = it
                },
                label = {
                    Text(
                        text = "Country",
                    )
                },
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions {
                    softKeyboardController?.hide()
                },
                modifier = modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(Dimens._16))
            AppButton(
                onClick = {
                    softKeyboardController?.hide()
                    if(userDob.value.isEmpty()){
                        showToast("Enter DOB")
                    } else {
                        updateUserInfo(
                            userInfo.copy(
                                name = userName.value,
                                dob = userDob.value,
                                email = email.value,
                                address = UserAddress(
                                    addressLine = addressLine.value,
                                    city = addressCity.value,
                                    pin = addressPin.value,
                                    country = addressCountry.value,
                                )
                            )
                        )
                    }
                },
                modifier = modifier
                    .fillMaxWidth()

            ) {
                Text(
                    text = stringResource(string.save),
                    style = AppTypography._16.semiBold(color = MaterialTheme.colors.onPrimary)
                )
            }
        }
    }
}


@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ProfileScreenUIPreview() {
    MakeMyWinTheme {
        EditProfileScreenUI(
            userInfoState = rememberTaskStateSuccess(value = sampleUserInfo[0]),
            updateUserInfo = {},
            onDobClicked = {},
            userDob = rememberMutableState(value = "2022/12/22")
        )
    }
}
