package com.makemywin.app.ui.login.basic_info

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.dimen
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.models.REFERRAL_CODE_STATUS
import com.makemywin.app.models.REFERRAL_CODE_STATUS.DEFAULT
import com.makemywin.app.models.REFERRAL_CODE_STATUS.VERIFIED
import com.makemywin.app.models.StateInfo
import com.makemywin.app.preview.sampleStateInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.login.basic_info.BasicInfoBottomSheetState.None
import com.makemywin.app.ui.login.basic_info.BasicInfoBottomSheetState.SelectStateSheet
import com.makemywin.app.ui.utils.compose.appOutlinedTextFieldColors
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun BasicInfoScreenUI(
    name: State<String>,
    dob: State<String>,
    onNameChanged: (String) -> Unit,
    onDobClicked: () -> Unit,
    referCode: State<String>,
    referStatus: State<REFERRAL_CODE_STATUS>,
    onReferCodeChanged: (String) -> Unit,
    onVerifyReferCodeClicked: (String) -> Unit,
    stateList: List<StateInfo>,
    selectedState: State<StateInfo>,
    onChangeStateChanged: (StateInfo) -> Unit,
    onNextClicked: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bottomSheetState = rememberMutableState(value = None)
    ConstraintLayout(modifier = Modifier
        .fillMaxSize()
        .padding(
            horizontal = dimensionResource(id = dimen.spacing_layout_horizontal),
            vertical = dimensionResource(id = dimen.spacing_layout_vertical)
        )) {
        val (headingRef, s1Ref, enterNameRef, s2Ref, dobRef, s3Ref, stateRef, s4Ref, enterReferCodeRef, verifyBtnRef, referCodeErrorRef, playNowRef) = createRefs()


        Text(
            text = stringResource(string.tell_us_about_yourself),
            style = AppTypography._20.semiBold().copy(color = AppColors.White),
            modifier = Modifier.constrainAs(headingRef){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        )

        Spacer(modifier = Modifier
            .requiredHeight(Dimens._24)
            .constrainAs(s1Ref) {
                top.linkTo(headingRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })

        NameUI(
            name = name,
            onNameChanged = onNameChanged,
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(enterNameRef) {
                    top.linkTo(s1Ref.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )

        Spacer(modifier = Modifier
            .requiredHeight(Dimens._24)
            .constrainAs(s2Ref) {
                top.linkTo(enterNameRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })

        OutlinedTextField(
            value = dob.value,
            onValueChange = {},
            enabled = false,
            readOnly = true,
            placeholder = {
                Text(text = "YYYY-MM-DD")
            },
            label = {
                Text(text = stringResource(string.enter_your_dob))
            },
            colors = TextFieldDefaults.appOutlinedTextFieldColors(),
            modifier = modifier
                .fillMaxWidth()
                .clickable {
                    onDobClicked()
                }
                .constrainAs(dobRef) {
                    top.linkTo(s2Ref.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
        )

        Spacer(modifier = Modifier
            .requiredHeight(Dimens._24)
            .constrainAs(s3Ref) {
                top.linkTo(dobRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(stateRef) {
                top.linkTo(s3Ref.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        ) {
            StateUI(
                selectedState = selectedState,
                onChangeStateClick = {
                    bottomSheetState.value = SelectStateSheet
                },
                modifier = Modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.requiredHeight(Dimens._20))
            Text(
                text = stringResource(string.text_region_restrictions),
                modifier = modifier.alpha(alpha = .7f),
                style = AppTypography._10.copy(
                    letterSpacing = 0.sp,
                    lineHeight = 20.sp,
                    color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
                )
            )
        }

        Spacer(modifier = Modifier
            .requiredHeight(Dimens._24)
            .constrainAs(s4Ref) {
                top.linkTo(stateRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })
        ReferCodeUI(
            referCode = referCode,
            onReferCodeChanged = onReferCodeChanged,
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(enterReferCodeRef) {
                    top.linkTo(s4Ref.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )
        Text(
            text = if(referStatus.value == VERIFIED) "Referral code applied" else "Incorrect referral code",
            style = AppTypography._14.medium().copy(color = if(referStatus.value == VERIFIED) AppColors.Green80 else AppColors.Red100),
            modifier = Modifier
                .padding(top = Dimens._8)
                .constrainAs(referCodeErrorRef) {
                    top.linkTo(enterReferCodeRef.bottom)
                    start.linkTo(parent.start)
                }
                .alpha(if (referStatus.value == DEFAULT) 0f else 1f)
        )

        AppButton(
            onClick = { onVerifyReferCodeClicked(referCode.value) },
            enabled = referCode.value.isNotEmpty(),
            modifier = Modifier
                .padding(horizontal = Dimens._16, vertical = Dimens._4)
                .padding(top = Dimens._4)
                .constrainAs(verifyBtnRef) {
                    end.linkTo(enterReferCodeRef.end)
                    top.linkTo(enterReferCodeRef.top)
                    bottom.linkTo(enterReferCodeRef.bottom)
                },
            contentPadding = PaddingValues(vertical = Dimens._6, horizontal = Dimens._16)
        ) {
            Text(
                text = if(referStatus.value == VERIFIED) "Verified" else "Verify",
                style = AppTypography._14.semiBold(color = MaterialTheme.colors.primary)
            )
        }

        val coroutineScope = rememberCoroutineScope()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .constrainAs(playNowRef) {
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            verticalArrangement = Arrangement.Bottom
        ){
            Box(modifier = Modifier
                .fillMaxWidth()
            ) {
                NextButton(
                    text = stringResource(string.play_now),
                    onNextClicked = onNextClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(bottom = Dimens._8),
                )
            }
        }
    }

    Box {
        when (bottomSheetState.value) {
            SelectStateSheet -> {
                SelectStateBottomSheet(
                    states = stateList,
                    selectedState = selectedState.value,
                    onClick = onChangeStateChanged,
                    onDismiss = {
                        bottomSheetState.value = None
                    }
                )
            }
            None -> {}
        }
    }
}

@Composable
private fun NameUI(
    name: State<String>,
    onNameChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = name.value,
        onValueChange = onNameChanged,
        label = {
            Text(text = stringResource(string.enter_your_name_optional))
        },
        colors = TextFieldDefaults.appOutlinedTextFieldColors(),
        modifier = modifier,
    )
}

@Composable
private fun ReferCodeUI(
    referCode: State<String>,
    onReferCodeChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = referCode.value,
        onValueChange = onReferCodeChanged,
        label = {
            Text(text = stringResource(string.enter_refer_code_optional))
        },
        colors = TextFieldDefaults.appOutlinedTextFieldColors(),
        modifier = modifier,
    )
}

@Composable
private fun StateUI(
    selectedState: State<StateInfo>,
    onChangeStateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = selectedState.value.name,
        onValueChange = { },
        trailingIcon = {
            IconButton(onClick = onChangeStateClick) {
                Icon(
                    painter = painterResource(id = drawable.ic_down_arrow_head),
                    contentDescription = stringResource(string.select_state)
                )
            }
        },
        label = {
            Text(text = stringResource(string.select_your_state_star))
        },
        singleLine = true,
        readOnly = true,
        colors = TextFieldDefaults.appOutlinedTextFieldColors(),
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onChangeStateClick),
    )
}

@Composable
private fun NextButton(
    text: String,
    onNextClicked: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppButton(
        onClick = onNextClicked,
        modifier = modifier,
        contentPadding = PaddingValues(Dimens._12)
    ) {
        Text(
            text = text,
            style = AppTypography._16.semiBold(color = MaterialTheme.colors.primary)
        )
    }
}

enum class BasicInfoBottomSheetState {
    None, SelectStateSheet
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun BasicInfoScreenPreview() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            val name = rememberMutableState(value = "")
            val dob = rememberMutableState(value = "")
            val referCode = rememberMutableState(value = "")
            val stateInfo = rememberMutableState(value = StateInfo.EMPTY)
            val referStatus = rememberMutableState(value = DEFAULT)
            BasicInfoScreenUI(
                name = name,
                dob = dob,
                onDobClicked = {},
                onNameChanged = {
                    name.value = it
                },
                referCode = referCode,
                referStatus = referStatus,
                onReferCodeChanged = {
                    referCode.value = it
                },
                stateList = sampleStateInfo,
                selectedState = stateInfo,
                onChangeStateChanged = {
                    stateInfo.value = it
                },
                onVerifyReferCodeClicked = {},
                onNextClicked = {}
            )
        }
    }
}
