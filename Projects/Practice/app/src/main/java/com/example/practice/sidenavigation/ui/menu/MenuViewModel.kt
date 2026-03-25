package com.example.practice.sidenavigation.ui.menu

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MenuViewModel : ViewModel() {
    private val tests= MutableLiveData<String>().apply {
        value="This is Menu Fragment"
    }
    val text: LiveData<String> = tests
}