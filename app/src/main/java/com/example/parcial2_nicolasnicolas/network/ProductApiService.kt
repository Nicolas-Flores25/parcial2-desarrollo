package com.example.parcial2_nicolasnicolas.network

import com.example.parcial2_nicolasnicolas.model.Product
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ProductApiService {
    @GET("api/products")
    suspend fun getProducts(): List<Product>

    @POST("api/products")
    suspend fun addProduct(@Body product: Product): Response<Unit>
}
