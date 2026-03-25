package com.example.api_room_jetpack_prac.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.api_room_jetpack_prac.UserPagingSource
import com.example.api_room_jetpack_prac.model.User
import com.example.api_room_jetpack_prac.network.ApiService
import kotlinx.coroutines.flow.Flow

class UserRepository( private val apiService: ApiService ) {
    fun getPaginatedUsers(): Flow<PagingData<User>> {
        return Pager(
            config = PagingConfig(pageSize = 10, enablePlaceholders = false),
            pagingSourceFactory = { UserPagingSource(apiService) }
        ).flow
    }
}