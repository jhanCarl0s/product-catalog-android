package com.tuapp.productcatalog.domain.usecase

import com.tuapp.productcatalog.domain.model.Product
import com.tuapp.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsByCategoryUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(category: String): List<Product> =
        repository.getProductsByCategory(category)
}