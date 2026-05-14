package com.nammaraste.health.ui.dashboard

import androidx.lifecycle.ViewModel
import com.nammaraste.health.data.repository.RoadRepository

class DashboardViewModel(repository: RoadRepository) : ViewModel() {
    val totalRoads = repository.totalRoadCount
    val totalReports = repository.totalReportCount
    val greenCount = repository.greenCount
    val yellowCount = repository.yellowCount
    val redCount = repository.redCount
    val topGreenRoads = repository.topGreenRoads
    val recentReports = repository.recentReports
}
