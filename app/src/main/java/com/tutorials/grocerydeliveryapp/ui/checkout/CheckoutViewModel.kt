package com.tutorials.grocerydeliveryapp.ui.checkout

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CheckoutViewModel : ViewModel() {

    private val _formErrors = MutableLiveData<Map<String, String>>()
    val formErrors: LiveData<Map<String, String>> = _formErrors

    private val _orderPlaced = MutableLiveData<Boolean>()
    val orderPlaced: LiveData<Boolean> = _orderPlaced

    fun validateAndPlaceOrder(name: String, street: String, city: String, pincode: String) {
        val errors = mutableMapOf<String, String>()

        if (name.isBlank()) errors["name"] = "This field is required"
        if (street.isBlank()) errors["street"] = "This field is required"
        if (city.isBlank()) errors["city"] = "This field is required"
        if (pincode.length != 6 || !pincode.all { it.isDigit() }) {
            errors["pincode"] = "Enter a valid 6-digit pincode"
        }

        _formErrors.value = errors

        if (errors.isEmpty()) {
            _orderPlaced.value = true
        }
    }

    fun onOrderHandled() {
        _orderPlaced.value = false
    }
}
