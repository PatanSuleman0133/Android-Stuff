package com.example.poc4.repository
import androidx.lifecycle.LiveData
import com.example.poc4.database.UserDao
import com.example.poc4.model.User
import com.example.poc4.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository(private val userDao: UserDao) {
    //fetching all the users from roomDB to display
    val allUsers: LiveData<List<User>> = userDao.getAllUsers()

    //fetching the data from API and storing it in data base
    suspend fun fetchUsersFromApi() {
        try {
            val response = withContext(Dispatchers.IO) {
                RetrofitClient.apiService.getUsers()
            }

            if (response.isSuccessful && response.body() != null) {
                withContext(Dispatchers.IO) {
                    userDao.clearUsers() // deleting the old data in  table
                    userDao.insertUser(response.body()!!) //adding new data to it
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    //to delete the data 
    suspend fun clearDatabase() {
        withContext(Dispatchers.IO) {
            userDao.clearUsers()
        }
    }
}

