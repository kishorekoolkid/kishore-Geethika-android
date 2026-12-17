package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.WeddingConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomizeWebsiteSheet(
    config: WeddingConfig,
    onDismiss: () -> Unit,
    onSave: (
        coupleNames: String,
        weddingDateDisplay: String,
        ceremonyTimeDisplay: String,
        venueName: String,
        venueCity: String,
        venueAddress: String,
        dressCode: String,
        welcomeNote: String,
        websiteUrl: String
    ) -> Unit,
    onReset: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var coupleNames by remember(config) { mutableStateOf(config.coupleNames) }
    var dateDisplay by remember(config) { mutableStateOf(config.weddingDateDisplay) }
    var timeDisplay by remember(config) { mutableStateOf(config.ceremonyTimeDisplay) }
    var venueName by remember(config) { mutableStateOf(config.venueName) }
    var venueCity by remember(config) { mutableStateOf(config.venueCity) }
    var venueAddress by remember(config) { mutableStateOf(config.venueAddress) }
    var dressCode by remember(config) { mutableStateOf(config.dressCode) }
    var welcomeNote by remember(config) { mutableStateOf(config.welcomeNote) }
    var websiteUrl by remember(config) { mutableStateOf(config.websiteUrl) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .navigationBarsPadding()
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Personalize Your Wedding App",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Match your wedding website details, couple names, venue, and link.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = coupleNames,
                onValueChange = { coupleNames = it },
                label = { Text("Couple Names") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_couple_input")
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = dateDisplay,
                    onValueChange = { dateDisplay = it },
                    label = { Text("Wedding Date") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("customize_date_input")
                )
                OutlinedTextField(
                    value = timeDisplay,
                    onValueChange = { timeDisplay = it },
                    label = { Text("Ceremony Time") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("customize_time_input")
                )
            }

            OutlinedTextField(
                value = venueName,
                onValueChange = { venueName = it },
                label = { Text("Venue Name") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_venue_input")
            )

            OutlinedTextField(
                value = venueCity,
                onValueChange = { venueCity = it },
                label = { Text("City / Region") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_city_input")
            )

            OutlinedTextField(
                value = venueAddress,
                onValueChange = { venueAddress = it },
                label = { Text("Street Address (for Maps)") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_address_input")
            )

            OutlinedTextField(
                value = dressCode,
                onValueChange = { dressCode = it },
                label = { Text("Dress Code") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_dress_input")
            )

            OutlinedTextField(
                value = websiteUrl,
                onValueChange = { websiteUrl = it },
                label = { Text("Wedding Website URL") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_url_input")
            )

            OutlinedTextField(
                value = welcomeNote,
                onValueChange = { welcomeNote = it },
                label = { Text("Welcome Message") },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("customize_welcome_input")
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        onReset()
                        onDismiss()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("customize_reset_button")
                ) {
                    Text("Reset Default")
                }
                Button(
                    onClick = {
                        onSave(
                            coupleNames,
                            dateDisplay,
                            timeDisplay,
                            venueName,
                            venueCity,
                            venueAddress,
                            dressCode,
                            welcomeNote,
                            websiteUrl
                        )
                        onDismiss()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("customize_save_button")
                ) {
                    Text("Save Changes")
                }
            }
        }
    }
}
