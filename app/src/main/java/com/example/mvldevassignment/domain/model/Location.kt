package com.example.mvldevassignment.domain.model

data class Location(
    val latitude: Double,
    val longitude: Double,
    val aqi: Int,
    val name: String,
    val nickname: String? = null
)