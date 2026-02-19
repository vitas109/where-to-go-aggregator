package com.wheretogo.app.ui.news

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wheretogo.app.databinding.ItemNewsBinding
import com.wheretogo.app.model.News

class NewsAdapter(private val newsList: List<News>) : 
    RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    class NewsViewHolder(val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val news = newsList[position]
        holder.binding.tvTitle.text = news.title
        holder.binding.tvDescription.text = news.description
        holder.binding.tvPlaceName.text = news.placeName
        holder.binding.tvDate.text = news.date
    }

    override fun getItemCount() = newsList.size
}
