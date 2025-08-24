package com.makemywin.app.ui.common

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.TaskState.Error
import com.makemywin.app.utils.TaskState.Idle
import com.makemywin.app.utils.TaskState.Loading
import com.makemywin.app.utils.TaskState.Success

inline fun <Item> LazyListScope.itemsTaskSate(
    taskState: TaskState<List<Item>>,
    noinline key: ((item: Item) -> Any)? = null,
    crossinline errorContent: @Composable LazyItemScope.(Throwable) -> Unit = {
        ErrorPlaceHolder(throwable = it, modifier = Modifier.fillParentMaxSize())
    },
    crossinline emptyContent: @Composable LazyItemScope.() -> Unit = {
        EmptyListPlaceHolder(modifier = Modifier.fillParentMaxSize())
    },
    crossinline loadingContent: @Composable LazyItemScope.() -> Unit = {},
    crossinline itemContent: @Composable TaskStateListItemScope.(item: Item) -> Unit,
) {
    when (taskState) {
        is Success -> {
            val list = taskState.data
            if (list.isEmpty()) {
                item("empty") {
                    emptyContent()
                }
                return
            }
            items(
                count = list.size,
                key = key?.let { { index -> key(list[index]) } },
                itemContent = { index ->
                    TaskStateListItemScope(this, index).apply {
                        itemContent(list[index])
                    }
                }
            )
        }
        is Error -> item("Error") {
            errorContent(taskState.error)
        }
        Idle -> {}
        Loading -> item("loading") {
            loadingContent()
        }
    }
}

class TaskStateListItemScope(
    lazyItemScope: LazyItemScope,
    val index: Int,
) : LazyItemScope by lazyItemScope

