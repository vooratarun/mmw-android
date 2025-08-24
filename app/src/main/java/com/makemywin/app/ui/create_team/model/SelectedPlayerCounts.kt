package com.makemywin.app.ui.create_team.model

import androidx.compose.runtime.Immutable
import com.makemywin.app.models.Role
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid

@Immutable
data class SelectedPlayerCounts(
    val t1: Int = 0,
    val t2: Int = 0,
    val t3: Int = 0,
    val t4: Int = 0,
) {
    val totalCount = t1 + t2 + t3 + t4

    fun getCount(role: Role) = when(role){
        Role.wk -> t1
        Role.bat -> t2
        Role.ar -> t3
        Role.bowl -> t4

        gk -> t1
        mid -> t2
        def -> t3
        frwd -> t4
    }
}