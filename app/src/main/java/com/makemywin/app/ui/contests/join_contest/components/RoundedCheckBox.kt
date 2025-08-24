package com.makemywin.app.ui.contests.join_contest.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.makemywin.app.R
import com.makemywin.app.theme.AppColors
import com.makemywin.app.utils.Dimens

@Composable
fun RoundedCheckBox(checked: Boolean, onCheckedChange: () -> Unit, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(if(checked)R.drawable.ic_checkbox_selected else R.drawable.ic_checkbox_unselected),
        contentDescription = "checkbox",
        modifier = modifier
            .size(Dimens._24)
            .clickable {
                onCheckedChange()
            }
    )
}

@Composable
fun CircularCheckBox(checked: Boolean, onCheckedChange: () -> Unit, modifier: Modifier = Modifier) {
    RadioButton(
        selected = checked,
        onClick = { onCheckedChange() },
        modifier = modifier,
        colors = RadioButtonDefaults.colors(selectedColor = AppColors.Green95)
    )
}