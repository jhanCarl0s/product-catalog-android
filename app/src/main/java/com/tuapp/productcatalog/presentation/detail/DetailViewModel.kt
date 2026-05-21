package com.tuapp.productcatalog.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.productcatalog.domain.model.Product
import com.tuapp.productcatalog.domain.usecase.GetProductByIdUseCase
import com.tuapp.productcatalog.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getProductByIdUseCase: GetProductByIdUseCase
) : ViewModel() {

    private val _productState = MutableStateFlow<UiState<Product>>(UiState.Loading)
    val productState: StateFlow<UiState<Product>> = _productState.asStateFlow()

    fun loadProduct(id: Int) {
        viewModelScope.launch {
            _productState.value = UiState.Loading
            try {
                val product = getProductByIdUseCase(id)
                _productState.value = UiState.Success(product)
            } catch (e: Exception) {
                _productState.value = UiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}