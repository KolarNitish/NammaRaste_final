package com.nammaraste.health.ui.directory

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaraste.health.data.db.AppDatabase
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.databinding.FragmentDirectoryBinding
import com.nammaraste.health.ui.adapter.RoadAdapter
import com.nammaraste.health.utils.ViewModelFactory

class DirectoryFragment : Fragment() {

    private var _binding: FragmentDirectoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DirectoryViewModel by viewModels {
        val db = AppDatabase.getInstance(requireContext())
        ViewModelFactory(RoadRepository(db.roadDao(), db.damageReportDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDirectoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = RoadAdapter { road ->
            val action = DirectoryFragmentDirections.actionDirectoryToDetail(road.id)
            findNavController().navigate(action)
        }
        binding.rvRoads.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRoads.adapter = adapter

        viewModel.roads.observe(viewLifecycleOwner) { roads ->
            adapter.submitList(roads)
            binding.tvNoResults.visibility = if (roads.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.etSearch.doAfterTextChanged { text ->
            viewModel.setQuery(text.toString())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
