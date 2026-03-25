package com.example.practice.sidenavigation.ui.contact

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ContactViewModel : ViewModel() {
    private val tests=MutableLiveData<String>().apply {
        value="This is Contact Fragment"
    }
    val text:LiveData<String> = tests
}