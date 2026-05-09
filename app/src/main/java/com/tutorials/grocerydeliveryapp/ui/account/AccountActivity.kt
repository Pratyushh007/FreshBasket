package com.tutorials.grocerydeliveryapp.ui.account

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.tutorials.grocerydeliveryapp.GroceryApp
import com.tutorials.grocerydeliveryapp.databinding.ActivityAccountBinding
import com.tutorials.grocerydeliveryapp.ui.login.LoginActivity

class AccountActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAccountBinding
    private lateinit var accountViewModel: AccountViewModel
    private lateinit var orderAdapter: OrderAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as GroceryApp
        accountViewModel = ViewModelProvider(this, AccountViewModel.Factory(app.orderRepository))[AccountViewModel::class.java]

        setupRecyclerView()
        observeOrders()
        setupThemeToggle()

        binding.btnBack.setOnClickListener { finish() }

        binding.btnLogout.setOnClickListener {
            val sharedPrefs = getSharedPreferences("AuthPrefs", Context.MODE_PRIVATE)
            sharedPrefs.edit().putBoolean("isLoggedIn", false).apply()
            
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        
        // Mock phone number
        binding.tvUserPhone.text = "+91 9876543210"
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter()
        binding.rvOrders.layoutManager = LinearLayoutManager(this)
        binding.rvOrders.adapter = orderAdapter
    }

    private fun observeOrders() {
        accountViewModel.allOrders.observe(this) { orders ->
            orderAdapter.submitList(orders)
            if (orders.isEmpty()) {
                binding.tvNoOrders.visibility = View.VISIBLE
                binding.rvOrders.visibility = View.GONE
            } else {
                binding.tvNoOrders.visibility = View.GONE
                binding.rvOrders.visibility = View.VISIBLE
            }
        }
    }

    private fun setupThemeToggle() {
        val sharedPrefs = getSharedPreferences("ThemePrefs", Context.MODE_PRIVATE)
        val isDarkMode = sharedPrefs.getBoolean("isDarkMode", false)
        
        binding.switchDarkMode.isChecked = isDarkMode
        
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("isDarkMode", isChecked).apply()
            
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}
