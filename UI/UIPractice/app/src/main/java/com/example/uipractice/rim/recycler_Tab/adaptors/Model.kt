package com.example.uipractice.rim.recycler_Tab.adaptors

data class Model(
    val image :Int,
    val name:String,
    val price:String,
    // for add btn toggle
    var isToggled: Boolean = false
)
