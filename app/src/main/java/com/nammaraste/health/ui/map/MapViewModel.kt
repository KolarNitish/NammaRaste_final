package com.nammaraste.health.ui.map

import androidx.lifecycle.ViewModel
import com.nammaraste.health.data.repository.RoadRepository

class MapViewModel(repository: RoadRepository) : ViewModel() {
    val allRoads = repository.allRoads
}
