package com.makemywin.app.ui.sort_and_filters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.ChipVerticalGrid
import com.makemywin.app.models.CGFiltersResponse
import com.makemywin.app.models.RangeValues
import com.makemywin.app.models.RangeValuesInt
import com.makemywin.app.models.StringValues
import com.makemywin.app.preview.sampleCGFiltersResponse
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun FilterBottomSheet(
    modifier: Modifier = Modifier,
    selectedFilterState: SelectedFilterState,
    clearFiltersClick: () -> Unit,
    applyFilterClick:(SelectedFilterState) -> Unit,
    cancelClick:() -> Unit,
    cgFiltersResponse: CGFiltersResponse = sampleCGFiltersResponse
){
    var selectedState = SelectedFilterState()
    LaunchedEffect(key1 = true){
        selectedState = selectedFilterState
    }
    Column(
        modifier = modifier
            .padding(horizontal = Dimens.marginScreen)
            .padding(top = Dimens.marginScreen)
    ) {
        Row {
            Text(
                text = stringResource(string.filter),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start,
                style = AppTypography._20.semiBold()
            )
            Text(
                text = stringResource(string.clear_filters),
                modifier = Modifier
                    .weight(1f)
                    .clickable { clearFiltersClick() },
                textAlign = TextAlign.End,
                style = AppTypography._14.semiBold().copy(color = AppColors.Green40)
            )
        }
        Spacer(modifier = Modifier.height(Dimens._24))
        InvestItem(selectedFilterState, cgFiltersResponse.invest, onClick = { selectedState.invest = it.invest })
        Spacer(modifier = Modifier.height(Dimens._12))
        SpotsItem(selectedFilterState, cgFiltersResponse.spots, onClick = { selectedState.spots = it.spots })
        Spacer(modifier = Modifier.height(Dimens._12))
        ContestTypeItem(selectedFilterState, cgFiltersResponse.contestType, onClick = { selectedState.contestType = it.contestType })
        Spacer(modifier = Modifier.height(Dimens._12))
        RiskTypeItem(selectedFilterState, cgFiltersResponse.riskType, onClick = { selectedState.riskType = it.riskType })
        Row(
            modifier = modifier
                .padding(bottom = Dimens._8)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Dimens._8)
        ) {
            AppButtonOutlined(
                onClick = cancelClick,
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = stringResource(string.cancel),
                    modifier = Modifier.padding(vertical = Dimens._4),
                    style = AppTypography._14.semiBold(color = MaterialTheme.colors.secondaryVariant)
                )
            }
            AppButton(
                onClick = {
                    applyFilterClick(selectedState)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(string.show),
                    modifier = Modifier.padding(vertical = Dimens._4),
                    style = AppTypography._14.semiBold()
                )
            }
            
        }
    }
}

@Composable
private fun ContestTypeItem( actual: SelectedFilterState, item: StringValues, onClick: (SelectedFilterState) -> Unit){
    Text(
        text = item.name,
        style = AppTypography._14.medium(),
        modifier = Modifier.alpha(0.7f)
    )
    ChipVerticalGrid(
        spacing = 7.dp,
        modifier = Modifier
            .padding(7.dp)
    ) {
        item.values.forEach { text ->
            val isSelected = rememberMutableState(value = actual.contestType.contains(text))
            OutlinedButton(
                onClick = {
                    if(isSelected.value){
                        actual.contestType.remove(text)
                    }else {
                        actual.contestType.add(text)
                    }
                    isSelected.value = !isSelected.value
                    onClick(actual)
                },
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(isSelected.value) AppColors.Green40 else AppColors.White)
            ) {
                Text(
                    text = text,
                    style = AppTypography._12.medium().copy(
                        color = if(isSelected.value) AppColors.White else AppColors.Black
                    )
                )
            }
        }
    }
}

@Composable
private fun RiskTypeItem( actual: SelectedFilterState, item: StringValues, onClick: (SelectedFilterState) -> Unit){
    Text(
        text = item.name,
        style = AppTypography._14.medium(),
        modifier = Modifier.alpha(0.7f)
    )
    ChipVerticalGrid(
        spacing = 7.dp,
        modifier = Modifier
            .padding(7.dp)
    ) {
        item.values.forEach { text ->
            val isSelected = rememberMutableState(value =  actual.riskType.contains(text))
            OutlinedButton(
                onClick = {
                    if(isSelected.value){
                        actual.riskType.remove(text)
                    }else {
                        actual.riskType.add(text)
                    }
                    isSelected.value = !isSelected.value
                    onClick(actual)
                },
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(isSelected.value) AppColors.Green40 else AppColors.White)
            ) {
                Text(
                    text = text,
                    style = AppTypography._12.medium().copy(
                        color = if(isSelected.value) AppColors.White else AppColors.Black
                    )
                )
            }
        }
    }
}

@Composable
private fun SpotsItem( actual: SelectedFilterState, item: RangeValuesInt, onClick: (SelectedFilterState) -> Unit){
    Text(
        text = item.name,
        style = AppTypography._14.medium(),
        modifier = Modifier.alpha(0.7f)
    )
    ChipVerticalGrid(
        spacing = 7.dp,
        modifier = Modifier
            .padding(7.dp)
    ) {
        item.values.forEach { text ->
            val isSelected = rememberMutableState(value = actual.spots.contains(Pair(text.min,text.max)))
            OutlinedButton(
                onClick = {
                    if(isSelected.value){
                        actual.spots.remove(Pair(text.min,text.max))
                    }else {
                        actual.spots.add(Pair(text.min,text.max))
                    }
                    isSelected.value = !isSelected.value
                    onClick(actual)
                },
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(isSelected.value) AppColors.Green40 else AppColors.White)
            ) {
                Text(
                    text = if(text.min!=text.max)"${text.min} - ${text.max}" else text.min.toString(),
                    style = AppTypography._12.medium().copy(
                        color = if(isSelected.value) AppColors.White else AppColors.Black
                    )
                )
            }
        }
    }
}

@Composable
private fun InvestItem( actual: SelectedFilterState, item: RangeValues, onClick: (SelectedFilterState) -> Unit){
    Text(
        text = item.name,
        style = AppTypography._14.medium(),
        modifier = Modifier.alpha(0.7f)
    )
    ChipVerticalGrid(
        spacing = 7.dp,
        modifier = Modifier
            .padding(7.dp)
    ) {
        item.values.forEach { text ->
            val isSelected = rememberMutableState(value = actual.invest.contains(Pair(text.min.amount.toInt(),text.max.amount.toInt())))
            OutlinedButton(
                onClick = {
                    if(isSelected.value){
                        actual.invest.remove(Pair(text.min.amount.toInt(),text.max.amount.toInt()))
                    }else {
                        actual.invest.add(Pair(text.min.amount.toInt(),text.max.amount.toInt()))
                    }
                    isSelected.value = !isSelected.value
                    onClick(actual)
                },
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(isSelected.value) AppColors.Green40 else AppColors.White)
            ) {
                Text(
                    text = "₹ ${text.min.getDisplayAmount()} - ₹ ${text.max.getDisplayAmount()}",
                    style = AppTypography._12.medium().copy(
                        color = if(isSelected.value) AppColors.White else AppColors.Black
                    )
                )
            }
        }
    }
}