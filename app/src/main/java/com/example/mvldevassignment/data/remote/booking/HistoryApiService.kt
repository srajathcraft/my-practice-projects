package com.example.mvldevassignment.data.remote.booking

import retrofit2.http.GET
import retrofit2.http.Query

interface HistoryApiService {

    @GET("books")
    suspend fun getHistory(
        @Query("year") year: Int,
        @Query("month") month: Int
    ): List<BookResponse>
}