package com.example.bytebox.data.model

import com.example.bytebox.data.model.Product

data class ProductResponse(
    val count: Int,
    val products: List<Product>
)