package com.example.mvldevassignment.domain.usecase

import com.example.mvldevassignment.domain.model.Location
import com.example.mvldevassignment.domain.repository.LocationRepository
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {

    suspend operator fun invoke(
        latitude: Double,
        longitude: Double,
        aqi: Int
    ): Location {

        val address = locationRepository.getAddress(
            latitude = latitude,
            longitude = longitude
        )

        return Location(
            latitude = latitude,
            longitude = longitude,
            aqi = aqi,
            name = address
        )
    }
}