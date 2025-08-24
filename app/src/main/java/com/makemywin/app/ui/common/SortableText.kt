package com.makemywin.app.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.makemywin.app.models.SortOrder.Ascending
import com.makemywin.app.models.SortOrder.Descending
import com.makemywin.app.models.SortPlayerBy
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.normal
import com.makemywin.app.ui.create_team.select_players.components.SortType

@Composable
fun SortableText(
    sortPlayerBy: SortPlayerBy,
    selectedSortType: SortType,
    updateSortType: (SortType) -> Unit,
    textAlign: TextAlign = TextAlign.Center,
    modifier: Modifier = Modifier,
) {
    val text = if (sortPlayerBy == selectedSortType.first) {
        "${sortPlayerBy.title}${selectedSortType.second.symbol}"
    } else {
        sortPlayerBy.title
    }

    Text(
        text = text,
        style = AppTypography._14.normal(),
        textAlign = textAlign,
        modifier = modifier
            .clickable {
                if (selectedSortType.first != sortPlayerBy) {
                    updateSortType(selectedSortType.copy(first = sortPlayerBy))
                } else {
                    updateSortType(selectedSortType.copy(
                        first = sortPlayerBy,
                        second = if (selectedSortType.second == Ascending)
                            Descending else Ascending
                    ))
                }
            }
    )

}