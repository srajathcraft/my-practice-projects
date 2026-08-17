package com.example.mvldevassignment.presentation.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvldevassignment.R
import com.example.mvldevassignment.domain.model.Book
import com.example.mvldevassignment.presentation.booking.BookingColors
import com.example.mvldevassignment.presentation.booking.LocationLetter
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
            .padding(
                horizontal = HistoryDimensions.ScreenHorizontalPadding
            )
    ) {

        Spacer(
            modifier = Modifier.height(
                HistoryDimensions.TopSpacing
            )
        )

        SummarySection(
            totalCount = totalCount,
            totalPrice = totalPrice
        )

        HorizontalDivider(
            thickness = HistoryDimensions.SummaryDividerThickness,
            color = BookingColors.Divider
        )

        Spacer(
            modifier = Modifier.height(
                HistoryDimensions.SummaryToListSpacing
            )
        )

        HistoryContent(
            uiState = uiState
        )
    }
}

@Composable
private fun SummarySection(
    totalCount: Int,
    totalPrice: Double
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(HistoryDimensions.SummaryHeight)
            .padding(
                horizontal = HistoryDimensions.SummaryHorizontalPadding,
                vertical = HistoryDimensions.SummaryVerticalPadding
            ),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        SummaryItem(
            label = stringResource(R.string.total_count),
            value = totalCount.toString()
        )

        SummaryItem(
            label = stringResource(R.string.total_price),
            value = formatPrice(totalPrice)
        )
    }
}

@Composable
private fun RowScope.SummaryItem(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = HistoryTypography.SummaryLabelSize,
            fontWeight = FontWeight.SemiBold,
            color = BookingColors.SecondaryText
        )

        Spacer(
            modifier = Modifier.height(
                HistoryDimensions.SummaryLabelValueSpacing
            )
        )

        Text(
            text = value,
            fontSize = HistoryTypography.SummaryValueSize,
            fontWeight = FontWeight.Bold,
            color = BookingColors.PrimaryText
        )
    }
}

@Composable
private fun HistoryContent(
    uiState: HistoryUiState
) {
    when {
        uiState.isLoading -> {
            LoadingContent()
        }

        uiState.error != null -> {
            ErrorContent(
                message = uiState.error
            )
        }

        else -> {
            HistoryList(
                books = uiState.books
            )
        }
    }
}

@Composable
private fun LoadingContent() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = HistoryDimensions.LoadingTopPadding
            ),
        horizontalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorContent(
    message: String?
) {
    Text(
        text = message ?: stringResource(
            R.string.something_went_wrong
        ),
        modifier = Modifier.padding(
            top = HistoryDimensions.ErrorTopPadding
        ),
        fontSize = HistoryTypography.ErrorTextSize,
        color = BookingColors.PrimaryText
    )
}

@Composable
private fun HistoryList(
    books: List<Book>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(
            items = books
        ) { book ->

            HistoryTrip(
                locationA = book.a.name,
                locationB = book.b.name
            )
        }
    }
}

@Composable
private fun HistoryTrip(
    locationA: String,
    locationB: String
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        HistoryLocationRow(
            label = LocationLetter.A,
            name = locationA
        )

        HistoryLocationRow(
            label = LocationLetter.B,
            name = locationB
        )

        HorizontalDivider(
            thickness = HistoryDimensions.ListDividerThickness,
            color = BookingColors.Divider
        )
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
            .height(
                HistoryDimensions.LocationRowHeight
            )
            .padding(
                horizontal = HistoryDimensions.LocationHorizontalPadding
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            modifier = Modifier.width(
                HistoryDimensions.LocationLabelWidth
            ),
            fontSize = HistoryTypography.LocationLabelSize,
            fontWeight = FontWeight.Bold,
            color = BookingColors.PrimaryText
        )

        Text(
            text = name,
            fontSize = HistoryTypography.LocationNameSize,
            fontWeight = FontWeight.SemiBold,
            color = BookingColors.PrimaryText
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

