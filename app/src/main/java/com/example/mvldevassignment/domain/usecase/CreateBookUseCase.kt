package com.example.mvldevassignment.domain.usecase

import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.domain.model.Location
import com.example.mvldevassignment.domain.repository.BookingRepository
import javax.inject.Inject

class CreateBookUseCase @Inject constructor(
    private val bookingRepository: BookingRepository
) {

    suspend operator fun invoke(
        a: Location,
        b: Location
    ): Book {
        return bookingRepository.createBook(a, b)
    }
}