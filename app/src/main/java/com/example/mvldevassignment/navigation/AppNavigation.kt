package com.example.mvldevassignment.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mvldevassignment.presentation.booking.BookingSummaryScreen
import com.example.mvldevassignment.presentation.booking.BookingViewModel
import com.example.mvldevassignment.presentation.history.HistoryScreen
import com.example.mvldevassignment.presentation.location.LocationDetailsScreen
import com.example.mvldevassignment.presentation.location.LocationScreen
import com.example.mvldevassignment.presentation.location.LocationViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val locationViewModel: LocationViewModel = hiltViewModel()
    val bookingViewModel: BookingViewModel = hiltViewModel()
    val bookingUiState by bookingViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(bookingUiState.book) {
        if (bookingUiState.book != null) {
            navController.navigate(AppRoute.BookingSummary)
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppRoute.LocationScreenData
    ) {

        composable<AppRoute.LocationScreenData> {

            LocationScreen(
                viewModel = locationViewModel,
                onLocationClick = { slot ->
                    navController.navigate(
                        AppRoute.LocationDetails(slot)
                    )
                },
                onBookClick = { a, b ->
                    bookingViewModel.createBooking(a, b)
                }
            )
        }

        composable<AppRoute.LocationDetails> { backStackEntry ->

            val route = backStackEntry.toRoute<AppRoute.LocationDetails>()

            LocationDetailsScreen(
                slot = route.slot,
                viewModel = locationViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AppRoute.BookingSummary> {

            BookingSummaryScreen(
                viewModel = bookingViewModel,
                onBack = {
                    bookingViewModel.clearBooking()
                    navController.popBackStack()
                },
                onContinue = {
                    navController.navigate(AppRoute.History)
                }
            )
        }

        composable<AppRoute.History> {
            HistoryScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}