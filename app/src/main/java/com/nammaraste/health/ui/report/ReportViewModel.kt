package com.nammaraste.health.ui.report

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.repository.RoadRepository
import kotlinx.coroutines.launch

class ReportViewModel(private val repository: RoadRepository) : ViewModel() {

    val allRoads: LiveData<List<Road>> = repository.allRoads

    private val _submitResult = MutableLiveData<Boolean?>()
    val submitResult: LiveData<Boolean?> = _submitResult

    fun submitReport(
        roadId: Long,
        roadName: String,
        description: String,
        severity: String,
        latitude: Double,
        longitude: Double,
        photoPath: String
    ) {
        viewModelScope.launch {
            try {
                val report = DamageReport(
                    roadId = roadId,
                    roadName = roadName,
                    description = description,
                    severity = severity,
                    latitude = latitude,
                    longitude = longitude,
                    photoPath = photoPath,
                    timestampMillis = System.currentTimeMillis()
                )
                repository.submitReport(report)
                _submitResult.value = true
            } catch (e: Exception) {
                _submitResult.value = false
            }
        }
    }

    fun resetSubmit() {
        _submitResult.value = null
    }
}
