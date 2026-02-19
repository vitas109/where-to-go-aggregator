package com.wheretogo.app.ui.reviews

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wheretogo.app.databinding.ItemReviewBinding
import com.wheretogo.app.model.Review

class ReviewAdapter(private val reviews: List<Review>) : 
    RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    class ReviewViewHolder(val binding: ItemReviewBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]
        holder.binding.tvUserName.text = review.userName
        holder.binding.tvRating.text = String.format("%.1f", review.rating)
        holder.binding.ratingBar.rating = review.rating
        holder.binding.tvComment.text = review.comment
        holder.binding.tvDate.text = review.date
    }

    override fun getItemCount() = reviews.size
}
