package com.example.suplementosdeportivosjt.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.suplementosdeportivosjt.data.entities.UserEntity

@Dao
interface UserDao {

    @Query("SELECT * FROM usuarios ORDER BY id DESC")
    fun getAllUsers(): LiveData<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Delete
    suspend fun deleteUser(user: UserEntity)
}
