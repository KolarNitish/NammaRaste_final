package com.nammaraste.health.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.repository.RoadRepository
import kotlinx.coroutines.launch

class RoadDetailViewModel(private val repository: RoadRepository) : ViewModel() {

    private val _road = MutableLiveData<Road?>()
    val road: LiveData<Road?> = _road

    private var _reports: LiveData<List<DamageReport>>? = null
    fun getReports(roadId: Long): LiveData<List<DamageReport>> {
        if (_reports == null) {
            _reports = repository.getReportsForRoad(roadId)
        }
        return _reports!!
    }

    fun loadRoad(roadId: Long) {
        viewModelScope.launch {
            _road.value = repository.getRoadById(roadId)
        }
    }
}
