package com.makemywin.app.ui.login.basic_info

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.makemywin.app.R
import com.makemywin.app.models.StateInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.ui.common.onBackPressed
import com.makemywin.app.utils.Dimens

@Composable
fun SelectStateBottomSheet(
    states: List<StateInfo>,
    selectedState: StateInfo,
    onClick: (StateInfo) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val backPress = onBackPressed
    BottomSheet(
        onDismiss = onDismiss
    ) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = Dimens.marginScreen)
        ) {
            item {
                Text(
                    text = stringResource(id = R.string.select_your_state),
                    style = AppTypography._20.medium(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            vertical = Dimens._12,
                            horizontal = Dimens.marginScreen
                        )
                )
            }
            items(
                items = states,
                key = { it.id }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onClick(it)
                            backPress()
                        }
                        .padding(horizontal = Dimens.marginScreen)

                ) {
                    Text(
                        text = it.name,
                        style = AppTypography._14.medium(),
                        modifier = Modifier
                            .padding(vertical = Dimens._12)
                            .weight(1f)
                    )
                    if (selectedState.id == it.id) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_round_check),
                            contentDescription = "selected",
                            tint = MaterialTheme.colors.secondary.copy(alpha = LocalContentAlpha.current),
                        )
                    }
                }
                Divider()
            }
        }
    }
}