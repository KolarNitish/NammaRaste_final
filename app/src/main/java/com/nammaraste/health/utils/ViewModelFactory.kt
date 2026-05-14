package com.nammaraste.health.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nammaraste.health.data.repository.RoadRepository
import com.nammaraste.health.ui.dashboard.DashboardViewModel
import com.nammaraste.health.ui.detail.RoadDetailViewModel
import com.nammaraste.health.ui.directory.DirectoryViewModel
import com.nammaraste.health.ui.map.MapViewModel
import com.nammaraste.health.ui.report.ReportViewModel

class ViewModelFactory(private val repository: RoadRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(DashboardViewModel::class.java) ->
                DashboardViewModel(repository) as T
            modelClass.isAssignableFrom(DirectoryViewModel::class.java) ->
                DirectoryViewModel(repository) as T
            modelClass.isAssignableFrom(ReportViewModel::class.java) ->
                ReportViewModel(repository) as T
            modelClass.isAssignableFrom(MapViewModel::class.java) ->
                MapViewModel(repository) as T
            modelClass.isAssignableFrom(RoadDetailViewModel::class.java) ->
                RoadDetailViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        }
    }
}
