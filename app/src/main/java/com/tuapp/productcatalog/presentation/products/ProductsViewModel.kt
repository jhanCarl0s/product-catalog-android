package com.tuapp.productcatalog.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.productcatalog.domain.model.Product
import com.tuapp.productcatalog.domain.usecase.GetCategoriesUseCase
import com.tuapp.productcatalog.domain.usecase.GetProductsByCategoryUseCase
import com.tuapp.productcatalog.domain.usecase.GetProductsUseCase
import com.tuapp.productcatalog.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getProductsByCategoryUseCase: GetProductsByCategoryUseCase
) : ViewModel() {

    private val _productsState = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val productsState: StateFlow<UiState<List<Product>>> = _productsState.asStateFlow()

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var allProducts: List<Product> = emptyList()

    init {
        loadCategories()
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _productsState.value = UiState.Loading
            try {
                allProducts = getProductsUseCase()
                _productsState.value = UiState.Success(allProducts)
            } catch (e: Exception) {
                _productsState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            try {
                val result = getCategoriesUseCase()
                _categories.value = result
            } catch (e: Exception) {
                // No bloqueamos la UI si las categorías fallan
            }
        }
    }

    fun onCategorySelected(category: String?) {
        _selectedCategory.value = category
        viewModelScope.launch {
            _productsState.value = UiState.Loading
            try {
                val result = if (category == null) {
                    allProducts
                } else {
                    getProductsByCategoryUseCase(category)
                }
                _productsState.value = UiState.Success(
                    filterByQuery(result, _searchQuery.value)
                )
            } catch (e: Exception) {
                _productsState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        val current = (_productsState.value as? UiState.Success)?.data ?: allProducts
        _productsState.value = UiState.Success(filterByQuery(allProducts, query))
    }

    private fun filterByQuery(products: List<Product>, query: String): List<Product> {
        if (query.isBlank()) return products
        return products.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.category.contains(query, ignoreCase = true)
        }
    }
}