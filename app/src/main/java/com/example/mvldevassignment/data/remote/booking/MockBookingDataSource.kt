package com.example.mvldevassignment.data.remote.booking

import javax.inject.Inject

class MockBookingDataSource @Inject constructor() {

    fun createBook(request: CreateBookRequest): BookResponse {
        return BookResponse(
            a = LocationResponse(
                latitude = request.a.latitude,
                longitude = request.a.longitude,
                aqi = request.a.aqi,
                name = request.a.name,
                nickname = request.a.nickname
            ),
            b = LocationResponse(
                latitude = request.b.latitude,
                longitude = request.b.longitude,
                aqi = request.b.aqi,
                name = request.b.name,
                nickname = request.b.nickname
            ),
            price = (50..750).random().toDouble()
        )
    }
}