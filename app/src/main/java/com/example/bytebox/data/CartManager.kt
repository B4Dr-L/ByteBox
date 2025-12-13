package com.example.bytebox.data

import androidx.compose.runtime.mutableStateListOf
import com.example.bytebox.data.model.Product

object CartManager {
    private val Stateitems = mutableStateListOf<CartItem>()
    val items: List<CartItem> get() = Stateitems

    fun addToCart(product: Product) {
        val existingItem = Stateitems.find { it.product.id == product.id }
        if (existingItem != null) {
            val index = Stateitems.indexOf(existingItem)
            Stateitems[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            Stateitems.add(CartItem(product))
        }
    }

    fun removeOne(product: Product) {
        val existingItem = Stateitems.find { it.product.id == product.id }
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                val index = Stateitems.indexOf(existingItem)
                Stateitems[index] = existingItem.copy(quantity = existingItem.quantity - 1)
            } else {
                Stateitems.remove(existingItem)
            }
        }
    }

    fun calculateTotal(): Double {
        return Stateitems.sumOf { it.product.price * it.quantity }
    }
}