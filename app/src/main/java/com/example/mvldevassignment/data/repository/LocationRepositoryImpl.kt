package com.example.mvldevassignment.data.repository

import com.example.mvldevassignment.data.remote.aqi.AqiApi
import com.example.mvldevassignment.data.remote.geocoding.GeocodingApiService
import com.example.mvldevassignment.data.remote.geocoding.GeocodingResponse
import com.example.mvldevassignment.di.AqiToken
import com.example.mvldevassignment.di.GeocodingApiKey
import com.example.mvldevassignment.domain.repository.LocationRepository
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    private val aqiApi: AqiApi,
    private val geocodingApi: GeocodingApiService,
    @AqiToken private val aqiToken: String,
    @GeocodingApiKey private val geocodingApiKey: String
) : LocationRepository {

    override suspend fun getAddress(
        latitude: Double,
        longitude: Double
    ): String {
        return geocodingApi.getAddress(
            latitude = latitude,
            longitude = longitude,
            apiKey = geocodingApiKey
        ).toAddressName()
    }

    override suspend fun getAqi(
        latitude: Double,
        longitude: Double
    ): Int {
        return aqiApi.getAqi(
            latitude = latitude,
            longitude = longitude,
            token = aqiToken
        ).data.aqi
    }

    private fun GeocodingResponse.toAddressName(): String {
        return localityInfo.administrative
            .sortedByDescending { it.order }
            .take(2)
            .sortedBy { it.order }
            .joinToString(", ") { it.name }
    }
}