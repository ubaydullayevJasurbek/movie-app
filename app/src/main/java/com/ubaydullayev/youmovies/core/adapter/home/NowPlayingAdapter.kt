package com.ubaydullayev.youmovies.core.adapter.home

import android.R.attr.rating
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ubaydullayev.youmovies.core.models.nowplaying.Result
import com.ubaydullayev.youmovies.databinding.ItemNowplayingBinding

class NowPlayingAdapter: RecyclerView.Adapter<NowPlayingAdapter.ViewHolder>() {

    private val data = ArrayList<Result>()
    var onClickNowPlaying:((id:Int) -> Unit)? = null

    fun setData(newData: List<Result>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemNowplayingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindData(data[position])
    }

    override fun getItemCount(): Int = data.size

    inner class ViewHolder(private val binding: ItemNowplayingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(item: Result) {
            binding.titleTv.text = item.title
            binding.imageNowPlaying.load("https://image.tmdb.org/t/p/w500"+item.posterPath){
            }
            itemView.setOnClickListener {
                onClickNowPlaying?.invoke(item.id!!)
            }
        }
    }
}
