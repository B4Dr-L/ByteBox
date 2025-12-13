package com.example.bytebox.data

import com.example.bytebox.data.model.Product

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)
