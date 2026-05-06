package com.teach.actividadfirebase.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teach.actividadfirebase.data.Product
import com.teach.actividadfirebase.data.ProductRepository
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProductUiState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val errorMessage: String? = null
)

class ProductViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        observeProducts()
    }

    private fun observeProducts() {
        viewModelScope.launch {
            repository.observeProducts()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "No se pudo cargar la lista"
                        )
                    }
                }
                .collect { products ->
                    _uiState.update {
                        it.copy(
                            products = products,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun saveProduct(
        name: String,
        quantityText: String,
        priceText: String,
        onSaved: () -> Unit
    ) {
        val quantity = quantityText.toIntOrNull()
        val price = priceText.toDoubleOrNull()

        if (name.isBlank() || quantity == null || price == null) {
            _uiState.update { it.copy(errorMessage = "Completa los campos correctamente") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            runCatching {
                repository.addProduct(
                    Product(
                        name = name.trim(),
                        quantity = quantity,
                        price = price
                    )
                )
            }.onSuccess {
                _uiState.update { it.copy(isSaving = false) }
                onSaved()
            }.onFailure { throwable ->
                _uiState.update { state ->
                    state.copy(
                        isSaving = false,
                        errorMessage = throwable.message ?: "No se pudo guardar el producto"
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}



