package com.example.poc4.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.poc4.database.AppDatabase
import com.example.poc4.model.User
import com.example.poc4.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: UserRepository
    //for fetching the stored data in RoomDB and Display it
    val allUsers: LiveData<List<User>>
    init {
        val userDao = AppDatabase.getDatabase(application).userDao()
        repository = UserRepository(userDao)
        allUsers = repository.allUsers
    }

    // fetching all users from API and storing the in RoomDB
    fun fetchUsers() {
        viewModelScope.launch {    //// coroutines usage
            repository.fetchUsersFromApi()
        }
    }

    //for deleting the data for  RoomDB
    fun deleteAllUsers() {
        viewModelScope.launch {       //coroutines usage
            repository.clearDatabase()
        }
    }
}

