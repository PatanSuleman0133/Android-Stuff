package com.example.poc7_jetpack

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.poc7_jetpack.model.User
import com.example.poc7_jetpack.network.ApiServices

class UserPagingSource(private val apiServices: ApiServices) : PagingSource<Int, User>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, User> {
        return try {
            val currentPage = params.key ?: 1
            val response = apiServices.getUsers(currentPage, 10)

            if (response.isSuccessful && response.body() != null) {
                val users = response.body()!!

                LoadResult.Page(
                    data = users,
                    prevKey = if (currentPage == 1) null else currentPage - 1,
                    nextKey = if (users.isEmpty()) null else currentPage + 1
                )
            } else {
                LoadResult.Error(Exception("Error fetching users"))
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, User>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}