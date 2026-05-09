package com.tutorials.grocerydeliveryapp.data.repository

import com.tutorials.grocerydeliveryapp.data.api.GroceryApi
import com.tutorials.grocerydeliveryapp.data.model.Product

class ProductRepository(private val api: GroceryApi) {

    suspend fun loadGroceries(): Result<List<Product>> {
        return try {
            val response = api.getGroceries()
            Result.success(response.products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun searchProducts(query: String): Result<List<Product>> {
        return try {
            val response = api.searchProducts(query)
            Result.success(response.products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
