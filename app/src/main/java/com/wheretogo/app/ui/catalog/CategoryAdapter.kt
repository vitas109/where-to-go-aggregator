package com.wheretogo.app.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wheretogo.app.R
import com.wheretogo.app.databinding.ItemCategoryBinding
import com.wheretogo.app.model.Category

class CategoryAdapter(
    private val onItemClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private val categories = Category.values().toList()

    class CategoryViewHolder(val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.binding.tvName.text = category.displayName
        
        val colorResId = when (category) {
            Category.CAFE -> R.color.category_cafe
            Category.RESTAURANT -> R.color.category_restaurant
            Category.QUEST -> R.color.category_quest
            Category.CLUBS -> R.color.category_clubs
            Category.BARS -> R.color.category_bars
            Category.PARKS -> R.color.category_parks
            Category.MUSEUMS -> R.color.category_museums
            Category.THEATERS -> R.color.category_theaters
            Category.EXHIBITIONS -> R.color.category_exhibitions
        }
        holder.binding.cardCategory.setCardBackgroundColor(
            holder.itemView.context.getColor(colorResId)
        )

        holder.itemView.setOnClickListener {
            onItemClick(category)
        }
    }

    override fun getItemCount() = categories.size
}
