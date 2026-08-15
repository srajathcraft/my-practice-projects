package com.example.mvldevassignment.domain.usecase

import com.example.mvldevassignment.domain.repository.LocationRepository
import javax.inject.Inject

class GetAqiUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {

    suspend operator fun invoke(
        latitude: Double,
        longitude: Double
    ): Int {
        return locationRepository.getAqi(
            latitude = latitude,
            longitude = longitude
        )
    }
}