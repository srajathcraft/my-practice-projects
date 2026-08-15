package com.example.mvldevassignment.data.remote.booking

import retrofit2.http.Body
import retrofit2.http.POST

interface BookingApiService {

    @POST("books")
    suspend fun createBook(
        @Body request: CreateBookRequest
    ): BookResponse
}