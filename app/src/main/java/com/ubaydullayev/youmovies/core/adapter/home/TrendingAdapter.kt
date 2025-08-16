package com.ubaydullayev.youmovies.core.adapter.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ubaydullayev.youmovies.R
import com.ubaydullayev.youmovies.core.models.trending.Result
import com.ubaydullayev.youmovies.databinding.ItemTrendingBinding

class TrendingAdapter : RecyclerView.Adapter<TrendingAdapter.ViewHolder>() {

    private val data = ArrayList<Result>()
    var onClickTrending: ((id: Int) -> Unit)? = null

    fun setData(data: List<Result>) {
        this.data.clear()
        this.data.addAll(data)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        return ViewHolder(
            ItemTrendingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bindData(data[position])
    }

    override fun getItemCount(): Int {
        return data.size
    }

    inner class ViewHolder(private val binding: ItemTrendingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindData(data: Result) {
            binding.textTitle.text = data.title ?: "No title"

            val rating = data.voteAverage
            binding.textRating.text = "⭐ ${String.format("%.1f", rating)}"

            val posterUrl = "https://image.tmdb.org/t/p/original${data.posterPath}"
            binding.imagePoster.load(posterUrl) {
                placeholder(R.drawable.image_place)
                error(R.drawable.image_place)
                crossfade(true)
            }
            itemView.setOnClickListener {
                onClickTrending?.invoke(data.id!!)
            }
        }

    }
}