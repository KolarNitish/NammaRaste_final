package com.nammaraste.health.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammaraste.health.R
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.databinding.ItemReportBinding
import com.nammaraste.health.utils.DateUtils

class RecentReportAdapter :
    ListAdapter<DamageReport, RecentReportAdapter.ReportViewHolder>(DiffCallback()) {

    inner class ReportViewHolder(private val binding: ItemReportBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(report: DamageReport) {
            binding.tvRoadName.text = report.roadName
            binding.tvDescription.text = report.description
            binding.tvTimestamp.text = DateUtils.formatTimestamp(report.timestampMillis)

            // Severity badge
            val severityColor = when (report.severity) {
                "Severe" -> R.color.health_red
                "Moderate" -> R.color.health_yellow
                else -> R.color.health_green
            }
            binding.tvSeverity.text = report.severity
            binding.tvSeverity.setTextColor(
                ContextCompat.getColor(binding.root.context, severityColor)
            )

            // Status badge
            val statusColor = when (report.status) {
                "Resolved" -> R.color.health_green
                "In-Progress" -> R.color.health_yellow
                else -> R.color.gray_600
            }
            binding.tvStatus.text = report.status
            binding.tvStatus.setTextColor(
                ContextCompat.getColor(binding.root.context, statusColor)
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReportViewHolder {
        val binding = ItemReportBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReportViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReportViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<DamageReport>() {
        override fun areItemsTheSame(oldItem: DamageReport, newItem: DamageReport) =
            oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: DamageReport, newItem: DamageReport) =
            oldItem == newItem
    }
}
