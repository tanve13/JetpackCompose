package com.tanveer.jetpackcompose.data.repository

import com.tanveer.jetpackcompose.data.local.dao.UserDao
import com.tanveer.jetpackcompose.data.local.entity.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()

}