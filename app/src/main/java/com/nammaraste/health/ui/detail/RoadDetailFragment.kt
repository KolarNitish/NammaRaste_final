package com.nammaraste.health.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.health.R
import com.nammaraste.health.data.db.AppDatabase
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.databinding.FragmentRoadDetailBinding
import com.nammaraste.health.ui.adapter.RecentReportAdapter
import com.nammaraste.health.utils.ViewModelFactory

class RoadDetailFragment : Fragment() {

    private var _binding: FragmentRoadDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RoadDetailViewModel by viewModels {
        val db = AppDatabase.getInstance(requireContext())
        ViewModelFactory(RoadRepository(db.roadDao(), db.damageReportDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRoadDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val roadId = arguments?.getLong("roadId") ?: return
        viewModel.loadRoad(roadId)

        val adapter = RecentReportAdapter()
        binding.rvRoadReports.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRoadReports.adapter = adapter

        viewModel.road.observe(viewLifecycleOwner) { road ->
            road ?: return@observe
            binding.tvRoadName.text = road.name
            binding.tvTaluka.text = "Taluka: ${road.taluka}, ${road.district}"
            binding.tvLength.text = "Length: ${road.lengthKm} km"
            binding.tvContractor.text = road.contractorName
            binding.tvPhone.text = road.contractorPhone
            binding.tvWarranty.text = "Warranty: ${road.warrantyYears} years (Built ${road.constructionYear})"

            val (statusText, colorRes) = when (road.healthStatus) {
                "GREEN" -> Pair("● GOOD", R.color.health_green)
                "YELLOW" -> Pair("● FAIR", R.color.health_yellow)
                else -> Pair("● POOR", R.color.health_red)
            }
            binding.tvHealthStatus.text = statusText
            binding.tvHealthStatus.setTextColor(ContextCompat.getColor(requireContext(), colorRes))
        }

        viewModel.getReports(roadId).observe(viewLifecycleOwner) { reports ->
            adapter.submitList(reports)
            binding.tvReportCount.text = "Damage Reports (${reports.size})"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
