package com.nammaraste.health.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.databinding.ItemBestRoadBinding

class TopRoadAdapter : ListAdapter<Road, TopRoadAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemBestRoadBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(road: Road, position: Int) {
            binding.tvRank.text = "${position + 1}"
            binding.tvRoadName.text = road.name
            binding.tvTaluka.text = road.taluka
            binding.tvLength.text = "${road.lengthKm} km"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBestRoadBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    class DiffCallback : DiffUtil.ItemCallback<Road>() {
        override fun areItemsTheSame(o: Road, n: Road) = o.id == n.id
        override fun areContentsTheSame(o: Road, n: Road) = o == n
    }
}
