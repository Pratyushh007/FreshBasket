package com.tutorials.grocerydeliveryapp.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    private val _phoneError = MutableLiveData<String?>()
    val phoneError: LiveData<String?> = _phoneError

    private val _navigateToOtp = MutableLiveData<String?>()
    val navigateToOtp: LiveData<String?> = _navigateToOtp

    fun onSendOtpClicked(phone: String) {
        if (phone.length != 10 || !phone.all { it.isDigit() }) {
            _phoneError.value = "Please enter a valid 10-digit number"
            return
        }
        _phoneError.value = null
        _navigateToOtp.value = phone
    }

    fun onNavigationHandled() {
        _navigateToOtp.value = null
    }
}
