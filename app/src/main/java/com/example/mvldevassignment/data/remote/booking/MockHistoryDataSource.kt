package com.example.mvldevassignment.data.remote.booking

import javax.inject.Inject

class MockHistoryDataSource @Inject constructor() {

    private val locationNames = listOf(
        "Bangalore West Andrahalli",
        "Bangalore North Yelahanka",
        "Bangalore Centre Majestic",
        "Bangalore East Whitefield",
        "Bangalore Rural Nelamangala",
        "Bangalore South JP Nagar",
        "Bangalore South Electronic City",
        "Bangalore North Hebbal",
        "Bangalore West T.Dasarahalli",
        "Bangalore South Shivajinagar"
    )

    fun getHistory(
        year: Int,
        month: Int
    ): List<BookResponse> {
        return (1..50).map { index ->

            BookResponse(
                a = LocationResponse(
                    latitude = 36.564 + (index * 0.001),
                    longitude = 127.001 + (index * 0.001),
                    aqi = 30 + index,
                    name = locationNames[(index - 1) % locationNames.size]
                ),
                b = LocationResponse(
                    latitude = 36.567 + (index * 0.001),
                    longitude = 127.002 + (index * 0.001),
                    aqi = 40 + index,
                    name = locationNames[index % locationNames.size]
                ),
                price = (50..750).random().toDouble()
            )
        }
    }
}