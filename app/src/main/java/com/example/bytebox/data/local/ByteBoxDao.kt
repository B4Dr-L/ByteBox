package com.example.bytebox.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.UserEntity

@Dao
interface ByteBoxDao {

    // --- User ---
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun registerUser(user: UserEntity)

    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    suspend fun loginUser(email: String, password: String): UserEntity?


    // --- Cart ---
    @Query("SELECT * FROM cart_table")
    fun getCartItems(): LiveData<List<CartEntity>>

    @Query("SELECT * FROM cart_table WHERE productId = :productId LIMIT 1")
    suspend fun getCartItemById(productId: Int): CartEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(item: CartEntity)

    @Delete
    suspend fun deleteCartItem(item: CartEntity)

    @Query("DELETE FROM cart_table")
    suspend fun clearCart()
}