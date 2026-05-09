package com.tutorials.grocerydeliveryapp.data.repository

import com.tutorials.grocerydeliveryapp.data.db.OrderDao
import com.tutorials.grocerydeliveryapp.data.db.OrderEntity

class OrderRepository(private val orderDao: OrderDao) {

    val allOrders = orderDao.getAllOrders()

    suspend fun saveOrder(order: OrderEntity) {
        orderDao.insertOrder(order)
    }
}
