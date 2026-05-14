package com.nammaraste.health.data.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammaraste.health.data.model.DamageReport

@Dao
interface DamageReportDao {

    @Query("SELECT * FROM damage_reports ORDER BY timestampMillis DESC LIMIT 10")
    fun getRecentReports(): LiveData<List<DamageReport>>

    @Query("SELECT * FROM damage_reports WHERE roadId = :roadId ORDER BY timestampMillis DESC")
    fun getReportsForRoad(roadId: Long): LiveData<List<DamageReport>>

    @Query("SELECT COUNT(*) FROM damage_reports")
    fun getTotalReportCount(): LiveData<Int>

    /**
     * Count reports within ~1 km radius using lat/lng delta of 0.009 degrees.
     * Used for road health recalculation per SC-02.
     */
    @Query("""
        SELECT COUNT(*) FROM damage_reports
        WHERE ABS(latitude - :lat) <= 0.009
        AND ABS(longitude - :lng) <= 0.009
        AND roadId = :roadId
    """)
    suspend fun countReportsNear(roadId: Long, lat: Double, lng: Double): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: DamageReport): Long

    @Query("SELECT * FROM damage_reports WHERE id = :id")
    suspend fun getReportById(id: Long): DamageReport?

    @Query("SELECT COUNT(*) FROM damage_reports WHERE roadId = :roadId")
    suspend fun countAllReportsForRoad(roadId: Long): Int
}
