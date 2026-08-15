package com.example.mvldevassignment.domain.repository

import com.example.mvldevassignment.domain.model.CurrentMarker

interface DeviceLocationProvider {
    suspend fun getCurrentLocation(): CurrentMarker
}