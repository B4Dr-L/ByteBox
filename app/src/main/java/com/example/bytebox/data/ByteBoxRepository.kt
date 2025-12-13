package com.example.bytebox.data

import androidx.lifecycle.LiveData
import com.example.bytebox.data.local.ByteBoxDao
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.Product
import com.example.bytebox.data.model.UserEntity
import com.example.bytebox.data.remote.RetrofitInstance

class ByteBoxRepository(private val dao: ByteBoxDao) {

    // --- API Distante ---
    suspend fun getProducts() = RetrofitInstance.retrofitService.getProducts()


    // --- Base de données Locale Room : User ---
    suspend fun registerUser(user: UserEntity) {
        dao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): UserEntity? {
        return dao.loginUser(email, password)
    }

    // --- Base de données Locale : Cart ---

    val allCartItems: LiveData<List<CartEntity>> = dao.getCartItems()

    // Ajouter au panier : Si l'article n'existe pas, on le crée
    suspend fun addToCart(product: Product) {
        val existingItem = dao.getCartItemById(product.id)
        if (existingItem == null) {
            val newItem = CartEntity(
                productId = product.id,
                name = product.name,
                price = product.price,
                imageUrl = product.imageUrl,
                quantity = 1
            )
            dao.insertCartItem(newItem)
        }
    }

    // Mettre à jour la quantité ou supprimer si <= 0
    suspend fun updateCartQuantity(cartEntity: CartEntity, newQuantity: Int) {
        if (newQuantity > 0) {
            dao.insertCartItem(cartEntity.copy(quantity = newQuantity))
        } else {
            removeCartItem(cartEntity)
        }
    }

    // Supprimer un article du panier
    suspend fun removeCartItem(cartEntity: CartEntity) {
        dao.deleteCartItem(cartEntity)
    }

    // Vider le panier (appelé lors de checkout)
    suspend fun clearCart() {
        dao.clearCart()
    }
}