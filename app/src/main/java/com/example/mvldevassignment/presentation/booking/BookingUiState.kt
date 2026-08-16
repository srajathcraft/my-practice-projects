package com.example.mvldevassignment.presentation.booking

import com.example.mvldevassignment.domain.model.Book

data class BookingUiState(
    val book: Book? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)