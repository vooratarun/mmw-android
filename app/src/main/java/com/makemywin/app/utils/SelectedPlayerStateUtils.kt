package com.makemywin.app.utils

import com.makemywin.app.models.Role
import com.makemywin.app.models.SelectedTeamInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun SelectedTeamInfo.toMap() = withContext(Dispatchers.Default) {
    LinkedHashMap<String, Role>().apply {
        wk.forEach {
            put(it, Role.wk)
        }
        bat.forEach {
            put(it, Role.bat)
        }
        ar.forEach {
            put(it, Role.ar)
        }
        bowl.forEach {
            put(it, Role.bowl)
        }
        gk.forEach {
            put(it, Role.gk)
        }
        mid.forEach {
            put(it, Role.mid)
        }
        def.forEach {
            put(it, Role.def)
        }
        frwd.forEach {
            put(it, Role.frwd)
        }
    }
}
