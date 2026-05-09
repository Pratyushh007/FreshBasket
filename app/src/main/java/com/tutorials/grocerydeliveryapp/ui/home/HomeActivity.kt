package com.tutorials.grocerydeliveryapp.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.tutorials.grocerydeliveryapp.GroceryApp
import com.tutorials.grocerydeliveryapp.databinding.ActivityHomeBinding
import com.tutorials.grocerydeliveryapp.ui.cart.CartActivity
import com.tutorials.grocerydeliveryapp.ui.cart.CartViewModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var homeViewModel: HomeViewModel
    private lateinit var cartViewModel: CartViewModel
    private lateinit var productAdapter: ProductAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val app = application as GroceryApp
        homeViewModel = ViewModelProvider(this, HomeViewModel.Factory(app.productRepository))[HomeViewModel::class.java]
        cartViewModel = ViewModelProvider(this, CartViewModel.Factory(app.cartRepository))[CartViewModel::class.java]


        setupCategoryList()
        setupProductGrid()
        setupSearch()
        setupCartButton()
        observeData()
    }


    private fun setupCategoryList() {
        categoryAdapter = CategoryAdapter { category ->
            homeViewModel.setCategory(category)
        }
        binding.rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvCategories.adapter = categoryAdapter
    }

    private fun setupProductGrid() {
        productAdapter = ProductAdapter(
            onAddClick = { product -> cartViewModel.addProduct(product) },
            onPlusClick = { product -> cartViewModel.incrementItem(product.id) },
            onMinusClick = { product -> cartViewModel.decrementItem(product.id) }
        )
        binding.rvProducts.layoutManager = GridLayoutManager(this, 2)
        binding.rvProducts.adapter = productAdapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                homeViewModel.setSearchQuery(s?.toString() ?: "")
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupCartButton() {
        binding.btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        binding.btnAccount.setOnClickListener {
            startActivity(Intent(this, com.tutorials.grocerydeliveryapp.ui.account.AccountActivity::class.java))
        }
    }

    private fun observeData() {
        homeViewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        homeViewModel.errorMessage.observe(this) { error ->
            if (error != null) {
                binding.layoutError.visibility = View.VISIBLE
                binding.rvProducts.visibility = View.GONE
            } else {
                binding.layoutError.visibility = View.GONE
                binding.rvProducts.visibility = View.VISIBLE
            }
        }

        binding.btnRetry.setOnClickListener {
            homeViewModel.fetchProducts()
        }

        homeViewModel.products.observe(this) { products ->
            productAdapter.submitList(products)
            val categories = homeViewModel.getCategories()
            categoryAdapter.submitList(categories)
        }

        cartViewModel.cartItems.observe(this) { items ->
            val qtyMap = items.associate { it.productId to it.quantity }
            productAdapter.updateQuantities(qtyMap)
        }

        cartViewModel.cartCount.observe(this) { count ->
            val total = count ?: 0
            if (total > 0) {
                binding.tvCartBadge.text = total.toString()
                binding.tvCartBadge.visibility = View.VISIBLE
            } else {
                binding.tvCartBadge.visibility = View.GONE
            }
        }
    }
}
