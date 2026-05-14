package com.nammaraste.health.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.nammaraste.health.R
import com.nammaraste.health.data.db.AppDatabase
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.databinding.FragmentDashboardBinding
import com.nammaraste.health.ui.adapter.RecentReportAdapter
import com.nammaraste.health.ui.adapter.TopRoadAdapter
import com.nammaraste.health.ui.auth.LoginActivity
import com.nammaraste.health.utils.ViewModelFactory

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels {
        val db = AppDatabase.getInstance(requireContext())
        ViewModelFactory(RoadRepository(db.roadDao(), db.damageReportDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recentAdapter = RecentReportAdapter()
        binding.rvRecentReports.layoutManager =
            LinearLayoutManager(requireContext())
        binding.rvRecentReports.adapter = recentAdapter

        val topRoadAdapter = TopRoadAdapter()
        binding.rvBestRoads.layoutManager =
            LinearLayoutManager(requireContext())
        binding.rvBestRoads.adapter = topRoadAdapter

        // Observe stats
        viewModel.totalRoads.observe(viewLifecycleOwner) {
            binding.tvTotalRoads.text = it?.toString() ?: "0"
        }

        viewModel.totalReports.observe(viewLifecycleOwner) {
            binding.tvTotalReports.text = it?.toString() ?: "0"
        }

        viewModel.greenCount.observe(viewLifecycleOwner) {
            binding.tvGreenCount.text = it?.toString() ?: "0"
        }

        viewModel.yellowCount.observe(viewLifecycleOwner) {
            binding.tvYellowCount.text = it?.toString() ?: "0"
        }

        viewModel.redCount.observe(viewLifecycleOwner) {
            binding.tvRedCount.text = it?.toString() ?: "0"
        }

        viewModel.topGreenRoads.observe(viewLifecycleOwner) {
            topRoadAdapter.submitList(it)
        }

        viewModel.recentReports.observe(viewLifecycleOwner) {
            recentAdapter.submitList(it)
        }

        // Navigation
        binding.btnReportDamage.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_report)
        }

        binding.btnViewMap.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_map)
        }

        binding.btnViewDirectory.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_directory)
        }

        // Logout Button
        binding.btnLogout.setOnClickListener {

            // Firebase Logout
            FirebaseAuth.getInstance().signOut()

            // Open Login Screen
            val intent = Intent(requireContext(), LoginActivity::class.java)

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}