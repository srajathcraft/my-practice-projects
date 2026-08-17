package com.example.mvldevassignment.data.repository

import com.example.mvldevassignment.data.remote.booking.BookResponse
import com.example.mvldevassignment.data.remote.booking.CreateBookRequest
import com.example.mvldevassignment.data.remote.booking.LocationRequest
import com.example.mvldevassignment.data.remote.booking.MockBookingDataSource
import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.domain.model.Location
import com.example.mvldevassignment.domain.repository.BookingRepository
import javax.inject.Inject

class BookingRepositoryImpl @Inject constructor(
    private val dataSource: MockBookingDataSource
) : BookingRepository {
    override suspend fun createBook(
        a: Location,
        b: Location
    ): Book {
        val request = CreateBookRequest(
            a = a.toRequest(),
            b = b.toRequest()
        )

        return dataSource.createBook(request).toDomain()
    }

    private fun Location.toRequest() = LocationRequest(
        latitude = latitude,
        longitude = longitude,
        aqi = aqi,
        name = name,
        nickname = nickname
    )

    private fun BookResponse.toDomain() = Book(
        a = Location(
            latitude = a.latitude,
            longitude = a.longitude,
            aqi = a.aqi,
            name = a.name,
            nickname = a.nickname
        ),
        b = Location(
            latitude = b.latitude,
            longitude = b.longitude,
            aqi = b.aqi,
            name = b.name,
            nickname = b.nickname
        ),
        price = price
    )
}