package com.example.mvldevassignment.presentation.booking

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal object BookingColors {

    val Background = Color.White
    val PrimaryText = Color(0xFF000000)
    val SecondaryText = Color(0xFF777777)
    val Divider = Color(0xFFE8E8E8)
    val ButtonBackground = Color(0xFFFFC107)
}

internal object BookingDimensions {

    val ScreenTopPadding = 16.dp
    val HorizontalPadding = 16.dp

    val LocationVerticalPadding = 14.dp
    val LocationLetterWidth = 32.dp

    val DetailLabelWidth = 106.dp

    val NameToDetailSpacing = 12.dp
    val DetailRowSpacing = 10.dp

    val DividerThickness = 1.dp

    val PriceToButtonSpacing = 20.dp
    val ButtonHeight = 48.dp
    val ButtonCornerRadius = 6.dp

    val BottomSpacing = 12.dp
}

internal object BookingTypography {

    val LocationLetterSize = 16.sp
    val LocationNameSize = 16.sp
    val DetailTextSize = 16.sp
    val PriceTextSize = 18.sp
    val ButtonTextSize = 16.sp
}

internal object LocationLetter {
    const val A = "A"
    const val B = "B"
}