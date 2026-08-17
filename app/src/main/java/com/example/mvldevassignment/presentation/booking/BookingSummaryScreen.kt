package com.example.mvldevassignment.presentation.booking

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvldevassignment.R

@Composable
fun BookingSummaryScreen(
    viewModel: BookingViewModel,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val book = uiState.book ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BookingColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(top = BookingDimensions.ScreenTopPadding)
    ) {

        LocationDetailsSection(
            letter = LocationLetter.A,
            name = book.a.name,
            aqi = book.a.aqi,
            nickname = book.a.nickname
        )

        HorizontalDivider(
            color = BookingColors.Divider,
            thickness = BookingDimensions.DividerThickness
        )

        LocationDetailsSection(
            letter = LocationLetter.B,
            name = book.b.name,
            aqi = book.b.aqi,
            nickname = book.b.nickname
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        PriceSection(
            price = book.price
        )

        Spacer(
            modifier = Modifier.height(
                BookingDimensions.PriceToButtonSpacing
            )
        )

        ContinueButton(
            onClick = onContinue
        )

        Spacer(
            modifier = Modifier.height(
                BookingDimensions.BottomSpacing
            )
        )
    }
}

@Composable
private fun LocationDetailsSection(
    letter: String,
    name: String,
    aqi: Int,
    nickname: String?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = BookingDimensions.HorizontalPadding,
                vertical = BookingDimensions.LocationVerticalPadding
            ),
        verticalAlignment = Alignment.Top
    ) {

        Text(
            text = letter,
            modifier = Modifier.width(
                BookingDimensions.LocationLetterWidth
            ),
            fontSize = BookingTypography.LocationLetterSize,
            fontWeight = FontWeight.Bold,
            color = BookingColors.PrimaryText
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = name,
                fontSize = BookingTypography.LocationNameSize,
                fontWeight = FontWeight.Bold,
                color = BookingColors.PrimaryText
            )

            Spacer(
                modifier = Modifier.height(
                    BookingDimensions.NameToDetailSpacing
                )
            )

            DetailRow(
                label = stringResource(R.string.aqi),
                value = aqi.toString()
            )

            Spacer(
                modifier = Modifier.height(
                    BookingDimensions.DetailRowSpacing
                )
            )

            nickname
                ?.takeIf(String::isNotBlank)
                ?.let {
                    DetailRow(
                        label = stringResource(R.string.nickname),
                        value = it
                    )
                }
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.width(
                BookingDimensions.DetailLabelWidth
            ),
            fontSize = BookingTypography.DetailTextSize,
            fontWeight = FontWeight.SemiBold,
            color = BookingColors.SecondaryText
        )

        Text(
            text = value,
            fontSize = BookingTypography.DetailTextSize,
            fontWeight = FontWeight.SemiBold,
            color = BookingColors.PrimaryText
        )
    }
}

@Composable
private fun PriceSection(
    price: Double
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = BookingDimensions.HorizontalPadding
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.price),
            color = BookingColors.SecondaryText,
            fontSize = BookingTypography.PriceTextSize,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            text = price.toInt().toString(),
            color = BookingColors.PrimaryText,
            fontSize = BookingTypography.PriceTextSize,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun ContinueButton(
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = BookingDimensions.HorizontalPadding
            )
            .height(BookingDimensions.ButtonHeight),
        shape = RoundedCornerShape(
            BookingDimensions.ButtonCornerRadius
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = BookingColors.ButtonBackground,
            contentColor = BookingColors.PrimaryText
        )
    ) {
        Text(
            text = stringResource(R.string.continue_button),
            fontSize = BookingTypography.ButtonTextSize,
            fontWeight = FontWeight.SemiBold
        )
    }
}
