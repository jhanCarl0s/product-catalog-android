package com.tuapp.productcatalog.domain.usecase

import com.tuapp.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): List<String> = repository.getCategories()
}