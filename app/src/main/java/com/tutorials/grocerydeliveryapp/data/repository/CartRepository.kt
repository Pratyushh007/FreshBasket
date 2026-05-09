package com.tutorials.grocerydeliveryapp.data.repository

import com.tutorials.grocerydeliveryapp.data.db.CartDao
import com.tutorials.grocerydeliveryapp.data.db.CartEntity

class CartRepository(private val cartDao: CartDao) {

    val allItems = cartDao.getAllItems()
    val cartCount = cartDao.getCartCount()
    val cartTotal = cartDao.getCartTotal()

    suspend fun addToCart(entity: CartEntity) {
        val existing = cartDao.getItemById(entity.productId)
        if (existing != null) {
            cartDao.updateQuantity(entity.productId, existing.quantity + 1)
        } else {
            cartDao.insertItem(entity)
        }
    }

    suspend fun incrementQuantity(productId: Int) {
        val item = cartDao.getItemById(productId)
        if (item != null) {
            cartDao.updateQuantity(productId, item.quantity + 1)
        }
    }

    suspend fun decrementQuantity(productId: Int) {
        val item = cartDao.getItemById(productId)
        if (item != null) {
            if (item.quantity <= 1) {
                cartDao.deleteItem(productId)
            } else {
                cartDao.updateQuantity(productId, item.quantity - 1)
            }
        }
    }

    suspend fun removeFromCart(productId: Int) {
        cartDao.deleteItem(productId)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    suspend fun getItemQuantity(productId: Int): Int {
        return cartDao.getItemById(productId)?.quantity ?: 0
    }
}
