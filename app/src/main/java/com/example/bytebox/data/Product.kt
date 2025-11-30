package com.example.bytebox.data

import androidx.annotation.DrawableRes

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    @DrawableRes val imageRes: Int,
    val shortdesc: String,
    val inStock: Boolean,
    //variable nullable:
    val description: String? = null
)