package com.makemywin.app.ui.referral

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.Referral
import com.makemywin.app.preview.sampleReferral
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppTabRowVariant
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.rememberCommonScaffoldState
import com.makemywin.app.ui.profile.components.UserProfileImage
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.launch

@Composable
fun ReferralScreenUI(
    referState: State<TaskState<Referral>>,
    isRefreshing: State<Boolean>,
    balanceInfo: State<TaskState<CashInfo>>,
    onRefresh: () -> Unit,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    onCopyClicked: (String) -> Unit,
    onShareClicked: (String, String) -> Unit
    ) {

    Surface(color = MaterialTheme.colors.primary) {
        referState.Render {
            val coroutineScope = rememberCoroutineScope()
            val tabNames = listOf(
                stringResource(string.refer_friends),
                stringResource(string.you_referred)
            )

            val pagerState = rememberPagerState()


            val commonScaffoldState = rememberCommonScaffoldState()
            CommonScaffold(
                appBar = {
                    AppBar(
                        balanceInfo = balanceInfo,
                        onUserIconClick = onUserIconClick,
                    )
                },
                backgroundColor = MaterialTheme.colors.primary,
                commonScaffoldState = commonScaffoldState,
                modifier = modifier
            ) {
                Column (
                    modifier = modifier.fillMaxSize()
                ){
                    AppTabRowVariant(
                        selectedTabIndex = pagerState.currentPage,
                        tabTextList = tabNames,
                        onTabSelected = { index ->
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        modifier = Modifier.padding(all = Dimens.marginScreen)
                    )
                    HorizontalPager(
                        count = tabNames.size,
                        state = pagerState,
                        key = { tabNames[it] },
                        modifier = Modifier.fillMaxSize()
                    ) { index ->
                        when (index) {
                            0 -> {
                                // Refer Friends UI
                                ReferScreen(it, Modifier, onCopyClicked, onShareClicked, isRefreshing, onRefresh)
                            }
                            1 -> {
                                // You Referred UI
                                ReferralList(it, Modifier, isRefreshing, onRefresh)
                            }
                        }
                    }
                }
            }
        }
    }

}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        title = {
            AppImage(
                model = painterResource(id = drawable.logo_home),
                contentDescription = "Logo"
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
            Box {
                UserProfileImage(
                    imageUrl = "",
                    modifier = Modifier
                        .size(Dimens._32)
                        .clip(CircleShape)
                        .clickable(onClick = onUserIconClick)
                )
                Image(
                    painter = painterResource(id = drawable.ic_profile),
                    contentDescription = "",
                    modifier = Modifier
                        .size(Dimens._12)
                        .align(Alignment.BottomStart)
                )
            }
            Spacer(modifier = Modifier.width(Dimens.marginScreen))
        }
    )
}


@Composable
private fun ReferScreen(
    referral: Referral,
    modifier: Modifier,
    onCopyClicked: (String) -> Unit,
    onShareClicked: (String, String) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit
) {
    val scrollState = rememberScrollState()
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh) {
        Column(modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)){
            Card(modifier = Modifier
                .background(
                    color = AppColors.Black,
                    shape = RoundedCornerShape(Dimens._4),
                )
                .padding(horizontal = Dimens._20)){
                    AppImage(
                        modifier = modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        contentScale = ContentScale.FillBounds,
                        model = referral.bannerUrl)
            }
            ReferralCard(referral)
            TagLine(modifier)
            ShareButtons(referral = referral, modifier, onCopyClicked, onShareClicked)
        }
    }
}

@Composable
private fun TagLine(modifier: Modifier){
    ConstraintLayout(modifier = modifier) {

        val (leftLineRef, textRef, rightLineRef) = createRefs()
        val leftMargin = createGuidelineFromAbsoluteLeft(Dimens.marginScreen)
        val rightMargin = createGuidelineFromAbsoluteRight(Dimens.marginScreen)

        Divider(
            color = AppColors.Gray20,
            thickness = 1.dp,
            modifier = modifier
                .constrainAs(leftLineRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(leftMargin)
                    end.linkTo(textRef.start, 12.dp)
                }
                .alpha(0.25f)
        )
        Text(
            text = "Copy / tap below to share referral code",
            style = AppTypography._12.copy(color = AppColors.White).medium(),
            modifier = Modifier
                .constrainAs(textRef) {
                    start.linkTo(leftLineRef.end)
                    end.linkTo(rightLineRef.start)
                }
                .alpha(0.7f),
        )
        Divider(
            color = AppColors.Gray20,
            thickness = 1.dp,
            modifier = modifier
                .constrainAs(rightLineRef) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(textRef.end, 12.dp)
                    end.linkTo(rightMargin)
                }
                .alpha(0.25f)
        )
    }
}

@Composable
private fun ShareButtons(referral: Referral, modifier: Modifier, onCopyClicked: (String) -> Unit, onShareClicked: (String, String) -> Unit){
    ConstraintLayout(modifier = modifier
        .fillMaxWidth()
        .padding(all = Dimens.marginScreen)
        .padding(bottom = Dimens._60)
    ) {
        Row(Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f).padding(end = Dimens._4)){
                AppButton(
                    onClick = { onCopyClicked(referral.referralKey) },
                    contentPadding = PaddingValues(
                        horizontal = Dimens._14,
                        vertical = Dimens._12
                    ),
                    modifier = modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._8))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = Dimens._8),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = referral.referralKey,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1,
                            modifier = Modifier
                                .padding(start = Dimens._8)
                                .weight(2f),
                            style = AppTypography._14.bold(color = AppColors.White),
                        )
                        Image(
                            painter = painterResource(id = drawable.ic_copy),
                            contentDescription = "Copy",
                            modifier = Modifier.size(Dimens._18)
                        )
                    }
                }
            }
            Box(modifier = Modifier.weight(1f).padding(start = Dimens._4)){
                AppButtonOutlined(
                    onClick = { onShareClicked(referral.shareMessage.text, referral.shareMessage.imageUrl) },
                    contentPadding = PaddingValues(
                        horizontal = Dimens._14,
                        vertical = Dimens._12
                    ),
                    modifier = modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._8))
                ) {
                    Row(
                        modifier = Modifier,
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(string.share_via),
                            style = AppTypography._14.semiBold(color = AppColors.White),
                        )
                        Image(
                            painter = painterResource(id = drawable.ic_share),
                            contentDescription = "Share",
                            modifier = Modifier.padding(horizontal = Dimens._8)
                        )
                        Image(
                            painter = painterResource(id = R.drawable.ic_social_icons),
                            contentDescription = "Social icons",
                            modifier = Modifier.height(Dimens._16)
                        )
                    }
                }
            }
        }
    }
}
@Composable
private fun ReferralCard(referral: Referral) {
    Card(
        elevation = Dimens._0,
        border = BorderStroke(
            width = Dimens._1,
            color = AppColors.Gray20
        ),
        modifier = Modifier
            .padding(Dimens.marginScreen),
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.BlueishGray)
                .padding(vertical = Dimens._8),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            ConstraintLayout(modifier = Modifier.fillMaxWidth()) {

                val (titleRef, dividerRef,firstRow, secondRowRef, thirdRowRef) = createRefs()

                Text(
                    text = "Refer & Earn",
                    style = AppTypography._20.copy(
                        letterSpacing = .25f.sp,
                        color = AppColors.White
                    ).medium(),
                    modifier = Modifier
                        .constrainAs(titleRef) {
                            start.linkTo(parent.start)
                            top.linkTo(parent.top, 12.dp)
                            end.linkTo(parent.end)
                        }
                        .padding(horizontal = Dimens.marginScreen),
                )
                Divider(
                    color = AppColors.Gray20,
                    thickness = 1.dp,
                    modifier = Modifier
                        .constrainAs(dividerRef) {
                            top.linkTo(titleRef.bottom)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                        .padding(all = Dimens._12)
                        .alpha(0.25f)
                )
                Row(modifier = Modifier
                    .constrainAs(firstRow) {
                        top.linkTo(dividerRef.bottom)
                        start.linkTo(parent.start,12.dp)
                    }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_step_one),
                        contentDescription = "Step 1",
                        modifier = Modifier.size(Dimens._32))
                    Column {

                        Text(
                            text = "Share Referral link with friends",
                            style = AppTypography._16.copy(
                                letterSpacing = .22f.sp,
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier.padding(horizontal = Dimens._12))
                        Text(
                            text = "Use the buttons below to invite",
                            style = AppTypography._12.copy(
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier
                                .padding(horizontal = Dimens._12)
                                .padding(top = Dimens._6)
                                .alpha(0.7f))
                    }

                }
                Row(modifier = Modifier
                    .constrainAs(secondRowRef) {
                        top.linkTo(firstRow.bottom,25.dp)
                        start.linkTo(parent.start,12.dp)
                    }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_step_two),
                        contentDescription = "Step 2",
                        modifier = Modifier.size(Dimens._32))
                    Column {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(style = SpanStyle(color = AppColors.Green90)) {
                                    append("₹${referral.constants.referralBonus}")
                                }
                                append(" for you and ")
                                withStyle(style = SpanStyle(color = AppColors.Green90)) {
                                    append("₹${referral.constants.referredUserBonus}")
                                }
                                append(" for your friend on signup")
                            },
                            style = AppTypography._16.copy(
                                letterSpacing = .22f.sp,
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier.padding(horizontal = Dimens._12))
                        Text(
                            text = "When your friend makes their first deposit (min. ₹${referral.constants.minDepositForReferral})",
                            style = AppTypography._12.copy(
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier
                                .padding(horizontal = Dimens._12)
                                .padding(top = Dimens._6)
                                .alpha(0.7f))
                    }

                }
                Row(modifier = Modifier
                    .constrainAs(thirdRowRef) {
                        top.linkTo(secondRowRef.bottom, 25.dp)
                        start.linkTo(parent.start, 12.dp)
                    }
                    .padding(bottom = Dimens._24)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_step_three),
                        contentDescription = "Step 3",
                        modifier = Modifier.size(Dimens._32))
                    Column {
                        Text(
                            text = buildAnnotatedString {
                                append("Get upto ")
                                withStyle(style = SpanStyle(color = AppColors.Green90)) {
                                    append("₹${referral.constants.maxCreditsAllowed}")
                                }
                            },
                            style = AppTypography._16.copy(
                                letterSpacing = .22f.sp,
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier.padding(horizontal = Dimens._12))
                        Text(
                            text = "Invite as many as 10,000 friends and even more",
                            style = AppTypography._12.copy(
                                color = AppColors.White
                            ).medium(),
                            modifier = Modifier
                                .padding(horizontal = Dimens._12)
                                .padding(top = Dimens._6)
                                .alpha(0.7f))
                    }
                }
            }
        }
    }
}


@Composable
private fun ReferralList(referral: Referral, modifier: Modifier, isRefreshing: State<Boolean>, onRefresh: () -> Unit) {
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh) {
        Column(modifier = modifier.fillMaxSize()) {
            referral.referrals.forEach { item ->
                ReferralItem(referralItem = item)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ReferralScreenUIPreview() {
    MakeMyWinTheme {
        ReferralScreenUI(
            referState = rememberTaskStateSuccess(sampleReferral),
            isRefreshing = rememberMutableState(false),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
            onRefresh = {},
            onUserIconClick = {},
            onCopyClicked = {},
            onShareClicked = {_, _->}
        )
    }
}