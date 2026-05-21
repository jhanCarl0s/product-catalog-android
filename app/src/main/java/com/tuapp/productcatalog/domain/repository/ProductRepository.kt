package com.tuapp.productcatalog.domain.repository

import com.tuapp.productcatalog.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductById(id: Int): Product
    suspend fun getCategories(): List<String>
    suspend fun getProductsByCategory(category: String): List<Product>
}