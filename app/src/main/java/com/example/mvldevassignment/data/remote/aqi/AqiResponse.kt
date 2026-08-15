package com.example.mvldevassignment.data.remote.aqi

data class AqiResponse(
    val status: String,
    val data: AqiData
)

data class AqiData(
    val aqi: Int
)
