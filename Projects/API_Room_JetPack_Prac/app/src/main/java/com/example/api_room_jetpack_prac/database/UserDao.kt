package com.example.api_room_jetpack_prac.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.api_room_jetpack_prac.model.User

@Dao
interface UserDao {
    // for inserting the data to database which was fetched by API retrofit
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(users: List<User>)

    // for fetch all the data from data base
    @Query("SELECT * FROM users")
    fun getAllUsers(): LiveData<List<User>>

    // for to delete the data from database
    @Query("DELETE FROM users")
    suspend fun clearUsers()
}