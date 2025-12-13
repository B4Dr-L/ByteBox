package com.example.bytebox.data

import com.example.bytebox.data.local.ByteBoxDao
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.Product
import com.example.bytebox.data.model.UserEntity
import com.example.bytebox.data.remote.RetrofitInstance

class ByteBoxRepository(private val dao: ByteBoxDao) {

    // --- Remote API ---
    suspend fun getProducts() = RetrofitInstance.retrofitService.getProducts()


    // --- Room: Cart ---
    val cartItems = dao.getCartItems()

    suspend fun addToCart(product: Product) {
        // Check if item exists to increment quantity (logic simplified for brevity)
        val existing = dao.getCartItemById(product.id)
        val qty = existing?.quantity?.plus(1) ?: 1

        val item = CartEntity(
            productId = product.id,
            name = product.name,
            price = product.price,
            imageUrl = product.imageUrl,
            quantity = qty
        )
        dao.addToCart(item)
    }

    suspend fun removeCartItem(productId: Int) {
        dao.removeFromCart(productId)
    }
}