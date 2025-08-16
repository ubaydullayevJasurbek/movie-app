package com.ubaydullayev.youmovies.core.adapter.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ubaydullayev.youmovies.core.models.search.Result
import com.ubaydullayev.youmovies.databinding.ItemSearchPopularBinding

class SearchAdapter(
    private val onItemClick: (Result) -> Unit
) : ListAdapter<Result, SearchAdapter.SearchViewHolder>(DiffCallback) {

    inner class SearchViewHolder(private val binding: ItemSearchPopularBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Result) {
            binding.apply {
                textTitle.text = movie.title
                textRating.text = movie.voteAverage.toString()

                Glide.with(imagePoster.context)
                    .load("https://image.tmdb.org/t/p/w500${movie.posterPath}")
                    .into(imagePoster)

                root.setOnClickListener {
                    onItemClick(movie)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val binding = ItemSearchPopularBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SearchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Result>() {
            override fun areItemsTheSame(oldItem: Result, newItem: Result): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Result, newItem: Result): Boolean =
                oldItem == newItem
        }
    }
}
