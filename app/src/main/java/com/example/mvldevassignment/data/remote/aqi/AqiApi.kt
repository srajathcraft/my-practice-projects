package com.example.mvldevassignment.data.remote.aqi

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AqiApi {

    @GET("feed/geo:{latitude};{longitude}/")
    suspend fun getAqi(
        @Path("latitude") latitude: Double,
        @Path("longitude") longitude: Double,
        @Query("token") token: String
    ): AqiResponse
}