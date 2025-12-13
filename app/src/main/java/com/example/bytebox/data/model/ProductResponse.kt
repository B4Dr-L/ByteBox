package com.example.bytebox.data.model

// Modèle de données pour la réponse de l'API
data class ProductResponse(
    val count: Int,
    val products: List<Product>
)