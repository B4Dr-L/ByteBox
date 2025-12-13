package com.example.bytebox.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_table")
data class CartEntity(
    @PrimaryKey val productId: Int,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val quantity: Int
)