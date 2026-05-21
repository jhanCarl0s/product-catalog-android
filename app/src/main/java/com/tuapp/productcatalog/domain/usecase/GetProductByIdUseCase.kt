package com.tuapp.productcatalog.domain.usecase

import com.tuapp.productcatalog.domain.model.Product
import com.tuapp.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int): Product = repository.getProductById(id)
}