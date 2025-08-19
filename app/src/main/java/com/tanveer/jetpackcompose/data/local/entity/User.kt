package com.tanveer.jetpackcompose.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users") //agar je nahi likhte to woh bydefault class k name se tablename  bntata hai or lai ta hai
data class User (
  @PrimaryKey(autoGenerate = true)
  val id: Int = 0,
  val name: String?="",
  val email: String?=""
  )
