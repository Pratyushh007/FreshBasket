package com.tutorials.grocerydeliveryapp.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tutorials.grocerydeliveryapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        binding.btnSendOtp.setOnClickListener {
            val phone = binding.etPhone.text.toString().trim()
            viewModel.onSendOtpClicked(phone)
        }

        viewModel.phoneError.observe(this) { error ->
            binding.tilPhone.error = error
        }

        viewModel.navigateToOtp.observe(this) { phone ->
            if (phone != null) {
                val intent = Intent(this, OtpActivity::class.java)
                intent.putExtra("phone", phone)
                startActivity(intent)
                viewModel.onNavigationHandled()
            }
        }
    }
}
