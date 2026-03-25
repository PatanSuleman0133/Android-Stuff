package com.example.api_room_jetpack_prac.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.api_room_jetpack_prac.model.User
import com.example.api_room_jetpack_prac.network.RetrofitClient
import com.example.api_room_jetpack_prac.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class UserViewModel : ViewModel() {
    private val repository = UserRepository(RetrofitClient.apiService)

    fun getUsers(): Flow<PagingData<User>> {
        return repository.getPaginatedUsers().cachedIn(viewModelScope)
    }
}