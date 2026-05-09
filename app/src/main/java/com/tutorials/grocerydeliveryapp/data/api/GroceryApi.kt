package com.tutorials.grocerydeliveryapp.data.api

import com.tutorials.grocerydeliveryapp.data.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GroceryApi {

    @GET("products/category/groceries")
    suspend fun getGroceries(): ProductResponse

    @GET("products/search")
    suspend fun searchProducts(@Query("q") query: String): ProductResponse
}
