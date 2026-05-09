package com.tutorials.grocerydeliveryapp.ui.cart

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.tutorials.grocerydeliveryapp.GroceryApp
import com.tutorials.grocerydeliveryapp.databinding.ActivityCartBinding
import com.tutorials.grocerydeliveryapp.ui.checkout.CheckoutActivity

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var cartViewModel: CartViewModel
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as GroceryApp
        cartViewModel = ViewModelProvider(this, CartViewModel.Factory(app.cartRepository))[CartViewModel::class.java]

        setupRecyclerView()
        observeCart()

        binding.btnBack.setOnClickListener { finish() }

        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }

        binding.btnBrowse.setOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onPlus = { cartViewModel.incrementItem(it.productId) },
            onMinus = { cartViewModel.decrementItem(it.productId) },
            onDelete = { cartViewModel.removeItem(it.productId) }
        )
        binding.rvCartItems.layoutManager = LinearLayoutManager(this)
        binding.rvCartItems.adapter = cartAdapter
    }

    private fun observeCart() {
        cartViewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items)
            if (items.isEmpty()) {
                binding.layoutCartEmpty.visibility = View.VISIBLE
                binding.layoutBillSummary.visibility = View.GONE
            } else {
                binding.layoutCartEmpty.visibility = View.GONE
                binding.layoutBillSummary.visibility = View.VISIBLE
            }
        }

        cartViewModel.cartTotal.observe(this) { total ->
            val amount = total ?: 0.0
            binding.tvItemTotal.text = "₹${String.format("%.2f", amount)}"
            binding.tvTotalAmount.text = "₹${String.format("%.2f", amount)}"
        }
    }
}
