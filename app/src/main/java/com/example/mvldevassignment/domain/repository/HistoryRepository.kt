package com.example.mvldevassignment.domain.repository

import com.example.mvldevassignment.domain.model.Book

interface HistoryRepository {

    suspend fun getHistory(
        year: Int,
        month: Int
    ): List<Book>
}