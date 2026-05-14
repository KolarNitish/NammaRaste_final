package com.nammaraste.health.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "damage_reports",
    foreignKeys = [ForeignKey(
        entity = Road::class,
        parentColumns = ["id"],
        childColumns = ["roadId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("roadId")]
)
data class DamageReport(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val roadId: Long,
    val roadName: String,
    val description: String,
    // Minor / Moderate / Severe
    val severity: String,
    val latitude: Double,
    val longitude: Double,
    val photoPath: String = "",
    val timestampMillis: Long = System.currentTimeMillis(),
    // Pending / In-Progress / Resolved
    val status: String = "Pending"
)
