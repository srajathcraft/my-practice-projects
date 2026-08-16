package com.example.mvldevassignment.data.repository


import com.example.mvldevassignment.data.remote.booking.BookResponse
import com.example.mvldevassignment.data.remote.booking.MockHistoryDataSource
import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.domain.model.Location
import com.example.mvldevassignment.domain.repository.HistoryRepository
import javax.inject.Inject

class HistoryRepositoryImpl @Inject constructor(
    private val dataSource: MockHistoryDataSource
) : HistoryRepository {

    override suspend fun getHistory(
        year: Int,
        month: Int
    ): List<Book> {
        return dataSource
            .getHistory(year, month)
            .map { it.toDomain() }
    }

    private fun BookResponse.toDomain() = Book(
        a = Location(
            latitude = a.latitude,
            longitude = a.longitude,
            aqi = a.aqi,
            name = a.name
        ),
        b = Location(
            latitude = b.latitude,
            longitude = b.longitude,
            aqi = b.aqi,
            name = b.name
        ),
        price = price
    )
}