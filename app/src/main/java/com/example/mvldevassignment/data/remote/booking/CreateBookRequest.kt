package com.example.mvldevassignment.data.remote.booking

data class CreateBookRequest(
    val a: LocationRequest,
    val b: LocationRequest
)

data class LocationRequest(
    val latitude: Double,
    val longitude: Double,
    val aqi: Int,
    val name: String,
    val nickname: String? = null
)
