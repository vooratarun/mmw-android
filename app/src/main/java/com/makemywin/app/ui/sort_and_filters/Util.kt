package com.makemywin.app.ui.sort_and_filters

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import com.makemywin.app.models.ContestGroup
import com.makemywin.app.models.SortOption
import com.makemywin.app.models.SortOption.InvestHighToLow
import com.makemywin.app.models.SortOption.InvestLowToHigh
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.models.SortOption.SpotsMaxToMin
import com.makemywin.app.models.SortOption.SpotsMinToMax
import com.makemywin.app.models.SortOption.WinningsMaxToMin
import com.makemywin.app.models.SortsAndFilters

fun List<ContestGroup>.applyFilters(selectedFilterState: SelectedFilterState, sortAndFilters: MutableState<SortsAndFilters>): List<ContestGroup>{
    return this.asSequence()
        /**
         * Investment filter
         */
        .filter {
            if(selectedFilterState.invest.isNotEmpty()){
                if(selectedFilterState.invest.size==1){
                    return@filter it.entryFee.amount.toInt() >= selectedFilterState.invest[0].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[0].second
                }
                if(selectedFilterState.invest.size==2){
                    return@filter (it.entryFee.amount.toInt() >= selectedFilterState.invest[0].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[0].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[1].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[1].second)
                }
                if(selectedFilterState.invest.size==3){
                    return@filter (it.entryFee.amount.toInt() >= selectedFilterState.invest[0].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[0].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[1].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[1].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[2].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[2].second)
                }
                if(selectedFilterState.invest.size==4){
                    return@filter (it.entryFee.amount.toInt() >= selectedFilterState.invest[0].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[0].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[1].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[1].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[2].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[2].second)||(it.entryFee.amount.toInt() >= selectedFilterState.invest[3].first && it.entryFee.amount.toInt() <= selectedFilterState.invest[3].second)
                }
                false
            }else {
                true
            }
        }
        /**
         * Risk type filter
         */
        .filter {
            if(selectedFilterState.riskType.isNotEmpty()){
                selectedFilterState.riskType.contains(it.riskType)
            }else {
                true
            }
        }
        /**
         * Contest type filter
         */
        .filter {
            if(selectedFilterState.contestType.isNotEmpty()){
                if(selectedFilterState.contestType.contains("MEGA")){
                    it.category == "MEGA"
                } else if(selectedFilterState.contestType.contains("Single Entry")){
                    it.maxEntriesAllowed==1
                } else if(selectedFilterState.contestType.contains("Multi Entry")){
                    it.maxEntriesAllowed>1
                } else if(selectedFilterState.contestType.contains("Single Winner")){
                    it.noOfWinners==1
                } else if(selectedFilterState.contestType.contains("Multi Winner")){
                    it.noOfWinners>1
                } else if(selectedFilterState.contestType.contains("Head to Head")){
                    it.maxSpots==2
                } else
                    false
            }else {
                true
            }
        }
        /**
         * Max spots filters
         */
        .filter {
            if(selectedFilterState.spots.isNotEmpty()){
                if(selectedFilterState.spots.size==1){
                    return@filter it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second
                }
                if(selectedFilterState.spots.size==2){
                    return@filter (it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second)||
                        (it.maxSpots >= selectedFilterState.spots[1].first && it.maxSpots <= selectedFilterState.spots[1].second)
                }
                if(selectedFilterState.spots.size==3){
                    return@filter (it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second)||
                        (it.maxSpots >= selectedFilterState.spots[1].first && it.maxSpots <= selectedFilterState.spots[1].second)||
                        (it.maxSpots >= selectedFilterState.spots[2].first && it.maxSpots <= selectedFilterState.spots[2].second)
                }
                if(selectedFilterState.spots.size==4){
                    return@filter (it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second)||
                        (it.maxSpots >= selectedFilterState.spots[1].first && it.maxSpots <= selectedFilterState.spots[1].second)||
                        (it.maxSpots >= selectedFilterState.spots[2].first && it.maxSpots <= selectedFilterState.spots[2].second)||
                        (it.maxSpots >= selectedFilterState.spots[3].first && it.maxSpots <= selectedFilterState.spots[3].second)
                }
                if(selectedFilterState.spots.size==5){
                    return@filter (it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second)||
                        (it.maxSpots >= selectedFilterState.spots[1].first && it.maxSpots <= selectedFilterState.spots[1].second)||
                        (it.maxSpots >= selectedFilterState.spots[2].first && it.maxSpots <= selectedFilterState.spots[2].second)||
                        (it.maxSpots >= selectedFilterState.spots[3].first && it.maxSpots <= selectedFilterState.spots[3].second)||
                        (it.maxSpots >= selectedFilterState.spots[4].first && it.maxSpots <= selectedFilterState.spots[4].second)
                }
                if(selectedFilterState.spots.size==6){
                    return@filter (it.maxSpots >= selectedFilterState.spots[0].first && it.maxSpots <= selectedFilterState.spots[0].second)||
                        (it.maxSpots >= selectedFilterState.spots[1].first && it.maxSpots <= selectedFilterState.spots[1].second)||
                        (it.maxSpots >= selectedFilterState.spots[2].first && it.maxSpots <= selectedFilterState.spots[2].second)||
                        (it.maxSpots >= selectedFilterState.spots[3].first && it.maxSpots <= selectedFilterState.spots[3].second)||
                        (it.maxSpots >= selectedFilterState.spots[4].first && it.maxSpots <= selectedFilterState.spots[4].second)||
                        (it.maxSpots >= selectedFilterState.spots[5].first && it.maxSpots <= selectedFilterState.spots[5].second)
                }
                false
            }else {
                true
            }
        }
        /**
         * Quick Filters
         */
        .filter {
            if(sortAndFilters.value.MegaSelected){ it.category=="MEGA" } else { it.contestGroupId!="" }
                &&
                if(sortAndFilters.value.LowRiskSelected){ it.riskType=="LOW RISK" }
                else if(sortAndFilters.value.HighRiskSelected){ it.riskType=="HIGH RISK" }
                else { it.contestGroupId!="" }
        }
        .toList()
}

fun List<ContestGroup>.applySorting(selectedSortOption: State<SortOption>): List<ContestGroup> {
    /**
     * Sorting options
     */
    return when(selectedSortOption.value){
        InvestLowToHigh ->{
            this.sortedBy {
                it.entryFee.getDisplayAmount().toInt()
            }
        }
        InvestHighToLow ->{
            this.sortedByDescending {
                it.entryFee.getDisplayAmount().toInt()
            }
        }
        SpotsMinToMax ->{
            this.sortedBy {
                it.maxSpots
            }
        }
        SpotsMaxToMin ->{
            this.sortedByDescending {
                it.maxSpots
            }
        }
        WinningsMaxToMin ->{
            this.sortedByDescending {
                it.totalPrize.getDisplayAmount().toInt()
            }
        }
        Relevance -> this
    }
}