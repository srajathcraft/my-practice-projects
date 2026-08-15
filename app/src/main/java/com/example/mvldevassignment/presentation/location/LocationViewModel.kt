package com.example.mvldevassignment.presentation.location

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvldevassignment.domain.model.CurrentMarker
import com.example.mvldevassignment.domain.repository.DeviceLocationProvider
import com.example.mvldevassignment.domain.usecase.GetAqiUseCase
import com.example.mvldevassignment.domain.usecase.GetLocationUseCase
import com.example.mvldevassignment.navigation.LocationSlot
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocationViewModel @Inject constructor(
    private val getAqiUseCase: GetAqiUseCase,
    private val getLocationUseCase: GetLocationUseCase,
    private val deviceLocationProvider: DeviceLocationProvider
) : ViewModel() {

    private val _uiState = MutableStateFlow(LocationUiState())
    val uiState: StateFlow<LocationUiState> = _uiState.asStateFlow()

    fun onCameraIdle(
        latitude: Double,
        longitude: Double
    ) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    currentMarker = CurrentMarker(
                        latitude = latitude,
                        longitude = longitude
                    ),
                    isLoadingAqi = true,
                    error = null
                )
            }

            runCatching {
                getAqiUseCase(
                    latitude,
                    longitude
                )
            }.onSuccess { aqi ->
                _uiState.update {
                    it.copy(
                        currentMarker = it.currentMarker?.copy(
                            aqi = aqi
                        ),
                        isLoadingAqi = false
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isLoadingAqi = false,
                        error = throwable.message
                    )
                }
            }
        }
    }

    fun onSetLocationClicked() {
        val state = _uiState.value
        val marker = state.currentMarker ?: return
        val aqi = marker.aqi ?: return

        if (state.isSavingLocation || state.locationB != null) return

        _uiState.update {
            it.copy(
                isSavingLocation = true,
                error = null
            )
        }

        viewModelScope.launch {
            runCatching {
                getLocationUseCase(
                    latitude = marker.latitude,
                    longitude = marker.longitude,
                    aqi = aqi
                )
            }.onSuccess { location ->
                _uiState.update { currentState ->
                    if (currentState.locationA == null) {
                        currentState.copy(
                            locationA = location,
                            isSavingLocation = false
                        )
                    } else {
                        currentState.copy(
                            locationB = location,
                            isSavingLocation = false
                        )
                    }
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        isSavingLocation = false,
                        error = throwable.message
                    )
                }
            }
        }
    }

    fun updateNickname(
        slot: LocationSlot,
        nickname: String
    ) {
        _uiState.update { state ->
            when (slot) {
                LocationSlot.A -> {
                    state.copy(
                        locationA = state.locationA?.copy(
                            nickname = nickname.trim().takeIf { it.isNotEmpty() }
                        )
                    )
                }

                LocationSlot.B -> {
                    state.copy(
                        locationB = state.locationB?.copy(
                            nickname = nickname.trim().takeIf { it.isNotEmpty() }
                        )
                    )
                }
            }
        }
    }

    fun getInitialLocation() {
        viewModelScope.launch {
            runCatching {
                deviceLocationProvider.getCurrentLocation()
            }.onSuccess { marker ->
                _uiState.update {
                    it.copy(
                        currentMarker = marker
                    )
                }
            }.onFailure { throwable ->
                _uiState.update {
                    it.copy(
                        error = throwable.message
                    )
                }
            }
        }
    }
}