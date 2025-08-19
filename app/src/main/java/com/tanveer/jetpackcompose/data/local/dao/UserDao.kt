package com.tanveer.jetpackcompose.data.local.dao

import androidx.room.Dao
import androidx.room.*
import com.tanveer.jetpackcompose.data.local.entity.User
import kotlinx.coroutines.flow.Flow // flow runtime pe kush chnages hoti hai use mange krta hai

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Delete
    suspend fun deleteUser(user:User)

}