package com.example.bytebox.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.bytebox.data.model.Product
import com.example.bytebox.data.ByteBoxRepository
import com.example.bytebox.data.local.ByteBoxDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ByteBoxRepository
    val products = MutableLiveData<List<Product>>()

    init {
        val dao = ByteBoxDatabase.getDatabase(application).dao()
        repository = ByteBoxRepository(dao)

        // Fetch data immediately upon creation
        getProducts()
    }

    fun getProducts() = viewModelScope.launch(Dispatchers.IO) {

        try {
            val response = repository.getProducts()
            products.postValue(response.body()?.products)
        } catch (e: Exception) {

        }
    }
}