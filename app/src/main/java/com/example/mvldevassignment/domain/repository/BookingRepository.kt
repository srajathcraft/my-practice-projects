package com.example.mvldevassignment.domain.repository

import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.domain.model.Location

interface BookingRepository {

    suspend fun createBook(
        a: Location,
        b: Location
    ): Book
}