package com.example.bytebox.data.remote

import com.example.bytebox.data.model.ProductResponse
import retrofit2.Response
import retrofit2.http.GET

interface ProductApiService {
    @GET("B4Dr-L/bytebox-api/main/products.json")
    suspend fun getProducts(): Response<ProductResponse>
}