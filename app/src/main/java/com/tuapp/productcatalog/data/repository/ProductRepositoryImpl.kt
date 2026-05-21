package com.tuapp.productcatalog.data.repository

import com.tuapp.productcatalog.data.remote.api.ProductApiService
import com.tuapp.productcatalog.domain.model.Product
import com.tuapp.productcatalog.domain.model.Rating
import com.tuapp.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApiService
) : ProductRepository {

    override suspend fun getProducts(): List<Product> =
        api.getProducts().map { it.toDomain() }

    override suspend fun getProductById(id: Int): Product =
        api.getProductById(id).toDomain()

    override suspend fun getCategories(): List<String> =
        api.getCategories()

    override suspend fun getProductsByCategory(category: String): List<Product> =
        api.getProductsByCategory(category).map { it.toDomain() }

    private fun com.tuapp.productcatalog.data.remote.dto.ProductDto.toDomain() = Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image,
        rating = Rating(rate = rating.rate, count = rating.count)
    )
}