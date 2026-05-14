package com.nammaraste.health.ui.report

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.nammaraste.health.data.db.AppDatabase
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.databinding.FragmentReportBinding
import com.nammaraste.health.utils.ViewModelFactory
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class ReportFragment : Fragment() {

    private var _binding: FragmentReportBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ReportViewModel by viewModels {
        val db = AppDatabase.getInstance(requireContext())
        ViewModelFactory(RoadRepository(db.roadDao(), db.damageReportDao()))
    }

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var capturedLat: Double = 0.0
    private var capturedLng: Double = 0.0
    private var photoPath: String = ""
    private var photoUri: Uri? = null
    private var roadList: List<Road> = emptyList()

    // Permission launchers
    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions.values.all { it }) {
            getLocation()
        } else {
            Toast.makeText(requireContext(), "Location permission required", Toast.LENGTH_SHORT).show()
        }
    }

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) launchCamera()
        else Toast.makeText(requireContext(), "Camera permission required", Toast.LENGTH_SHORT).show()
    }

    private val takePictureLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && photoUri != null) {
            binding.ivPhotoPreview.setImageURI(photoUri)
            binding.ivPhotoPreview.visibility = View.VISIBLE
            binding.tvPhotoStatus.text = "✓ Photo captured"
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        setupSeverityChips()

        // Observe roads for spinner
        viewModel.allRoads.observe(viewLifecycleOwner) { roads ->
            roadList = roads
            val names = roads.map { it.name }
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                names
            )
            binding.spinnerRoad.adapter = adapter
        }

        // GPS button
        binding.btnGetLocation.setOnClickListener {
            checkAndGetLocation()
        }

        // Camera button
        binding.btnTakePhoto.setOnClickListener {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED
            ) {
                launchCamera()
            } else {
                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }

        // Submit
        binding.btnSubmitReport.setOnClickListener {
            submitReport()
        }

        // Observe submit result
        viewModel.submitResult.observe(viewLifecycleOwner) { result ->
            result ?: return@observe
            if (result) {
                Toast.makeText(requireContext(), "✓ Report submitted! Road health updated.", Toast.LENGTH_LONG).show()
                viewModel.resetSubmit()
                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Failed to submit. Try again.", Toast.LENGTH_SHORT).show()
                viewModel.resetSubmit()
            }
        }
    }

    private fun setupSeverityChips() {
        binding.chipGroupSeverity.check(binding.chipMinor.id)
    }

    private fun checkAndGetLocation() {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        if (ContextCompat.checkSelfPermission(requireContext(), fine) == PackageManager.PERMISSION_GRANTED) {
            getLocation()
        } else {
            locationPermissionLauncher.launch(arrayOf(fine, coarse))
        }
    }

    private fun getLocation() {
        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    capturedLat = location.latitude
                    capturedLng = location.longitude
                    binding.tvLocationStatus.text =
                        "✓ Location: %.5f, %.5f".format(capturedLat, capturedLng)
                } else {
                    Toast.makeText(requireContext(), "Could not get location. Enable GPS.", Toast.LENGTH_SHORT).show()
                }
            }
        } catch (e: SecurityException) {
            Toast.makeText(requireContext(), "Location permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    private fun launchCamera() {
        val photoFile = createPhotoFile()
        photoPath = photoFile.absolutePath
        photoUri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            photoFile
        )
        takePictureLauncher.launch(photoUri)
    }

    private fun createPhotoFile(): File {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = requireContext().getExternalFilesDir("photos")
        return File.createTempFile("DAMAGE_${timestamp}_", ".jpg", storageDir)
    }

    private fun getSeverity(): String {
        return when (binding.chipGroupSeverity.checkedChipId) {
            binding.chipModerate.id -> "Moderate"
            binding.chipSevere.id -> "Severe"
            else -> "Minor"
        }
    }

    private fun submitReport() {
        val selectedIdx = binding.spinnerRoad.selectedItemPosition
        if (roadList.isEmpty() || selectedIdx < 0) {
            Toast.makeText(requireContext(), "Please select a road", Toast.LENGTH_SHORT).show()
            return
        }
        val description = binding.etDescription.text.toString().trim()
        if (description.isEmpty()) {
            binding.etDescription.error = "Please describe the damage"
            return
        }
        if (capturedLat == 0.0 && capturedLng == 0.0) {
            Toast.makeText(requireContext(), "Please capture your GPS location first", Toast.LENGTH_SHORT).show()
            return
        }
        val road = roadList[selectedIdx]
        viewModel.submitReport(
            roadId = road.id,
            roadName = road.name,
            description = description,
            severity = getSeverity(),
            latitude = capturedLat,
            longitude = capturedLng,
            photoPath = photoPath
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
