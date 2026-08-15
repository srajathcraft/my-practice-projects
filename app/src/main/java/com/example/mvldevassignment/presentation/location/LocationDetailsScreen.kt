package com.example.mvldevassignment.presentation.location

import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvldevassignment.navigation.LocationSlot
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.graphics.Color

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
            .imePadding()
            .safeDrawingPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {

        // A/B + location name
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = slot.name,
                modifier = Modifier.padding(end = 16.dp)
            )

            Text(
                text = location?.name.orEmpty()
            )
        }

        // AQI
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text(
                text = "aqi",
                modifier = Modifier.weight(1f)
            )

            Text(
                text = location?.aqi?.toString() ?: "0"
            )
        }

        // Push nickname and Save to bottom
        Spacer(
            modifier = Modifier.weight(1f)
        )

        OutlinedTextField(
            value = nickname,
            onValueChange = {
                if (it.length <= 20) {
                    nickname = it
                }
            },
            placeholder = {
                Text("nickname")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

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
                .padding(top = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.Black
            )
        ) {
            Text("Save")
        }
    }
}