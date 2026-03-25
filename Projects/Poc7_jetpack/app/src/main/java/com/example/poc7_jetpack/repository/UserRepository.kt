package com.example.poc7_jetpack.repository

import android.util.Log
import androidx.paging.*
import com.example.poc7_jetpack.database.UserDao
import com.example.poc7_jetpack.model.User
import com.example.poc7_jetpack.network.ApiServices
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch

class UserRepository(private val apiServices: ApiServices, private val userDao: UserDao) {

    companion object {
        private const val PAGE_SIZE = 10
    }

    suspend fun fetchUsersFromApiAndStore() {
        try {
            val response = apiServices.getUsers(1, PAGE_SIZE) // Fetch first page
            if (response.isSuccessful) {
                response.body()?.let { users ->
                    userDao.insertUser(users) // Store API response in Room
                    Log.d("SUCCESS","GETTING USERS FROM API AND STORED IN ROOMDB ")
                }
            }
        } catch (e: Exception) {
            Log.e("Error","Error fetching users from API: ${e.message}")
        }
    }

    fun getUsersFromDatabase(): Flow<PagingData<User>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { userDao.getUsersPagingSource() } // Fetch from Room
        ).flow.catch { e ->
            Log.e("Error ","Error in fetching users from RoomDB ${e.message}")
        }
    }

   suspend fun DeleteUsersFromDatabase(){
       userDao.clearUsers()
   }

}
