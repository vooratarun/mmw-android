package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement.Absolute.SpaceAround
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ProvideTextStyle
import androidx.compose.material.Tab
import androidx.compose.material.TabRow
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun AppTabRow(
    selectedTabIndex: Int,
    tabTextList: List<String>,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
) {
    AppTabRow(
        selectedTabIndex = selectedTabIndex,
        shape = shape,
        modifier = modifier,
    ) {
        tabTextList.forEachIndexed { index, title ->
            val isSelected = selectedTabIndex == index
            Tab(
                selected = isSelected,
                onClick = { onTabSelected(index) },
            ) {
                Text(
                    text = title,
                    modifier = Modifier.padding(Dimens._8)
                )

            }
        }
    }
}

@Composable
fun AppTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
    backgroundColor: Color = AppColors.Gray20,
    tabs: @Composable () -> Unit,
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        backgroundColor = backgroundColor,
        contentColor = MaterialTheme.colors.onBackground,
        modifier = modifier.clip(shape),
        indicator = { tabPositions ->
            TabIndicator(
                shape = shape,
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex])
            )
        },
        tabs = {
            ProvideTextStyle(AppTypography._12.semiBold(), content = tabs)
        }
    )
}

@Composable
fun SportsAppTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
    backgroundColor: Color = AppColors.Gray20,
    tabs: @Composable () -> Unit,
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        backgroundColor = backgroundColor,
        contentColor = MaterialTheme.colors.onBackground,
        modifier = modifier.clip(shape),
        indicator = { tabPositions ->
            TabIndicator(
                shape = shape,
                background = AppColors.Black,
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex])
            )
        },
        tabs = {
            ProvideTextStyle(AppTypography._12.semiBold(), content = tabs)
        }
    )
}

@Composable
fun AppTabRowVariant(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
    tabs: @Composable () -> Unit,
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        backgroundColor = AppColors.BlueishGray,
        contentColor = MaterialTheme.colors.onBackground,
        modifier = modifier
            .clip(shape)
            .border(width = 1.dp, color = AppColors.Gray70, RoundedCornerShape(8.dp)),
        indicator = { tabPositions ->
            TabIndicator(
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .tabIndicatorOffset(tabPositions[selectedTabIndex])
            )
        },
        tabs = {
            ProvideTextStyle(AppTypography._12.semiBold(), content = tabs)
        }
    )
}

@Composable
fun AppTabRowVariant(
    selectedTabIndex: Int,
    tabTextList: List<String>,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small){

    AppTabRowVariant(
        selectedTabIndex = selectedTabIndex,
        shape = shape,
        modifier = modifier,
    ) {
        tabTextList.forEachIndexed { index, title ->
            val isSelected = selectedTabIndex == index
            Tab(
                selected = isSelected,
                onClick = { onTabSelected(index) },
            ) {
                Text(
                    text = title,
                    modifier = Modifier.padding(vertical = Dimens._12),
                    style = AppTypography._12.semiBold(color = if(index == selectedTabIndex) AppColors.Black else AppColors.White)
                )

            }
        }
    }
}

@Composable
private fun TabIndicator(
    shape: Shape,
    modifier: Modifier = Modifier,
    background: Color = Color.White
) {
    Box(
        modifier
            .fillMaxSize()
            .padding(Dimens._2)
            .zIndex(-1f)
            .clip(shape)
            .background(color = background)
    )
}

@Composable
fun SportsTabRow(
    selectedTabIndex: Int,
    tabTextList: List<String>,
    tabIconsList: List<Painter>,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.small,
) {
    SportsAppTabRow(
        selectedTabIndex = selectedTabIndex,
        backgroundColor = AppColors.Black,
        shape = shape,
        modifier = modifier,
    ) {
        tabTextList.forEachIndexed { index, title ->
            val isSelected = selectedTabIndex == index
            Tab(
                selected = isSelected,
                onClick = { onTabSelected(index) }
            ) {
                Row(
                    horizontalArrangement = SpaceAround,
                    verticalAlignment = CenterVertically,
                    modifier = Modifier.wrapContentHeight().padding(horizontal = Dimens._4)
                ) {
                    Row(
                        verticalAlignment = CenterVertically,
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(20f)).background(if(isSelected)AppColors.Green80 else AppColors.White)
                    ) {
                        AppImage(
                            model = tabIconsList[index],
                            contentDescription = null,
                            modifier = Modifier
                                .padding(horizontal = Dimens._8)
                        )
                        Text(
                            text = title,
                            style = AppTypography._10.semiBold().copy(color = if(!isSelected) AppColors.Gray70 else AppColors.Black),
                            modifier = Modifier
                                .padding(vertical = Dimens._12)
                                .padding(end = Dimens._8)
                        )
                    }
                }

            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun AppTabRowPreview() {
    MakeMyWinTheme {
        val selectedTabIndex = rememberMutableState(value = 0)
        AppTabRow(selectedTabIndex.value) {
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
