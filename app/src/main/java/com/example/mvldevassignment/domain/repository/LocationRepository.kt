package com.example.mvldevassignment.domain.repository

import com.example.mvldevassignment.domain.model.Location

interface LocationRepository {

    suspend fun getAqi(
        latitude: Double,
        longitude: Double
    ): Int

    suspend fun getAddress(
        latitude: Double,
        longitude: Double
    ): String
}