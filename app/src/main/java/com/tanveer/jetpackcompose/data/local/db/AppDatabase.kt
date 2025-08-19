package com.tanveer.jetpackcompose.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tanveer.jetpackcompose.data.local.dao.UserDao
import com.tanveer.jetpackcompose.data.local.entity.User

@Database(entities = [User::class], version = 1)
 abstract class AppDatabase:RoomDatabase() {
 abstract fun userDao(): UserDao

}