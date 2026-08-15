package com.example.mvldevassignment.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mvldevassignment.presentation.location.LocationDetailsScreen
import com.example.mvldevassignment.presentation.location.LocationScreen
import com.example.mvldevassignment.presentation.location.LocationViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val locationViewModel: LocationViewModel = hiltViewModel()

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
                onBookClick = {
                    navController.navigate(
                        AppRoute.BookingSummary
                    )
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

            // Screen 3 will be implemented later.
        }

        composable<AppRoute.History> {

            // Screen 4 will be implemented later.
        }
    }
}