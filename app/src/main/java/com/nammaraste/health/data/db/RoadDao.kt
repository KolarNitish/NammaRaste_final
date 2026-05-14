package com.nammaraste.health.data.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammaraste.health.data.model.Road

@Dao
interface RoadDao {

    @Query("SELECT * FROM roads ORDER BY name ASC")
    fun getAllRoads(): LiveData<List<Road>>

    @Query("SELECT * FROM roads WHERE name LIKE :query OR taluka LIKE :query ORDER BY name ASC")
    fun searchRoads(query: String): LiveData<List<Road>>

    @Query("SELECT * FROM roads WHERE id = :roadId")
    suspend fun getRoadById(roadId: Long): Road?

    @Query("SELECT * FROM roads WHERE healthStatus = 'GREEN' LIMIT 3")
    fun getTopGreenRoads(): LiveData<List<Road>>

    @Query("SELECT COUNT(*) FROM roads")
    fun getTotalRoadCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM roads WHERE healthStatus = 'GREEN'")
    fun getGreenCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM roads WHERE healthStatus = 'YELLOW'")
    fun getYellowCount(): LiveData<Int>

    @Query("SELECT COUNT(*) FROM roads WHERE healthStatus = 'RED'")
    fun getRedCount(): LiveData<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoad(road: Road): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRoads(roads: List<Road>)

    @Update
    suspend fun updateRoad(road: Road)

    @Query("UPDATE roads SET healthStatus = :status WHERE id = :roadId")
    suspend fun updateHealthStatus(roadId: Long, status: String)
}
