package com.tutorials.grocerydeliveryapp.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.tutorials.grocerydeliveryapp.R
import com.tutorials.grocerydeliveryapp.data.db.CartEntity
import com.tutorials.grocerydeliveryapp.databinding.ItemCartBinding

class CartAdapter(
    private val onPlus: (CartEntity) -> Unit,
    private val onMinus: (CartEntity) -> Unit,
    private val onDelete: (CartEntity) -> Unit
) : ListAdapter<CartEntity, CartAdapter.CartViewHolder>(CartDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CartViewHolder(
        private val binding: ItemCartBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartEntity) {
            binding.tvCartItemName.text = item.productName
            binding.tvCartItemPrice.text = "₹${String.format("%.2f", item.productPrice * item.quantity)}"
            binding.tvCartQuantity.text = item.quantity.toString()

            Glide.with(binding.ivCartItem.context)
                .load(item.productImage)
                .centerCrop()
                .into(binding.ivCartItem)

            binding.btnCartPlus.setOnClickListener { onPlus(item) }
            binding.btnCartMinus.setOnClickListener { onMinus(item) }
            binding.btnDeleteItem.setOnClickListener {
                it.startAnimation(AnimationUtils.loadAnimation(it.context, R.anim.fade_in))
                onDelete(item)
            }
        }
    }

    class CartDiffCallback : DiffUtil.ItemCallback<CartEntity>() {
        override fun areItemsTheSame(a: CartEntity, b: CartEntity) = a.productId == b.productId
        override fun areContentsTheSame(a: CartEntity, b: CartEntity) = a == b
    }
}
