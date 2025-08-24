package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ProvideTextStyle
import androidx.compose.material.ScrollableTabRow
import androidx.compose.material.Tab
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun GradientTabRow(
    selectedTabIndex: Int,
    tabTextList: List<String>,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
) {
    GradientTabRow(
        selectedTabIndex = selectedTabIndex,
        shape = shape,
        modifier = modifier,
    ) {
        tabTextList.forEachIndexed { index, title ->
            Box(
                modifier = Modifier
                    .padding(horizontal = Dimens._6)
                    .border(
                        width = if(selectedTabIndex==index) Dimens._0 else Dimens._1,
                        color = AppColors.Gray85,
                        shape = shape
                    )
                    .clickable {
                        onTabSelected(index)
                    }
            ) {
                Text(
                    text = title,
                    modifier = Modifier
                        .padding(Dimens._8)
                        .align(Alignment.Center),
                    textAlign = TextAlign.Center
                )

            }
        }
    }
}

@Composable
fun GradientTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
    tabs: @Composable () -> Unit,
) {
    ScrollableTabRow(
        selectedTabIndex = selectedTabIndex,
        backgroundColor = MaterialTheme.colors.primary,
        edgePadding = Dimens.marginScreen,
        modifier = modifier.clip(shape),
        indicator = { tabPositions ->
            TabIndicator(
                shape = shape,
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex])
            )
        },
        tabs = {
            ProvideTextStyle(AppTypography._12.medium(), content = tabs)
        }
    )
}

@Composable
private fun TabIndicator(
    shape: Shape,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier
            .fillMaxSize()
            .padding(horizontal = Dimens._6)
            .zIndex(-1f)
            .clip(shape)
            .background(AppGradients.Green.horizontalGradient)
    )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun GradientTabRowPreview() {
    MakeMyWinTheme {
        val selectedTabIndex = rememberMutableState(value = 0)
        GradientTabRow(selectedTabIndex.value) {
            Tab(selected = true, onClick = { selectedTabIndex.value = 0 }) {
                Text(
                    "123",
                    modifier = Modifier.padding(Dimens._8)
                )
            }
            Tab(selected = false, onClick = { selectedTabIndex.value = 1 }) {
                Text(
                    "123",
                    modifier = Modifier.padding(Dimens._8)
                )
            }
            Tab(selected = false, onClick = { selectedTabIndex.value = 2 }) {
                Text(
                    "123",
                    modifier = Modifier.padding(Dimens._8)
                )
            }
        }
    }
}