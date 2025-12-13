package com.example.bytebox.data.model

import androidx.annotation.DrawableRes

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    //@DrawableRes val imageRes: Int,
    val imageUrl: String,
    val shortdesc: String,
    val inStock: Boolean,
    //variable nullable:
    val description: String? = null
)