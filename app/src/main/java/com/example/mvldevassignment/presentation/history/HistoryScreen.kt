package com.example.mvldevassignment.presentation.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.util.Locale

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val totalCount = uiState.books.size
    val totalPrice = uiState.books.sumOf { it.price }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 12.dp)
    ) {

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        // ---------------------------------------------------------
        // SUMMARY SECTION
        // ---------------------------------------------------------

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(95.dp)
                .padding(
                    horizontal = 18.dp,
                    vertical = 18.dp
                ),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // -----------------------------------------------------
            // TOTAL COUNT
            // -----------------------------------------------------

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Total Count",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF555555)
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = totalCount.toString(),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111111)
                )
            }

            // -----------------------------------------------------
            // TOTAL PRICE
            // -----------------------------------------------------

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Total Price",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF555555)
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = formatPrice(totalPrice),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF111111)
                )
            }
        }

        // ---------------------------------------------------------
        // SUMMARY / HISTORY SEPARATOR
        // ---------------------------------------------------------

        HorizontalDivider(
            thickness = 3.dp,
            color = Color(0xFFE0E0E0)
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // ---------------------------------------------------------
        // HISTORY LIST
        // ---------------------------------------------------------

        when {

            uiState.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 32.dp)
                )
            }

            uiState.error != null -> {
                Text(
                    text = uiState.error ?: "Something went wrong",
                    modifier = Modifier.padding(top = 16.dp),
                    fontSize = 17.sp,
                    color = Color(0xFF333333)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {

                    items(
                        items = uiState.books
                    ) { book ->

                        // -------------------------------------------------
                        // ONE COMPLETE TRIP
                        // -------------------------------------------------

                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            // Location A
                            HistoryLocationRow(
                                label = "A",
                                name = book.a.name
                            )

                            // Location B
                            HistoryLocationRow(
                                label = "B",
                                name = book.b.name
                            )

                            // Divider between trips
                            HorizontalDivider(
                                thickness = 1.dp,
                                color = Color(0xFFDADADA)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HistoryLocationRow(
    label: String,
    name: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            modifier = Modifier.width(28.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222)
        )

        Text(
            text = name,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF222222)
        )
    }
}

private fun formatPrice(price: Double): String {
    return if (price % 1.0 == 0.0) {
        String.format(
            Locale.US,
            "%,.0f",
            price
        )
    } else {
        String.format(
            Locale.US,
            "%,.2f",
            price
        )
    }
}

