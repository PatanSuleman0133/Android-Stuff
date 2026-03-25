package com.example.poc7_jetpack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.poc7_jetpack.database.UserDao
import com.example.poc7_jetpack.model.User
import com.example.poc7_jetpack.network.RetrofitClient
import com.example.poc7_jetpack.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class UserViewModel(private val userDao: UserDao) : ViewModel() {

    private val repository = UserRepository(RetrofitClient.apiService, userDao)


    fun getUsers(): Flow<PagingData<User>> {
        return repository.getUsersFromDatabase()
            .cachedIn(viewModelScope)
    }

    fun fetchAndStoreUsers() {
        viewModelScope.launch {
            repository.fetchUsersFromApiAndStore()
        }
    }
    fun deleteUsers(){
        viewModelScope.launch {
            repository.DeleteUsersFromDatabase()
        }
    }
}

class UserViewModelFactory(private val userDao: UserDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserViewModel(userDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
