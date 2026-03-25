package com.example.practice.retrofit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel:ViewModel() {
    private val repository=UserRepository()
    private val _users=MutableLiveData<List<User>>()
    val users:LiveData<List<User>> get() = _users

    private val _error=MutableLiveData<String>()
    val error:LiveData<String> get() = _error

    fun fetchUsers(){
        viewModelScope.launch {
            try {
                val resp=repository.fetchData()
                _users.value=resp

            }catch (e:Exception){
                _error.value="Error:${e.message}"
            }
        }
    }


}