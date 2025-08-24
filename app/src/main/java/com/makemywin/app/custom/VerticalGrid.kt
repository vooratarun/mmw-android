package com.makemywin.app.custom

import androidx.annotation.IntRange
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp

/**
 * To displays items in a Grid format
 *
 * @param totalItemsCount total count of items that needs to be displayed
 * @param columns number of the columns the Grid should contain
 * @param modifier the modifier to apply to this layout
 * @param itemContent a composable which describes the content in item
 * */
@Composable
fun VerticalGrid(
    totalItemsCount: Int,
    @IntRange(from = 1) columns: Int,
    modifier: Modifier = Modifier,
    rowVerticalAlignment: Alignment.Vertical = Alignment.Top,
    rowHorizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    columnHorizontalAlignment: Alignment.Horizontal = Alignment.Start,
    columnVerticalArrangement: Arrangement.Vertical = Arrangement.Top,
    itemContent: @Composable (index: Int) -> Unit,
) {
    require(columns > 0) { "Columns should be > 0" }
    val rows = (totalItemsCount + columns - 1) / columns
    Column(
        modifier = modifier,
        verticalArrangement = columnVerticalArrangement,
        horizontalAlignment = columnHorizontalAlignment,

        ) {
        repeat(times = rows) { rowIndex ->
            Row(
                horizontalArrangement = rowHorizontalArrangement,
                verticalAlignment = rowVerticalAlignment
            ) {
                repeat(times = columns) { columnIndex ->
                    val itemIndex = rowIndex * columns + columnIndex
                    if (itemIndex < totalItemsCount) {
                        Box(
                            modifier = Modifier.weight(1f, fill = true),
                            propagateMinConstraints = true
                        ) {
                            itemContent(itemIndex)
                        }
                    } else {
                        Spacer(Modifier.weight(1f, fill = true))
                    }
                }
            }
        }
    }
}

/**
 * Optimized implementation to display items in a Grid format
 *
 * Assumes all items are same size and only measures first item.
 *
 * @param columns number of the columns the Grid should contain
 * @param modifier the modifier to apply to this layout
 * @param content a composable which describes the content
 *
 * @sample FixedGridPreview()
 * */
@Composable
fun FixedVerticalGrid(
    @IntRange(from = 1) columns: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        if (measurables.isEmpty()) {
            return@Layout layout(0, 0) {}
        }
        val itemWidth = constraints.maxWidth / columns
        val firstPlaceable = measurables[0].measure(Constraints(minWidth = itemWidth, maxWidth = itemWidth))

        val itemHeight = firstPlaceable.height

        val rowCount = (measurables.size + columns - 1) / columns

        layout(constraints.maxWidth, rowCount * itemHeight) {
            val fixedConstraints = Constraints.fixed(itemWidth, itemHeight)

            val placeables = arrayListOf(firstPlaceable)

            (1 until measurables.size).forEach {
                placeables.add(measurables[it].measure(fixedConstraints))
            }

            placeables.forEachIndexed { index, placeable ->
                val itemColumnIndex = index % columns
                val itemRowIndex = index / columns

                placeable.placeRelative(x = itemColumnIndex * itemWidth, y = itemRowIndex * itemHeight)
            }

        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
fun FixedGridPreview() {
    FixedVerticalGrid(columns = 4) {
        repeat(9) {
            Text(
                text = it.toString(),
                modifier = Modifier.padding(4.dp),
                textAlign = TextAlign.Center,
            )
        }
    }
}
