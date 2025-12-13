package com.example.bytebox.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

//Email Unique
@Entity(tableName = "user_table", indices = [Index(value = ["email"], unique = true)])
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val name: String,
    val password: String,
)