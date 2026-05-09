package com.tutorials.grocerydeliveryapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.tutorials.grocerydeliveryapp.R
import com.tutorials.grocerydeliveryapp.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onCategorySelected: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var categories = listOf<String>()
    private var selectedIndex = 0

    fun submitList(list: List<String>) {
        categories = list
        selectedIndex = 0
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position], position == selectedIndex)
    }

    override fun getItemCount() = categories.size

    inner class CategoryViewHolder(
        private val binding: ItemCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: String, isSelected: Boolean) {
            binding.tvCategoryName.text = category
            val ctx = binding.root.context

            if (isSelected) {
                binding.tvCategoryName.setBackgroundResource(R.drawable.bg_category_selected)
                binding.tvCategoryName.setTextColor(ContextCompat.getColor(ctx, R.color.white))
            } else {
                binding.tvCategoryName.setBackgroundResource(R.drawable.bg_category_unselected)
                binding.tvCategoryName.setTextColor(ContextCompat.getColor(ctx, R.color.text_secondary))
            }

            binding.root.setOnClickListener {
                val prevIndex = selectedIndex
                selectedIndex = bindingAdapterPosition
                notifyItemChanged(prevIndex)
                notifyItemChanged(selectedIndex)
                onCategorySelected(category)
            }
        }
    }
}
