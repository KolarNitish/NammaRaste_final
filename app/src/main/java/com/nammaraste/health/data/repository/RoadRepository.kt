package com.nammaraste.health.data.repository

import androidx.lifecycle.LiveData
import com.nammaraste.health.data.db.DamageReportDao
import com.nammaraste.health.data.db.RoadDao
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road

class RoadRepository(
    private val roadDao: RoadDao,
    private val reportDao: DamageReportDao
) {

    // ── Roads ────────────────────────────────────────────────────────────────
    val allRoads: LiveData<List<Road>> = roadDao.getAllRoads()
    val totalRoadCount: LiveData<Int> = roadDao.getTotalRoadCount()
    val greenCount: LiveData<Int> = roadDao.getGreenCount()
    val yellowCount: LiveData<Int> = roadDao.getYellowCount()
    val redCount: LiveData<Int> = roadDao.getRedCount()
    val topGreenRoads: LiveData<List<Road>> = roadDao.getTopGreenRoads()

    fun searchRoads(query: String): LiveData<List<Road>> =
        roadDao.searchRoads("%$query%")

    suspend fun getRoadById(id: Long): Road? = roadDao.getRoadById(id)

    // ── Reports ──────────────────────────────────────────────────────────────
    val recentReports: LiveData<List<DamageReport>> = reportDao.getRecentReports()
    val totalReportCount: LiveData<Int> = reportDao.getTotalReportCount()

    fun getReportsForRoad(roadId: Long): LiveData<List<DamageReport>> =
        reportDao.getReportsForRoad(roadId)

    /**
     * Insert a damage report and then recalculate the road's health status
     * based on total reports within ~1 km (SC-02).
     * GREEN = 0-1 | YELLOW = 2-4 | RED = 5+
     */
    suspend fun submitReport(report: DamageReport) {
        reportDao.insertReport(report)
        recalculateHealth(report.roadId, report.latitude, report.longitude)
    }

    private suspend fun recalculateHealth(roadId: Long, lat: Double, lng: Double) {
        val count = reportDao.countReportsNear(roadId, lat, lng)
        val newStatus = when {
            count <= 1 -> "GREEN"
            count <= 4 -> "YELLOW"
            else -> "RED"
        }
        roadDao.updateHealthStatus(roadId, newStatus)
    }
}
