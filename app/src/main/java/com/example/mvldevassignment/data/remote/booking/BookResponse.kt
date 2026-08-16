package com.example.mvldevassignment.data.remote.booking

data class BookResponse(
    val a: LocationResponse,
    val b: LocationResponse,
    val price: Double
)

data class LocationResponse(
    val latitude: Double,
    val longitude: Double,
    val aqi: Int,
    val name: String,
    val nickname: String? = null
)