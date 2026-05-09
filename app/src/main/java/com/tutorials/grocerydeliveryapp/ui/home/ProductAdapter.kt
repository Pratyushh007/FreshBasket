package com.tutorials.grocerydeliveryapp.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.tutorials.grocerydeliveryapp.R
import com.tutorials.grocerydeliveryapp.data.model.Product
import com.tutorials.grocerydeliveryapp.databinding.ItemProductBinding

class ProductAdapter(
    private val onAddClick: (Product) -> Unit,
    private val onPlusClick: (Product) -> Unit,
    private val onMinusClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    private val quantityMap = mutableMapOf<Int, Int>()

    fun updateQuantities(cartMap: Map<Int, Int>) {
        quantityMap.clear()
        quantityMap.putAll(cartMap)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.tvProductName.text = product.title
            binding.tvPrice.text = "₹${String.format("%.2f", product.price)}"

            val tagLabel = product.tags.firstOrNull()?.replaceFirstChar { it.uppercase() } ?: ""
            binding.tvProductTag.text = tagLabel

            Glide.with(binding.ivProduct.context)
                .load(product.thumbnail)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(binding.ivProduct)

            val qty = quantityMap[product.id] ?: 0
            if (qty > 0) {
                binding.btnAdd.visibility = View.GONE
                binding.layoutQuantity.visibility = View.VISIBLE
                binding.tvQuantity.text = qty.toString()
            } else {
                binding.btnAdd.visibility = View.VISIBLE
                binding.layoutQuantity.visibility = View.GONE
            }

            binding.btnAdd.setOnClickListener {
                it.startAnimation(AnimationUtils.loadAnimation(it.context, R.anim.scale_fade_in))
                onAddClick(product)
            }

            binding.btnPlus.setOnClickListener { onPlusClick(product) }
            binding.btnMinus.setOnClickListener { onMinusClick(product) }
        }
    }

    class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Product, newItem: Product) = oldItem == newItem
    }
}
