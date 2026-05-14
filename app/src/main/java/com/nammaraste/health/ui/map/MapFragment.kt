package com.nammaraste.health.ui.map

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.*
import com.nammaraste.health.R
import com.nammaraste.health.data.db.AppDatabase
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.databinding.FragmentMapBinding
import com.nammaraste.health.utils.ViewModelFactory

class MapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    private var googleMap: GoogleMap? = null

    private val viewModel: MapViewModel by viewModels {
        val db = AppDatabase.getInstance(requireContext())
        ViewModelFactory(RoadRepository(db.roadDao(), db.damageReportDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true

        // Default camera — Mysuru district center
        val mysuru = LatLng(12.2958, 76.6394)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(mysuru, 9f))

        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            map.clear()
            roads.forEach { road -> drawRoadOnMap(road) }
        }
    }

    private fun drawRoadOnMap(road: Road) {
        val map = googleMap ?: return

        val color = when (road.healthStatus) {
            "GREEN" -> 0xFF4CAF50.toInt()
            "YELLOW" -> 0xFFFF9800.toInt()
            "RED" -> 0xFFF44336.toInt()
            else -> 0xFF4CAF50.toInt()
        }

        val startPoint = LatLng(road.startLat, road.startLng)
        val endPoint = LatLng(road.endLat, road.endLng)

        // Draw polyline
        map.addPolyline(
            PolylineOptions()
                .add(startPoint, endPoint)
                .color(color)
                .width(8f)
                .clickable(true)
        )

        // Add a marker at midpoint
        val midLat = (road.startLat + road.endLat) / 2
        val midLng = (road.startLng + road.endLng) / 2
        map.addMarker(
            MarkerOptions()
                .position(LatLng(midLat, midLng))
                .title(road.name)
                .snippet("${road.contractorName} | ${road.healthStatus} | Warranty: ${road.warrantyYears} yrs")
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
