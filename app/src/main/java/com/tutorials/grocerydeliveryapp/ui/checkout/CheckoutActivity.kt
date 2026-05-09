package com.tutorials.grocerydeliveryapp.ui.checkout

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tutorials.grocerydeliveryapp.GroceryApp
import com.tutorials.grocerydeliveryapp.databinding.ActivityCheckoutBinding
import com.tutorials.grocerydeliveryapp.ui.cart.CartViewModel
import com.tutorials.grocerydeliveryapp.ui.ordersuccess.OrderSuccessActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private lateinit var checkoutViewModel: CheckoutViewModel
    private lateinit var cartViewModel: CartViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as GroceryApp
        checkoutViewModel = ViewModelProvider(this)[CheckoutViewModel::class.java]
        cartViewModel = ViewModelProvider(this, CartViewModel.Factory(app.cartRepository))[CartViewModel::class.java]

        binding.btnBack.setOnClickListener { finish() }

        cartViewModel.cartItems.observe(this) { items ->
            val count = items.sumOf { it.quantity }
            binding.tvOrderItemCount.text = "$count items in cart"
        }

        cartViewModel.cartTotal.observe(this) { total ->
            binding.tvOrderTotal.text = "₹${String.format("%.2f", total ?: 0.0)}"
        }

        binding.btnPlaceOrder.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val street = binding.etStreet.text.toString().trim()
            val city = binding.etCity.text.toString().trim()
            val pincode = binding.etPincode.text.toString().trim()
            checkoutViewModel.validateAndPlaceOrder(name, street, city, pincode)
        }

        checkoutViewModel.formErrors.observe(this) { errors ->
            binding.tilName.error = errors["name"]
            binding.tilStreet.error = errors["street"]
            binding.tilCity.error = errors["city"]
            binding.tilPincode.error = errors["pincode"]
        }

        checkoutViewModel.orderPlaced.observe(this) { placed ->
            if (placed) {
                val total = cartViewModel.cartTotal.value ?: 0.0
                val itemCount = cartViewModel.cartItems.value?.sumOf { it.quantity } ?: 0
                val orderId = "FB" + (10000..99999).random()
                
                // Save order to database
                lifecycleScope.launch {
                    val order = com.tutorials.grocerydeliveryapp.data.db.OrderEntity(
                        orderId = orderId,
                        totalAmount = total,
                        itemCount = itemCount,
                        timestamp = System.currentTimeMillis(),
                        paymentMethod = "Online/COD"
                    )
                    app.orderRepository.saveOrder(order)
                    
                    cartViewModel.clearCart()

                    val intent = Intent(this@CheckoutActivity, OrderSuccessActivity::class.java)
                    intent.putExtra("orderId", orderId)
                    intent.putExtra("totalAmount", total)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)

                    checkoutViewModel.onOrderHandled()
                }
            }
        }
    }
}
