package com.example.poc7_jetpack.network

import com.example.poc7_jetpack.model.User
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiServices {
    @GET("users")
    suspend fun getUsers(
        @Query("_page") page: Int,
        @Query("_limit") limit: Int
    ): Response<List<User>>
}