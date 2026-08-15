package com.example.mvldevassignment.data.remote.geocoding

import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApiService {

    @GET("data/reverse-geocode")
    suspend fun getAddress(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("localityLanguage") language: String = "en",
        @Query("key") apiKey: String
    ): GeocodingResponse
}