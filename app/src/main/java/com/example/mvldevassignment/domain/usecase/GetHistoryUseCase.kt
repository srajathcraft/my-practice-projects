package com.example.mvldevassignment.domain.usecase

import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.domain.repository.HistoryRepository
import java.util.Calendar
import javax.inject.Inject

class GetHistoryUseCase @Inject constructor(
    private val repository: HistoryRepository
) {

    suspend operator fun invoke(): List<Book> {
        val calendar = Calendar.getInstance()

        return repository.getHistory(
            year = calendar.get(Calendar.YEAR),
            month = calendar.get(Calendar.MONTH) + 1
        )
    }
}