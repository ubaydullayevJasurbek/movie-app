package com.ubaydullayev.youmovies.core.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ubaydullayev.youmovies.core.adapter.home.ImageSliderAdapter
import com.ubaydullayev.youmovies.core.adapter.home.NowPlayingAdapter
import com.ubaydullayev.youmovies.core.adapter.home.TrendingAdapter
import com.ubaydullayev.youmovies.core.adapter.home.UpcomingAdapter
import com.ubaydullayev.youmovies.core.models.BaseModel
import com.ubaydullayev.youmovies.core.models.imageslider.SliderResponse
import com.ubaydullayev.youmovies.core.models.nowplaying.NowPlayingResponse
import com.ubaydullayev.youmovies.core.models.trending.TrendingResponse
import com.ubaydullayev.youmovies.core.models.upcoming.UpcomingResponse
import com.ubaydullayev.youmovies.databinding.ItemParentImagesilderBinding
import com.ubaydullayev.youmovies.databinding.ItemParentNowplayingBinding
import com.ubaydullayev.youmovies.databinding.ItemParentTrendingBinding
import com.ubaydullayev.youmovies.databinding.ItemParentUpcomingBinding

class MultiAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val data = ArrayList<BaseModel>()

    var onClickSlider: ((id: Int) -> Unit)? = null
    var onClickTrending: ((id: Int) -> Unit)? = null
    var onClickNowPlaying: ((id: Int) -> Unit)? = null
    var onClickUpcoming: ((id: Int) -> Unit)? = null
    fun setData(data: ArrayList<BaseModel>) {
        this.data.clear()
        data.sortBy { it.getType() }
        this.data.addAll(data)
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return data[position].getType()
    }

    inner class ImageSliderViewHolder(private val binding: ItemParentImagesilderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private val adapter by lazy { ImageSliderAdapter() }

        fun bindData(data: SliderResponse) {
            binding.recItemImageSlider.adapter = adapter
            adapter.setData(data.results?:emptyList())
            adapter.onClickSlider={
                onClickSlider?.invoke(it)
            }
        }
    }

    inner class TrendingViewHolder(private val binding: ItemParentTrendingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val adapter by lazy { TrendingAdapter() }
        fun bindData(data: TrendingResponse) {
            binding.recItemTrending.adapter = adapter
            adapter.setData(data.results?:emptyList())
            adapter.onClickTrending = {
                onClickTrending?.invoke(it)
            }

        }

    }

    inner class NowPlayingViewHolder(private val binding: ItemParentNowplayingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private val adapter by lazy { NowPlayingAdapter() }
        fun bindData(data: NowPlayingResponse) {
            binding.recItemNowPlaying.adapter = adapter
            adapter.setData(data.results?:emptyList())
            adapter.onClickNowPlaying = {
                onClickNowPlaying?.invoke(it)
            }
        }
    }

    inner class UpcomingViewHolder(private val binding: ItemParentUpcomingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private val adapter by lazy { UpcomingAdapter() }
        fun bindData(data: UpcomingResponse) {
            binding.recItemUpcoming.adapter = adapter
            adapter.setData(data.results?:emptyList())
            adapter.onClickUpcoming = {
                onClickUpcoming?.invoke(it)
            }
        }

    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return when (viewType) {
            BaseModel.TYPE_IMAGE_SLIDER -> {
                ImageSliderViewHolder(
                    ItemParentImagesilderBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }

            BaseModel.TYPE_TRENDING -> {
                TrendingViewHolder(
                    ItemParentTrendingBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }

            BaseModel.TYPE_NOW_PLAYING -> {
                NowPlayingViewHolder(
                    ItemParentNowplayingBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }

            BaseModel.TYPE_UPCOMING -> {
                UpcomingViewHolder(
                    ItemParentUpcomingBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }

            else -> throw IllegalArgumentException("Unknown viewType: $viewType")
        }
    }


    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {

        val viewType = getItemViewType(position)
        when (viewType) {
            BaseModel.TYPE_IMAGE_SLIDER -> {
                (holder as ImageSliderViewHolder).bindData(data[position] as SliderResponse)
            }

            BaseModel.TYPE_TRENDING -> {
                (holder as TrendingViewHolder).bindData(data[position] as TrendingResponse)
            }

            BaseModel.TYPE_NOW_PLAYING -> {
                (holder as NowPlayingViewHolder).bindData(data[position] as NowPlayingResponse)
            }

            BaseModel.TYPE_UPCOMING -> {
                (holder as UpcomingViewHolder).bindData(data[position] as UpcomingResponse)
            }
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }

}

