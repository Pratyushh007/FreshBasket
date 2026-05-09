package com.tutorials.grocerydeliveryapp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val orderId: String,
    val totalAmount: Double,
    val itemCount: Int,
    val timestamp: Long,
    val paymentMethod: String
)
