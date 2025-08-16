package com.ubaydullayev.youmovies.core.adapter.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ubaydullayev.youmovies.core.models.actors.Cast
import com.ubaydullayev.youmovies.databinding.ItemCastBinding

class CastAdapter : RecyclerView.Adapter<CastAdapter.CastViewHolder>() {

    private val castList = mutableListOf<Cast>()

    fun setData(list: List<Cast>) {
        castList.clear()
        castList.addAll(list)
        notifyDataSetChanged()
    }

    inner class CastViewHolder(val binding: ItemCastBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Cast) {
            binding.textActorName.text = item.name
            binding.imageActor.load("https://image.tmdb.org/t/p/w500${item.profilePath}")
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val binding = ItemCastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CastViewHolder(binding)
    }

    override fun getItemCount(): Int = castList.size

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        holder.bind(castList[position])
    }
}
