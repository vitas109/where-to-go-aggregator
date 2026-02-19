package com.wheretogo.app.ui.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.wheretogo.app.R
import com.wheretogo.app.databinding.ItemPlaceBinding
import com.wheretogo.app.model.Place

class PlaceSearchAdapter(
    private val onItemClick: (Place) -> Unit
) : ListAdapter<Place, PlaceSearchAdapter.PlaceViewHolder>(PlaceDiffCallback()) {

    class PlaceViewHolder(val binding: ItemPlaceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val binding = ItemPlaceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PlaceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {
        val place = getItem(position)
        holder.binding.tvName.text = place.name
        holder.binding.tvAddress.text = place.address
        holder.binding.tvCategory.text = place.category.displayName
        holder.binding.tvRating.text = String.format("%.1f", place.rating)
        holder.binding.tvReviewCount.text = holder.itemView.context.getString(
            R.string.reviews_count,
            place.reviewCount
        )
        
        val hoursText = if (place.is24Hours) {
            holder.itemView.context.getString(R.string.is_24h)
        } else {
            place.workingHours
        }
        holder.binding.tvHours.text = hoursText

        holder.itemView.setOnClickListener {
            onItemClick(place)
        }
    }

    class PlaceDiffCallback : DiffUtil.ItemCallback<Place>() {
        override fun areItemsTheSame(oldItem: Place, newItem: Place): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Place, newItem: Place): Boolean {
            return oldItem == newItem
        }
    }
}
