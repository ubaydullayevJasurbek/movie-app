package com.ubaydullayev.youmovies.core.adapter.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ubaydullayev.youmovies.databinding.ItemSavedMovieBinding
import com.ubaydullayev.youmovies.ui.main.save.SavedMoviesEntity

class SavedMovieAdapter : ListAdapter<SavedMoviesEntity, SavedMovieAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(val binding: ItemSavedMovieBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: SavedMoviesEntity) {
            binding.textTitle.text = movie.title
            binding.textOverview.text = movie.textOverride
            binding.imagePoster.load("https://image.tmdb.org/t/p/w500${movie.posterPath}")

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemSavedMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<SavedMoviesEntity>() {
        override fun areItemsTheSame(oldItem: SavedMoviesEntity, newItem: SavedMoviesEntity) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SavedMoviesEntity, newItem: SavedMoviesEntity) = oldItem == newItem
    }
}
