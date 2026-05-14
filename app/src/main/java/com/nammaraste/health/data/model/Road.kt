package com.nammaraste.health.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "roads")
data class Road(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val taluka: String,
    val district: String,
    val lengthKm: Double,
    val contractorName: String,
    val contractorPhone: String,
    val warrantyYears: Int,
    val constructionYear: Int,
    val startLat: Double,
    val startLng: Double,
    val endLat: Double,
    val endLng: Double,
    // GREEN = 0-1 reports, YELLOW = 2-4 reports, RED = 5+ reports
    val healthStatus: String = "GREEN"  // GREEN / YELLOW / RED
)
