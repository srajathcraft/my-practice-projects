package com.example.mvldevassignment.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {

    @Serializable
    data object LocationScreenData : AppRoute

    @Serializable
    data class LocationDetails(
        val slot: LocationSlot
    ) : AppRoute

    @Serializable
    data object BookingSummary : AppRoute

    @Serializable
    data object History : AppRoute
}

@Serializable
enum class LocationSlot {
    A,
    B
}