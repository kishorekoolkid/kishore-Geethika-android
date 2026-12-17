package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.WeddingSampleContent
import com.example.ui.components.BotanicalDivider
import com.example.ui.components.CenteredEditorialColumn
import com.example.ui.components.SectionHeader
import com.example.ui.util.WeddingIntents
import com.example.ui.viewmodel.WeddingUiState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RsvpScreen(
    uiState: WeddingUiState,
    onSubmitRsvp: (
        guestName: String,
        email: String,
        attending: Boolean,
        partySize: Int,
        mealPreference: String,
        dietaryNotes: String,
        songRequest: String,
        wishMessage: String
    ) -> Unit,
    onEditRsvp: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val currentRsvp = uiState.rsvp
    val config = uiState.config

    var guestName by rememberSaveable(currentRsvp.guestName) { mutableStateOf(currentRsvp.guestName) }
    var email by rememberSaveable(currentRsvp.email) { mutableStateOf(currentRsvp.email) }
    var attending by rememberSaveable(currentRsvp.attending) { mutableStateOf(currentRsvp.attending) }
    var partySize by rememberSaveable(currentRsvp.partySize) { mutableIntStateOf(currentRsvp.partySize) }
    var mealPreference by rememberSaveable(currentRsvp.mealPreference) { mutableStateOf(currentRsvp.mealPreference) }
    var dietaryNotes by rememberSaveable(currentRsvp.dietaryNotes) { mutableStateOf(currentRsvp.dietaryNotes) }
    var songRequest by rememberSaveable(currentRsvp.songRequest) { mutableStateOf(currentRsvp.songRequest) }
    var wishMessage by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        item {
            CenteredEditorialColumn(modifier = Modifier.padding(horizontal = 20.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    SectionHeader(
                        eyebrow = "Kindly Reply by July 25, 2027",
                        title = "RSVP",
                        subtitle = "Confirm your attendance for ${config.coupleNames} at ${config.venueName}."
                    )

                    if (currentRsvp.submitted) {
                        // Digital Confirmed Pass
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ),
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                        ) {
                            Column(
                                modifier = Modifier.padding(22.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "RSVP Confirmed",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Column {
                                        Text(
                                            text = "RSVP SAVED",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                        Text(
                                            text = currentRsvp.guestName,
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Surface(
                                    shape = MaterialTheme.shapes.small,
                                    color = if (currentRsvp.attending) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.tertiaryContainer
                                    }
                                ) {
                                    Text(
                                        text = if (currentRsvp.attending) {
                                            "Joyfully Attending · Party of ${currentRsvp.partySize}"
                                        } else {
                                            "Regretfully Declines · Celebrating from Afar"
                                        },
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (currentRsvp.attending) {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onTertiaryContainer
                                        },
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                    )
                                }

                                BotanicalDivider()

                                if (currentRsvp.attending) {
                                    PassDetailRow("Entrée Selection", currentRsvp.mealPreference)
                                    if (currentRsvp.dietaryNotes.isNotBlank()) {
                                        PassDetailRow("Dietary Notes", currentRsvp.dietaryNotes)
                                    }
                                    if (currentRsvp.songRequest.isNotBlank()) {
                                        PassDetailRow("Dance Floor Request", currentRsvp.songRequest)
                                    }
                                }
                                if (currentRsvp.email.isNotBlank()) {
                                    PassDetailRow("Confirmation Email", currentRsvp.email)
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            val body = buildString {
                                                append("Guest: ${currentRsvp.guestName}\n")
                                                append("Response: ${if (currentRsvp.attending) "Joyfully Accepts" else "Regretfully Declines"}\n")
                                                if (currentRsvp.attending) {
                                                    append("Party Size: ${currentRsvp.partySize}\n")
                                                    append("Entrée: ${currentRsvp.mealPreference}\n")
                                                    if (currentRsvp.dietaryNotes.isNotBlank()) {
                                                        append("Dietary: ${currentRsvp.dietaryNotes}\n")
                                                    }
                                                    if (currentRsvp.songRequest.isNotBlank()) {
                                                        append("Song Request: ${currentRsvp.songRequest}\n")
                                                    }
                                                }
                                            }
                                            val ok = WeddingIntents.sendRsvpEmail(
                                                context = context,
                                                hostEmail = config.hostEmail,
                                                coupleNames = config.coupleNames,
                                                subject = "RSVP from ${currentRsvp.guestName}",
                                                body = body
                                            )
                                            if (!ok) onShowMessage("No email app configured on this device")
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("rsvp_email_couple_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Email,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Email Couple")
                                    }

                                    OutlinedButton(
                                        onClick = onEditRsvp,
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("rsvp_edit_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Edit,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Edit RSVP")
                                    }
                                }
                            }
                        }
                    } else {
                        // Interactive RSVP Form
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                OutlinedTextField(
                                    value = guestName,
                                    onValueChange = { guestName = it },
                                    label = { Text("Full Name(s) *") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("rsvp_name_input")
                                )

                                OutlinedTextField(
                                    value = email,
                                    onValueChange = { email = it },
                                    label = { Text("Email for Weekend Updates") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("rsvp_email_input")
                                )

                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "WILL YOU BE JOINING US?",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                        SegmentedButton(
                                            selected = attending,
                                            onClick = { attending = true },
                                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("rsvp_accept_button")
                                        ) {
                                            Text("Joyfully Accepts")
                                        }
                                        SegmentedButton(
                                            selected = !attending,
                                            onClick = { attending = false },
                                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("rsvp_decline_button")
                                        ) {
                                            Text("Declines")
                                        }
                                    }
                                }

                                AnimatedVisibility(visible = attending) {
                                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column {
                                                Text(
                                                    text = "Party Size",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = "Including yourself",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                IconButton(
                                                    onClick = { if (partySize > 1) partySize-- },
                                                    modifier = Modifier.testTag("rsvp_party_minus")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Filled.Remove,
                                                        contentDescription = "Decrease party size"
                                                    )
                                                }
                                                Text(
                                                    text = partySize.toString(),
                                                    style = MaterialTheme.typography.headlineSmall,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.padding(horizontal = 8.dp)
                                                )
                                                IconButton(
                                                    onClick = { if (partySize < 6) partySize++ },
                                                    modifier = Modifier.testTag("rsvp_party_plus")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Filled.Add,
                                                        contentDescription = "Increase party size"
                                                    )
                                                }
                                            }
                                        }

                                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(
                                                text = "DINNER ENTRÉE SELECTION",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            FlowRow(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                WeddingSampleContent.mealOptions.forEach { meal ->
                                                    FilterChip(
                                                        selected = mealPreference == meal,
                                                        onClick = { mealPreference = meal },
                                                        label = { Text(meal) },
                                                        modifier = Modifier
                                                            .height(48.dp)
                                                            .testTag("rsvp_meal_${meal.take(6).lowercase()}")
                                                    )
                                                }
                                            }
                                        }

                                        OutlinedTextField(
                                            value = dietaryNotes,
                                            onValueChange = { dietaryNotes = it },
                                            label = { Text("Dietary Needs or Allergies") },
                                            singleLine = true,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("rsvp_dietary_input")
                                        )

                                        OutlinedTextField(
                                            value = songRequest,
                                            onValueChange = { songRequest = it },
                                            label = { Text("Song That Gets You on the Dance Floor") },
                                            singleLine = true,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("rsvp_song_input")
                                        )
                                    }
                                }

                                OutlinedTextField(
                                    value = wishMessage,
                                    onValueChange = { wishMessage = it },
                                    label = { Text("Add a Note for the Guestbook (optional)") },
                                    minLines = 2,
                                    maxLines = 4,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("rsvp_wish_input")
                                )

                                Button(
                                    onClick = {
                                        if (guestName.isBlank()) {
                                            onShowMessage("Please enter your full name to RSVP")
                                        } else {
                                            onSubmitRsvp(
                                                guestName,
                                                email,
                                                attending,
                                                partySize,
                                                mealPreference,
                                                dietaryNotes,
                                                songRequest,
                                                wishMessage
                                            )
                                            wishMessage = ""
                                            onShowMessage("RSVP saved! We can't wait to celebrate.")
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("rsvp_submit_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.MarkEmailRead,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Confirm RSVP")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PassDetailRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
