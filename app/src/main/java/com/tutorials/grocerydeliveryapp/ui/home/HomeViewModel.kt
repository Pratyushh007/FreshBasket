package com.tutorials.grocerydeliveryapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tutorials.grocerydeliveryapp.data.model.Product
import com.tutorials.grocerydeliveryapp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val productRepository: ProductRepository) : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    private var allProducts: List<Product> = emptyList()
    private var selectedCategory = "All"
    private var searchQuery = ""

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        _isLoading.value = true
        _errorMessage.value = null
        viewModelScope.launch {
            val result = productRepository.loadGroceries()
            _isLoading.value = false
            result.onSuccess { list ->
                allProducts = list
                applyFilters()
            }.onFailure { e ->
                _errorMessage.value = e.message ?: "Something went wrong"
            }
        }
    }

    fun setCategory(category: String) {
        selectedCategory = category
        applyFilters()
    }

    fun setSearchQuery(query: String) {
        searchQuery = query
        applyFilters()
    }

    fun getCategories(): List<String> {
        val tags = allProducts.flatMap { it.tags }.distinct().map { tag ->
            tag.replaceFirstChar { it.uppercase() }
        }
        return listOf("All") + tags.sorted()
    }

    private fun applyFilters() {
        var filtered = allProducts

        if (selectedCategory != "All") {
            filtered = filtered.filter { product ->
                product.tags.any { it.equals(selectedCategory, ignoreCase = true) }
            }
        }

        if (searchQuery.isNotBlank()) {
            filtered = filtered.filter {
                it.title.contains(searchQuery, ignoreCase = true) ||
                        it.description.contains(searchQuery, ignoreCase = true)
            }
        }

        _products.value = filtered
    }

    class Factory(private val repo: ProductRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repo) as T
        }
    }
}
