package com.makemywin.app.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.makemywin.app.models.CompletedMatch

class CompletedMatchSource(
    private val myMatchesRepo: MyMatchesRepo,
    private val sports: String
) : PagingSource<Int, CompletedMatch>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CompletedMatch> {
        return try {
            val nextPage = params.key ?: 1
            val transactionResponse = myMatchesRepo.fetchCompletedMatches(sports, nextPage)
            if(transactionResponse.isNotEmpty()) {
                LoadResult.Page(
                    data = transactionResponse,
                    prevKey = if (nextPage == 1) null else nextPage - 1,
                    nextKey = nextPage + 1
                )
            }else{
                LoadResult.Page(
                    data = transactionResponse,
                    prevKey = null,
                    nextKey = null
                )
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, CompletedMatch>): Int? {
        return state.anchorPosition
    }
}