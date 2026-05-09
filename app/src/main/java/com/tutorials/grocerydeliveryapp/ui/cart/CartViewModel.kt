package com.tutorials.grocerydeliveryapp.ui.cart

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tutorials.grocerydeliveryapp.data.db.CartEntity
import com.tutorials.grocerydeliveryapp.data.model.Product
import com.tutorials.grocerydeliveryapp.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(private val cartRepository: CartRepository) : ViewModel() {

    val cartItems: LiveData<List<CartEntity>> = cartRepository.allItems
    val cartCount: LiveData<Int?> = cartRepository.cartCount
    val cartTotal: LiveData<Double?> = cartRepository.cartTotal

    fun addProduct(product: Product) {
        viewModelScope.launch {
            val entity = CartEntity(
                productId = product.id,
                productName = product.title,
                productPrice = product.price,
                productImage = product.thumbnail,
                quantity = 1
            )
            cartRepository.addToCart(entity)
        }
    }

    fun incrementItem(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun decrementItem(productId: Int) {
        viewModelScope.launch {
            cartRepository.decrementQuantity(productId)
        }
    }

    fun removeItem(productId: Int) {
        viewModelScope.launch {
            cartRepository.removeFromCart(productId)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }

    class Factory(private val repo: CartRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return CartViewModel(repo) as T
        }
    }
}
