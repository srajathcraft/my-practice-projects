package com.example.mvldevassignment.presentation.location

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mvldevassignment.R
import com.example.mvldevassignment.domain.model.Location
import com.example.mvldevassignment.navigation.LocationSlot
import com.example.mvldevassignment.presentation.booking.LocationLetter

@Composable
fun LocationScreen(
    viewModel: LocationViewModel = hiltViewModel(),
    onLocationClick: (LocationSlot) -> Unit,
    onBookClick: (Location, Location) -> Unit
) {
    val context = LocalContext.current

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.error) {
        uiState.error?.let { message ->
            Toast.makeText(
                context,
                message,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val cameraPositionState = rememberCameraPositionState()

    var initialCameraSet by remember {
        mutableStateOf(false)
    }

    var hasLocationPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->

        hasLocationPermission =
            permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                    permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (hasLocationPermission) {
            viewModel.getInitialLocation()
        }
    }

    // Requests permission and gets the initial device location.
    LaunchedEffect(Unit) {
        if (hasLocationPermission) {
            viewModel.getInitialLocation()
        } else {
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // Moves the map to the current marker location.
    LaunchedEffect(
        uiState.currentMarker?.latitude,
        uiState.currentMarker?.longitude
    ) {
        val marker = uiState.currentMarker ?: return@LaunchedEffect

        if (!initialCameraSet) {
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(
                        marker.latitude,
                        marker.longitude
                    ),
                    15f
                )
            )

            initialCameraSet = true
        }
    }

    // Detects when the map camera stops moving.
    LaunchedEffect(
        cameraPositionState.isMoving
    ) {
        if (!cameraPositionState.isMoving &&
            initialCameraSet
        ) {
            val target = cameraPositionState.position.target

            viewModel.onCameraIdle(
                latitude = target.latitude,
                longitude = target.longitude
            )
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // ---------------------------------------------------------
        // GOOGLE MAP
        // ---------------------------------------------------------

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {

            // ---------------------------------------------------------
            // AQI HEADER
            // ---------------------------------------------------------

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(Color.White)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = stringResource(R.string.aqi)
                    )

                    Text(
                        text = uiState.currentMarker?.aqi?.toString() ?: "0",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // ---------------------------------------------------------
            // GOOGLE MAP
            // ---------------------------------------------------------

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {

                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(
                        isMyLocationEnabled = hasLocationPermission
                    )
                )

                // FIXED CENTER MAP PIN
                Canvas(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(32.dp)
                ) {
                    val center = Offset(
                        x = size.width / 2f,
                        y = size.height / 2f - 4.dp.toPx()
                    )

                    // Pointer / stem
                    drawLine(
                        color = Color.Black,
                        start = Offset(
                            x = center.x,
                            y = center.y + 7.dp.toPx()
                        ),
                        end = Offset(
                            x = center.x,
                            y = center.y + 15.dp.toPx()
                        ),
                        strokeWidth = 3.dp.toPx()
                    )

                    // Outer black circle
                    drawCircle(
                        color = Color.Black,
                        radius = 8.dp.toPx(),
                        center = center
                    )

                    // Inner white circle
                    drawCircle(
                        color = Color.White,
                        radius = 3.dp.toPx(),
                        center = center
                    )
                }
            }

            // ---------------------------------------------------------
            // BOTTOM CONTROLS
            // ---------------------------------------------------------

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 8.dp,
                        end = 16.dp,
                        top = 8.dp,
                        bottom = 16.dp
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    LocationLabel(
                        label = LocationLetter.A,
                        locationName = uiState.locationA?.nickname
                            ?.takeIf { it.isNotBlank() }
                            ?: uiState.locationA?.name,
                        onClick = {
                            onLocationClick(LocationSlot.A)
                        },
                        isClickable = uiState.locationA != null
                    )

                    LocationLabel(
                        label = LocationLetter.B,
                        locationName = uiState.locationB?.nickname
                            ?.takeIf { it.isNotBlank() }
                            ?: uiState.locationB?.name,
                        onClick = {
                            onLocationClick(LocationSlot.B)
                        },
                        isClickable = uiState.locationB != null

                    )
                }

                Button(
                    onClick = {
                        val a = uiState.locationA
                        val b = uiState.locationB
                        if (a != null && b != null) {
                            onBookClick(a, b)
                        } else {
                            viewModel.onSetLocationClicked()
                        }
                    },
                    modifier = Modifier
                        .size(
                            width = 88.dp,
                            height = 104.dp
                        ),
                    shape = RoundedCornerShape(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFC107),
                        contentColor = Color.Black
                    )
                ) {
                    Text(
                        text = when {
                            uiState.locationA == null -> stringResource(R.string.location_a)
                            uiState.locationB == null -> stringResource(R.string.location_b)
                            else -> stringResource(R.string.book)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun LocationLabel(
    label: String,
    locationName: String?,
    onClick: () -> Unit,
    isClickable: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(
                color = Color(0xFFF1F3F4),
                shape = RoundedCornerShape(4.dp)
            )
            .padding(
                horizontal = 12.dp
            )
            .then(
                if (isClickable) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = locationName ?: label,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
    }
}