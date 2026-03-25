package com.example.api_room_jetpack_prac.network

import com.example.api_room_jetpack_prac.model.User
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(
        @Query("_page") page: Int,
        @Query("_limit") limit: Int
    ):Response<List<User>>
}