package com.example.parcial2_nicolasnicolas.repository

import com.example.parcial2_nicolasnicolas.model.Product
import com.example.parcial2_nicolasnicolas.network.ApiClient

class ProductRepository {

    private val apiService = ApiClient.instance

    suspend fun addProduct(product: Product) {
        apiService.addProduct(product)
    }

    suspend fun getProducts(): List<Product> {
        return apiService.getProducts()
    }
}
