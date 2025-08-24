package com.makemywin.app.utils

import com.makemywin.app.ui.utils.showToast
import kotlinx.coroutines.CancellationException
import timber.log.Timber

suspend inline fun <T> safeTry(
    default: T,
    catch: (Exception) -> T = {
        showToast(it.message ?: "Something went wrong")
        Timber.e(it)
        default
    },
    crossinline block: suspend () -> T,
): T {
    return try {
        block()
    } catch (e: Exception) {
        e.printStackTrace()
        if (e !is CancellationException) catch(e) else default
    }
}

suspend inline fun safeTry(
    catch: (Exception) -> Unit = {
        showToast(it.message ?: "Something went wrong")
        Timber.e(it)
    },
    crossinline block: suspend () -> Unit,
) {
    safeTry(
        default = Unit,
        block = block,
        catch = catch
    )
}