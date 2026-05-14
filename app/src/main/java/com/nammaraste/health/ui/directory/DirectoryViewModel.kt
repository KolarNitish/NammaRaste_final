package com.nammaraste.health.ui.directory

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.data.repository.RoadRepository

class DirectoryViewModel(private val repository: RoadRepository) : ViewModel() {

    private val _searchQuery = MutableLiveData("")

    val roads: LiveData<List<Road>> = _searchQuery.switchMap { query ->
        if (query.isBlank()) repository.allRoads
        else repository.searchRoads(query)
    }

    fun setQuery(query: String) {
        _searchQuery.value = query
    }
}
