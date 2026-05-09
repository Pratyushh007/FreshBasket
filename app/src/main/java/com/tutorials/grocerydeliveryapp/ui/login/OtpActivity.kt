package com.tutorials.grocerydeliveryapp.ui.login

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tutorials.grocerydeliveryapp.databinding.ActivityOtpBinding
import com.tutorials.grocerydeliveryapp.ui.home.HomeActivity

class OtpActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOtpBinding
    private lateinit var otpFields: List<EditText>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val phone = intent.getStringExtra("phone") ?: ""
        binding.tvOtpSubtitle.text = "Enter the 4-digit code sent to\n+91 $phone"

        otpFields = listOf(binding.etOtp1, binding.etOtp2, binding.etOtp3, binding.etOtp4)
        setupOtpAutoFocus()

        binding.btnVerifyOtp.setOnClickListener {
            val enteredOtp = otpFields.joinToString("") { it.text.toString() }
            if (enteredOtp == "1234") {
                binding.tvOtpError.visibility = View.GONE
                Toast.makeText(this, "Verified successfully!", Toast.LENGTH_SHORT).show()
                
                // Save login state
                val sharedPrefs = getSharedPreferences("AuthPrefs", android.content.Context.MODE_PRIVATE)
                sharedPrefs.edit().putBoolean("isLoggedIn", true).apply()
                
                val intent = Intent(this, HomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } else {
                binding.tvOtpError.text = "Invalid OTP. Try 1234"
                binding.tvOtpError.visibility = View.VISIBLE
            }
        }

        binding.tvResendOtp.setOnClickListener {
            otpFields.forEach { it.text.clear() }
            otpFields[0].requestFocus()
            binding.tvOtpError.visibility = View.GONE
            Toast.makeText(this, "OTP resent!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupOtpAutoFocus() {
        for (i in otpFields.indices) {
            otpFields[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && i < otpFields.size - 1) {
                        otpFields[i + 1].requestFocus()
                    }
                }
            })

            otpFields[i].setOnKeyListener { _, keyCode, event ->
                if (keyCode == android.view.KeyEvent.KEYCODE_DEL
                    && event.action == android.view.KeyEvent.ACTION_DOWN
                    && otpFields[i].text.isEmpty()
                    && i > 0
                ) {
                    otpFields[i - 1].requestFocus()
                    otpFields[i - 1].text.clear()
                    true
                } else false
            }
        }
    }
}
