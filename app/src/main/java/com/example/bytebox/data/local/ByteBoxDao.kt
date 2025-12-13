package com.example.bytebox.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.UserEntity

@Dao
interface ByteBoxDao {

    // --- Cart ---
    @Query("SELECT * FROM cart_table")
    fun getCartItems(): LiveData<List<CartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(item: CartEntity)

    @Query("DELETE FROM cart_table WHERE productId = :productId")
    suspend fun removeFromCart(productId: Int)

    @Query("DELETE FROM cart_table")
    suspend fun clearCart()

    @Query("SELECT * FROM cart_table WHERE productId = :id LIMIT 1")
    suspend fun getCartItemById(id: Int): CartEntity?
}