package com.example.mvldevassignment.domain.model

data class CurrentMarker(
    val latitude: Double,
    val longitude: Double,
    val aqi: Int? = null
)
