package com.tutorials.grocerydeliveryapp.ui.account

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tutorials.grocerydeliveryapp.data.db.OrderEntity
import com.tutorials.grocerydeliveryapp.data.repository.OrderRepository

class AccountViewModel(private val orderRepository: OrderRepository) : ViewModel() {

    val allOrders: LiveData<List<OrderEntity>> = orderRepository.allOrders

    class Factory(private val repo: OrderRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return AccountViewModel(repo) as T
        }
    }
}
