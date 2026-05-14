package com.nammaraste.health.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammaraste.health.R
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.databinding.ItemRoadBinding

class RoadAdapter(
    private val onItemClick: (Road) -> Unit
) : ListAdapter<Road, RoadAdapter.RoadViewHolder>(DiffCallback()) {

    inner class RoadViewHolder(private val binding: ItemRoadBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(road: Road) {
            binding.tvRoadName.text = road.name
            binding.tvTaluka.text = "${road.taluka} · ${road.lengthKm} km"
            binding.tvContractor.text = road.contractorName
            binding.tvWarranty.text = "Warranty: ${road.warrantyYears} yrs"

            val (statusText, colorRes) = when (road.healthStatus) {
                "GREEN" -> Pair("GOOD", R.color.health_green)
                "YELLOW" -> Pair("FAIR", R.color.health_yellow)
                else -> Pair("POOR", R.color.health_red)
            }
            binding.tvHealthBadge.text = statusText
            val color = ContextCompat.getColor(binding.root.context, colorRes)
            binding.tvHealthBadge.setTextColor(color)
            binding.tvHealthBadge.setBackgroundColor(
                ContextCompat.getColor(binding.root.context,
                    when (road.healthStatus) {
                        "GREEN" -> R.color.health_green_bg
                        "YELLOW" -> R.color.health_yellow_bg
                        else -> R.color.health_red_bg
                    })
            )

            binding.root.setOnClickListener { onItemClick(road) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoadViewHolder {
        val binding = ItemRoadBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RoadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RoadViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Road>() {
        override fun areItemsTheSame(oldItem: Road, newItem: Road) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Road, newItem: Road) = oldItem == newItem
    }
}
