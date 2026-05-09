package com.tutorials.grocerydeliveryapp

import android.app.Application
import com.tutorials.grocerydeliveryapp.data.api.RetrofitClient
import com.tutorials.grocerydeliveryapp.data.db.AppDatabase
import com.tutorials.grocerydeliveryapp.data.repository.CartRepository
import com.tutorials.grocerydeliveryapp.data.repository.ProductRepository

class GroceryApp : Application() {

    val database by lazy { AppDatabase.getInstance(this) }
    val cartRepository by lazy { CartRepository(database.cartDao()) }
    val productRepository by lazy { ProductRepository(RetrofitClient.api) }
    val orderRepository by lazy { com.tutorials.grocerydeliveryapp.data.repository.OrderRepository(database.orderDao()) }
}
