package com.example.mvldevassignment.data.remote.geocoding

data class GeocodingResponse(
    val localityInfo: LocalityInfo
)

data class LocalityInfo(
    val administrative: List<Administrative>
)

data class Administrative(
    val order: Int,
    val name: String
)
