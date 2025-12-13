package com.example.bytebox.data.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.bytebox.data.ByteBoxRepository
import com.example.bytebox.data.local.ByteBoxDatabase
import com.example.bytebox.data.model.CartEntity
import com.example.bytebox.data.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ByteBoxRepository
    val allCartItems: LiveData<List<CartEntity>>

    init {
        val dao = ByteBoxDatabase.getDatabase(application).dao()
        repository = ByteBoxRepository(dao)
        allCartItems = repository.allCartItems
    }

    fun addToCart(product: Product) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addToCart(product)
        }
    }

    fun increaseQuantity(item: CartEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateCartQuantity(item, item.quantity + 1)
        }
    }

    fun decreaseQuantity(item: CartEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateCartQuantity(item, item.quantity - 1)
        }
    }

    fun removeItem(item: CartEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.removeCartItem(item)
        }
    }
}