package com.tutorials.grocerydeliveryapp.ui.ordersuccess

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.tutorials.grocerydeliveryapp.R
import com.tutorials.grocerydeliveryapp.databinding.ActivityOrderSuccessBinding
import com.tutorials.grocerydeliveryapp.ui.home.HomeActivity

class OrderSuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val orderId = intent.getStringExtra("orderId") ?: "#FB00000"
        val totalAmount = intent.getDoubleExtra("totalAmount", 0.0)

        binding.tvOrderId.text = "#$orderId"
        binding.tvTotalAmount.text = "₹${String.format("%.2f", totalAmount)}"

        val scaleAnim = AnimationUtils.loadAnimation(this, R.anim.scale_fade_in)
        binding.successIconContainer.startAnimation(scaleAnim)

        val slideAnim = AnimationUtils.loadAnimation(this, R.anim.slide_up)
        binding.orderDetailsCard.postDelayed({
            binding.orderDetailsCard.startAnimation(slideAnim)
        }, 300)

        binding.btnContinueShopping.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
