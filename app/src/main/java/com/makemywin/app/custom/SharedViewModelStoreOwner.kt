package com.makemywin.app.custom

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.HiltViewModelFactory
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import com.makemywin.app.ui.destinations.Destination
import com.makemywin.app.utils.getActivity
import com.makemywin.app.utils.viewModelFactory
import kotlinx.coroutines.launch
import kotlin.collections.set

class DestinationGroup(
    val groupName: String,
    val destinations: Set<String>,
) {
    constructor(groupName: String, destinations: List<Destination>) : this(
        groupName = groupName,
        destinations = destinations.map { it.route }.toSet()
    )
}

@Composable
inline fun <reified VM : ViewModel> sharedViewModel(
    destinationGroup: DestinationGroup,
    navController: NavController,
    viewModelStoreOwner: ViewModelStoreOwner = getSharedViewModelStore(destinationGroup, navController),
    key: String? = null,
    factory: ViewModelProvider.Factory? = createHiltViewModelFactory(),
): VM {
    return sharedViewModel(
        destinationGroup = destinationGroup,
        navController = navController,
        modelClass = VM::class.java,
        viewModelStoreOwner = viewModelStoreOwner,
        key = key,
        factory = factory
    )
}

@Composable
fun <VM : ViewModel> sharedViewModel(
    destinationGroup: DestinationGroup,
    navController: NavController,
    modelClass: Class<VM>,
    viewModelStoreOwner: ViewModelStoreOwner = getSharedViewModelStore(destinationGroup, navController),
    key: String? = null,
    factory: ViewModelProvider.Factory? = createHiltViewModelFactory(),
): VM {
    return viewModel(
        modelClass = modelClass,
        viewModelStoreOwner = viewModelStoreOwner,
        key = key,
        factory = factory
    )
}

@Composable
fun getSharedViewModelStore(
    destinationGroup: DestinationGroup,
    navController: NavController,
): ViewModelStoreOwner {
    val sharedViewModel: SharedStoreViewModel = viewModel(
        viewModelStoreOwner = getActivity(),
        factory = viewModelFactory { SharedStoreViewModel() }
    )
    return sharedViewModel.getViewModelStoreOwner(
        destinationGroup = destinationGroup,
        navController = navController
    )
}

@Composable
fun createHiltViewModelFactory(): ViewModelProvider.Factory? {
    val viewModelStoreOwner = LocalViewModelStoreOwner.current
    return if (viewModelStoreOwner is NavBackStackEntry) {
        HiltViewModelFactory(
            context = LocalContext.current,
            navBackStackEntry = viewModelStoreOwner
        )
    } else {
        // Use the default factory provided by the ViewModelStoreOwner
        // and assume it is an @AndroidEntryPoint annotated fragment or activity
        null
    }
}

private class SharedStoreViewModel : ViewModel() {

    private val ownersMap = LinkedHashMap<String, SharedViewModelStoreOwner>()

    fun getViewModelStoreOwner(
        destinationGroup: DestinationGroup,
        navController: NavController,
    ): ViewModelStoreOwner {
        val owner = ownersMap[destinationGroup.groupName]
        if (owner != null) {
            return owner
        }
        return createNewStoreOwner(destinationGroup, navController).apply {
            ownersMap[destinationGroup.groupName] = this
            viewModelScope.launch {
                observeBackStack()
            }
        }

    }

    private fun createNewStoreOwner(
        destinationGroup: DestinationGroup,
        navController: NavController,
    ): SharedViewModelStoreOwner {
        return SharedViewModelStoreOwner(
            destinationRoutes = destinationGroup.destinations,
            navController = navController
        )
    }

    override fun onCleared() {
        super.onCleared()
        ownersMap.forEach {
            it.value.clear()
        }
        ownersMap.clear()
    }

}

private class SharedViewModelStoreOwner(
    private val destinationRoutes: Set<String>,
    private val navController: NavController,
) : ViewModelStoreOwner {

    override val viewModelStore = ViewModelStore()

    fun getViewModelStore(): ViewModelStore {
        return viewModelStore
    }

    suspend fun observeBackStack() {
        navController.currentBackStackEntryFlow.collect {
            val hasOneOfTheDestinations = navController.backQueue.any {
                destinationRoutes.contains(it.destination.route)
            }
            if (!hasOneOfTheDestinations) {
                viewModelStore.clear()
            }
        }
    }

    fun clear() {
        viewModelStore.clear()
    }

}
