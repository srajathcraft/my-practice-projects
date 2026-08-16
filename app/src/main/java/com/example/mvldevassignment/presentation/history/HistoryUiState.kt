package com.example.mvldevassignment.presentation.history

import com.example.mvldevassignment.domain.model.Book

data class HistoryUiState(
    val books: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
