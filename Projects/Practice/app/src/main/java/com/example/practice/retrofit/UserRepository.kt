package com.example.practice.retrofit

class UserRepository {
    private val apiservice=Retrofitinstace.instance
    suspend fun fetchData():List<User>{
        return apiservice.getData()
    }
}