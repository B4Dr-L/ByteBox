package com.example.bytebox.data.model


data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    val imageUrl: String, //@DrawableRes val imageRes: Int,
    val shortdesc: String,
    val inStock: Boolean,
    //variable nullable:
    val description: String? = null
)