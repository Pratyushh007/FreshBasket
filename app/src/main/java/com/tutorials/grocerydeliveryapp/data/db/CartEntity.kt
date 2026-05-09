package com.tutorials.grocerydeliveryapp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartEntity(
    @PrimaryKey val productId: Int,
    val productName: String,
    val productPrice: Double,
    val productImage: String,
    val quantity: Int
)
