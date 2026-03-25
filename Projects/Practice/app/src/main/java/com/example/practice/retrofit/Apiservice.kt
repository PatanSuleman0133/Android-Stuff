package com.example.practice.retrofit

import retrofit2.http.GET

interface Apiservice {
    @GET("users")
    suspend fun getData():List<User>
}