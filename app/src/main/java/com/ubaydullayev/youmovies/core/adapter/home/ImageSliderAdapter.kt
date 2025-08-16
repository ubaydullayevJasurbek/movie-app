package com.ubaydullayev.youmovies.core.adapter.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.models.SlideModel
import com.ubaydullayev.youmovies.core.models.imageslider.Result
import com.ubaydullayev.youmovies.databinding.ItemImagesliderBinding

class ImageSliderAdapter : RecyclerView.Adapter<ImageSliderAdapter.ViewHolder>() {

    private val data = ArrayList<Result>()
    var onClickSlider: ((id: Int) -> Unit)? = null


    fun setData(newData: List<Result>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemImagesliderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindData(data[position])
    }

    override fun getItemCount(): Int = data.size

    inner class ViewHolder(private val binding: ItemImagesliderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(item: Result) {
            val imageList = ArrayList<SlideModel>()
            imageList.add(
                SlideModel(
                    "https://image.tmdb.org/t/p/w500${item.backdropPath}",
                    item.title
                )
            )
            binding.imageSlider.setImageList(imageList, ScaleTypes.CENTER_CROP)
            binding.tvMovieInfo.text = item.releaseDate

            itemView.setOnClickListener {
                onClickSlider?.invoke(item.id!!)
            }
        }
    }

}

