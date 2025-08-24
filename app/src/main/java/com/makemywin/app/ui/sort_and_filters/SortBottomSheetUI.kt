package com.makemywin.app.ui.sort_and_filters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.SortOption
import com.makemywin.app.models.SortOption.InvestHighToLow
import com.makemywin.app.models.SortOption.InvestLowToHigh
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.models.SortOption.SpotsMaxToMin
import com.makemywin.app.models.SortOption.SpotsMinToMax
import com.makemywin.app.models.SortOption.WinningsMaxToMin
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun SortUI(
    modifier: Modifier = Modifier,
    selectedSortOption: SortOption,
    onSortSelected: (SortOption) -> Unit
){
    Column(
        modifier = modifier.padding(Dimens.marginScreen)
    ) {
        Row {
            Text(
                text = stringResource(string.sort_by),
                style = AppTypography._20.semiBold(),
                modifier = Modifier.weight(1f)
            )
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.weight(1f)
            ){
                AppImage(
                    model = R.drawable.ic_close,
                    modifier = Modifier
                        .size(Dimens._18)
                        .alpha(0.5f)
                        .clickable {
                        onSortSelected(selectedSortOption)
                    }
                )
            }
        }
        Spacer(modifier = Modifier.height(Dimens._16))
        SortingItem(selected = selectedSortOption==Relevance, text = stringResource(string.sort_option_one), onSortSelected = { onSortSelected(Relevance) })
        SortingItem(selected = selectedSortOption==InvestLowToHigh, text = stringResource(string.sort_option_two), onSortSelected = { onSortSelected(InvestLowToHigh) })
        SortingItem(selected = selectedSortOption==InvestHighToLow, text = stringResource(string.sort_option_three), onSortSelected = { onSortSelected(InvestHighToLow) })
        SortingItem(selected = selectedSortOption==SpotsMinToMax, text = stringResource(string.sort_option_four), onSortSelected = { onSortSelected(SpotsMinToMax) })
        SortingItem(selected = selectedSortOption==SpotsMaxToMin, text = stringResource(string.sort_option_five), onSortSelected = { onSortSelected(SpotsMaxToMin) })
        SortingItem(selected = selectedSortOption==WinningsMaxToMin, text = stringResource(string.sort_option_six), onSortSelected = { onSortSelected(WinningsMaxToMin) })
    }
}

@Composable
private fun SortingItem(selected: Boolean, text: String, onSortSelected: () -> Unit){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(vertical = Dimens._8)
            .clickable { onSortSelected() }
    ) {
        AppImage(
            modifier = Modifier.size(Dimens._20),
            model = if(selected) R.drawable.sort_checked else R.drawable.sort_unchecked
        )
        Spacer(modifier = Modifier.width(Dimens._16))
        Text(
            text = text,
            color = AppColors.Black.copy(alpha = if(selected) 1f else 0.7f)
        )
    }
}