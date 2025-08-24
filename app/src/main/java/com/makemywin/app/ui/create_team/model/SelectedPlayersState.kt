package com.makemywin.app.ui.create_team.model

import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import com.makemywin.app.models.Player
import com.makemywin.app.models.Role
import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid
import com.makemywin.app.models.Role.wk
import com.makemywin.app.models.SelectionConfig
import com.makemywin.app.models.displayString
import com.makemywin.app.ui.utils.showToast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Stable
class SelectedPlayersState(
    val allPlayersMap: Map<String, Player>,
    val playersTeamMap: Map<String, String>,
    private val selectionConfigMap: Map<Role, SelectionConfig>,
) {
    private val _selectedPlayerIds = mutableStateMapOf<String, Role>()
    val selectedPlayerIds: Map<String, Role> = _selectedPlayerIds

    private val _captainFlow = mutableStateOf("")
    val captain: State<String> = _captainFlow

    private val _viceCaptainFlow = mutableStateOf("")
    val viceCaptain: State<String> = _viceCaptainFlow

    val remainingCredits = derivedStateOf {
        val selectedPlayersMap = _selectedPlayerIds
        var creditsLeft = 100f
        selectedPlayersMap.forEach { entry ->
            creditsLeft -= (allPlayersMap[entry.key]?.credits ?: 0f)
        }
        creditsLeft
    }

    val selectedPlayerCountsState = derivedStateOf {
        SelectedPlayerCounts(
            t1 = selectedPlayerIds.count { it.value == wk || it.value == gk },
            t2 = selectedPlayerIds.count { it.value == bat || it.value == mid },
            t3 = selectedPlayerIds.count { it.value == ar || it.value == def },
            t4 = selectedPlayerIds.count { it.value == bowl || it.value == frwd },
        )
    }

    fun setCaptain(playerId: String) {
        if (_selectedPlayerIds.contains(playerId)) {
            _captainFlow.value = playerId
            if (_viceCaptainFlow.value == playerId) {
                _viceCaptainFlow.value = ""
            }
        }
    }

    fun setViceCaptain(playerId: String) {
        if (_selectedPlayerIds.contains(playerId)) {
            _viceCaptainFlow.value = playerId
            if (_captainFlow.value == playerId) {
                _captainFlow.value = ""
            }
        }
    }

    fun clearAll() {
        _selectedPlayerIds.clear()
        _captainFlow.value = ""
        _viceCaptainFlow.value = ""
    }

    suspend fun setDefaultSelectedPlayers(
        captain: String,
        viceCaptain: String,
        selectedPlayerId: Map<String, Role>,
    ) = withContext(Dispatchers.Default) {
        clearAll()
        _selectedPlayerIds.putAll(selectedPlayerId)
        _captainFlow.value = captain
        _viceCaptainFlow.value = viceCaptain
    }

    fun selectPlayer(player: Player, sportsId: Int, checkRules: Boolean) {
        if (verifyAddingPlayer(player, sportsId, checkRules = checkRules)) {
            _selectedPlayerIds[player.id] = player.role
        }
    }

    fun unselectPlayer(player: Player, sportsId: Int) {
        _selectedPlayerIds.remove(player.id)
        if (_captainFlow.value == player.id) {
            _captainFlow.value = ""
        }
        if (_viceCaptainFlow.value == player.id) {
            _viceCaptainFlow.value = ""
        }
    }

    private fun verifyAddingPlayer(player: Player, sportsId: Int, checkRules: Boolean): Boolean {
        if (selectedPlayerIds.contains(player.id)) {
            return false
        }
        if (selectedPlayerIds.size >= 11) {
            showToast("Already selected 11 players")
            return false
        }

        if(remainingCredits.value < player.credits){
            showToast("Exceeds credit limit")
            return false
        }
        if(sportsId==1 && checkRules) {
            if (!checkIfMinimumSelectionCriteriaFollowedForCricket(player.role))
                return false
        }
        if (sportsId==2 && checkRules){
            if (!checkIfMinimumSelectionCriteriaFollowedForFootball(player.role))
                return false
        }

        val selectionConfig = selectionConfigMap[player.role] ?: SelectionConfig()
        val selectedCountInRole = getSelectedPlayersInRole(player.role)
        if (selectionConfig.max <= selectedCountInRole && checkRules) {
            showToast("Already selected $selectedCountInRole ${player.role.displayString}")
            return false
        }

        if (getSelectedPlayersCountFromTeam(playersTeamMap[player.id]!!) >= 7 && checkRules) {
            showToast("Already selected 7 members from this team")
            return false
        }

        return true
    }

    private fun checkIfMinimumSelectionCriteriaFollowedForCricket(role: Role): Boolean {

        val selectedWKCount = getSelectedPlayersInRole(wk)
        val selectedBACount = getSelectedPlayersInRole(bat)
        val selectedBOCount = getSelectedPlayersInRole(bowl)
        val selectedARCount = getSelectedPlayersInRole(ar)

        val reqWKCount = if (1 <= selectedWKCount) 0 else 1 - selectedWKCount
        val reqBACount = if (3 <= selectedBACount) 0 else 3 - selectedBACount
        val reqBOCount = if (3 <= selectedBOCount) 0 else 3 - selectedBOCount
        val reqARCount = if (1 <= selectedARCount) 0 else 1 - selectedARCount

        val totalRequired = reqBACount+reqBOCount+reqARCount+reqWKCount
        val totalSelection = selectedPlayerIds.size
        val totalLeft = 11 - totalSelection


        var message = "Please select at least "
        if(reqARCount!=0){
            message += "${if(message.length>23) ", " else ""}$reqARCount All rounders "
        }
        if(reqWKCount!=0){
            message += "${if(message.length>23) ", " else ""}$reqWKCount Wicket keepers "
        }
        if(reqBACount!=0){
            message += "${if(message.length>23) ", " else ""}$reqBACount Batsman "
        }
        if(reqBOCount!=0){
            message += "${if(message.length>23) ", " else ""}$reqBOCount Bowlers "
        }
        if(totalLeft<=totalRequired){
            if(role==ar && reqARCount==0){
                showToast(message = message)
                return false
            }
            if(role==bat && reqBACount==0){
                showToast(message = message)
                return false
            }
            if(role==bowl && reqBOCount==0){
                showToast(message = message)
                return false
            }
            if(role==wk && reqWKCount==0){
                showToast(message = message)
                return false
            }
        }

        when {

            totalLeft < reqARCount -> {
                showToast("Select at least $reqARCount All-rounder")
                return false
            }
            totalLeft < reqBACount -> {
                showToast("Select at least $reqBACount Batsman")
                return false
            }
            totalLeft < reqWKCount -> {
                showToast("Select at least $reqWKCount Wicket Keeper")
                return false
            }
            totalLeft < reqBOCount -> {
                showToast("Select at least $reqBOCount Bowlers")
                return false
            }
        }
        return true
    }

    private fun checkIfMinimumSelectionCriteriaFollowedForFootball(role: Role): Boolean {
        return true
    }

    private fun getSelectedPlayersInRole(role: Role): Int {
        return selectedPlayerCountsState.value.run {
            when (role) {
                wk -> t1
                bat -> t2
                ar -> t3
                bowl -> t4

                gk -> t1
                mid -> t2
                def -> t3
                frwd -> t4
            }
        }
    }

    private fun getSelectedPlayersCountFromTeam(team: String): Int {
        return selectedPlayerIds.count {
            team == playersTeamMap[it.key]
        }
    }

    fun copy(): SelectedPlayersState {
        return SelectedPlayersState(
            allPlayersMap = allPlayersMap,
            playersTeamMap = playersTeamMap,
            selectionConfigMap = selectionConfigMap
        )
    }

    suspend fun copyFrom(state: SelectedPlayersState) {
        setDefaultSelectedPlayers(
            state.captain.value,
            state.viceCaptain.value,
            LinkedHashMap(state.selectedPlayerIds)
        )
    }

}

enum class SelectPlayerBottomSheet {
    None, ResetConfirmation, DiscardConfirmation
}

