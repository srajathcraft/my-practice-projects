package com.example.mvldevassignment.data.repository

import android.annotation.SuppressLint
import com.example.mvldevassignment.domain.model.CurrentMarker
import com.example.mvldevassignment.domain.repository.DeviceLocationProvider
import com.google.android.gms.location.CurrentLocationRequest
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resumeWithException

class DeviceLocationProviderImpl @Inject constructor(
    private val fusedLocationClient: FusedLocationProviderClient
) : DeviceLocationProvider {

    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(): CurrentMarker =
        suspendCancellableCoroutine { continuation ->

            val cancellationTokenSource = CancellationTokenSource()

            val request = CurrentLocationRequest.Builder()
                .setPriority(Priority.PRIORITY_HIGH_ACCURACY)
                .build()

            fusedLocationClient
                .getCurrentLocation(
                    request,
                    cancellationTokenSource.token
                )
                .addOnSuccessListener { location ->

                    if (location != null) {
                        continuation.resume(
                            CurrentMarker(
                                latitude = location.latitude,
                                longitude = location.longitude
                            )
                        )
                    } else {

                        // Fallback to the most recent known location.
                        fusedLocationClient.lastLocation
                            .addOnSuccessListener { lastLocation ->

                                if (lastLocation != null) {
                                    continuation.resume(
                                        CurrentMarker(
                                            latitude = lastLocation.latitude,
                                            longitude = lastLocation.longitude
                                        )
                                    )
                                } else {
                                    continuation.resumeWithException(
                                        IllegalStateException(
                                            "Current location is unavailable"
                                        )
                                    )
                                }
                            }
                            .addOnFailureListener { exception ->
                                continuation.resumeWithException(exception)
                            }
                    }
                }
                .addOnFailureListener { exception ->
                    continuation.resumeWithException(exception)
                }

            continuation.invokeOnCancellation {
                cancellationTokenSource.cancel()
            }
        }
}