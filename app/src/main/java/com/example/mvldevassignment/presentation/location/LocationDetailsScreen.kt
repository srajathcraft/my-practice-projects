package com.example.mvldevassignment.presentation.location

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvldevassignment.R
import com.example.mvldevassignment.navigation.LocationSlot

@Composable
fun LocationDetailsScreen(
    slot: LocationSlot,
    viewModel: LocationViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val location = when (slot) {
        LocationSlot.A -> uiState.locationA
        LocationSlot.B -> uiState.locationB
    }

    var nickname by remember(location) {
        mutableStateOf(location?.nickname.orEmpty())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .imePadding()
            .padding(
                horizontal = 24.dp,
                vertical = 20.dp
            )
    ) {

        // A/B + location details
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, end = 20.dp),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = slot.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 12.dp)
            )

            // Location name + AQI stay aligned together
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = location?.name.orEmpty(),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Clip
                )

                // AQI
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.aqi),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF777777)
                    )

                    Spacer(
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = location?.aqi?.toString() ?: "0",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1D1B20)
                    )
                }
            }
        }

        // Push nickname and Save toward the bottom.
        Spacer(
            modifier = Modifier.weight(1f)
        )

        // Nickname
        OutlinedTextField(
            value = nickname,
            onValueChange = {
                if (it.length <= 20) {
                    nickname = it
                }
            },
            placeholder = {
                Text(
                    text = stringResource(R.string.nickname),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF777777)
                )
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            textStyle = LocalTextStyle.current.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111111)
            ),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFF9A9A9A),
                focusedBorderColor = Color(0xFF9A9A9A),
                unfocusedTextColor = Color(0xFF111111),
                focusedTextColor = Color(0xFF111111),
                // Label
                unfocusedLabelColor = Color(0xFF555555),
                focusedLabelColor = Color(
                    0xFF555555
                )
            )
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        // Save
        Button(
            onClick = {
                viewModel.updateNickname(
                    slot = slot,
                    nickname = nickname
                )
                onBack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.Black
            )
        ) {
            Text(
                text = stringResource(R.string.save),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}