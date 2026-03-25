package com.example.api_room_jetpack_prac.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val id:Int,
    val name:String,
    val email:String,
)
