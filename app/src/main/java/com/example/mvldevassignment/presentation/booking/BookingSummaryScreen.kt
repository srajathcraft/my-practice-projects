package com.example.mvldevassignment.presentation.booking

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BookingSummaryScreen(
    viewModel: BookingViewModel,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {

    BackHandler {
        onBack()
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val book = uiState.book ?: // Nothing to display until booking succeeds.
    return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 32.dp,
                bottom = 16.dp
            )
    ) {
        IconButton(
            onClick = onBack
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back"
            )
        }

        Text(
            text = "Booking Summary"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "A"
        )

        Text(
            text = book.a.name
        )

        Text(
            text = "AQI: ${book.a.aqi}"
        )
        book.a.nickname?.takeIf { it.isNotBlank() }?.let { nickname ->
            Text(
                text = "Nickname: $nickname"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "B"
        )

        Text(
            text = book.b.name
        )

        Text(
            text = "AQI: ${book.b.aqi}"
        )
        book.b.nickname?.takeIf { it.isNotBlank() }?.let { nickname ->
            Text(
                text = "Nickname: $nickname"
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "Price: ${book.price}"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.Black
            )
        ) {
            Text("Continue")
        }
    }
}


