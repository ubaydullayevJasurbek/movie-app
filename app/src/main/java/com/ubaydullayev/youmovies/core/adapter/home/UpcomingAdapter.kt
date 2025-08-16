package com.ubaydullayev.youmovies.core.adapter.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.fragment.R
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ubaydullayev.youmovies.core.models.upcoming.Result
import com.ubaydullayev.youmovies.databinding.ItemUpcomingBinding

class UpcomingAdapter : RecyclerView.Adapter<UpcomingAdapter.ViewHolder>() {

    private val data = ArrayList<Result>()
    var onClickUpcoming: ((id: Int) -> Unit)? = null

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
            ItemUpcomingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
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

    inner class ViewHolder(private val binding: ItemUpcomingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(data: Result) {
            binding.textTitle.text = data.title ?: ""
            binding.textOverview.text = data.overview ?: ""

            // Rasm yuklash
            val imageUrl = "https://image.tmdb.org/t/p/original${data.posterPath ?: ""}"
            binding.imagePoster.load(imageUrl) {
                placeholder(com.ubaydullayev.youmovies.R.drawable.image_place)
                error(com.ubaydullayev.youmovies.R.drawable.image_place)
                crossfade(true)
            }

            itemView.setOnClickListener {
                data.id?.let { id -> onClickUpcoming?.invoke(id) }
            }
        }
    }

}