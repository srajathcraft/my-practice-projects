package com.example.mvldevassignment.presentation.location

import com.example.mvldevassignment.domain.model.CurrentMarker
import com.example.mvldevassignment.domain.model.Location

data class LocationUiState(
    val currentMarker: CurrentMarker? = null,
    val locationA: Location? = null,
    val locationB: Location? = null,
    val isLoadingAqi: Boolean = false,
    val isSavingLocation: Boolean = false,
    val error: String? = null
)