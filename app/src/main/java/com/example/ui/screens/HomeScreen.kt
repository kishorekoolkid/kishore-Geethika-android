package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.GuestWish
import com.example.data.StoryMilestone
import com.example.data.eventMillis
import com.example.ui.components.BotanicalDivider
import com.example.ui.components.CenteredEditorialColumn
import com.example.ui.components.CountdownTile
import com.example.ui.components.SectionHeader
import com.example.ui.util.WeddingIntents
import com.example.ui.viewmodel.WeddingUiState
import java.util.Calendar

@Composable
fun HomeScreen(
    uiState: WeddingUiState,
    onNavigateToRsvp: () -> Unit,
    onOpenCustomize: () -> Unit,
    onAddWish: (author: String, relation: String, message: String) -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val config = uiState.config
    var wishAuthor by rememberSaveable { mutableStateOf("") }
    var wishRelation by rememberSaveable { mutableStateOf("") }
    var wishMessage by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(410.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_couple_1797450413886),
                    contentDescription = "Wedding couple portrait beneath olive pergola",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0x66121A15),
                                    Color(0x22121A15),
                                    Color(0xCC121A15)
                                )
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0x8815201A)
                    ) {
                        Text(
                            text = "WEDDING INVITATION",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFFBF8F3),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalIconButton(
                            onClick = { WeddingIntents.shareWeddingInvite(context, config) },
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = Color(0xAA1F2A24),
                                contentColor = Color(0xFFFBF8F3)
                            ),
                            modifier = Modifier.testTag("home_share_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = stringResource(R.string.action_share_invite)
                            )
                        }
                        FilledTonalIconButton(
                            onClick = onOpenCustomize,
                            colors = IconButtonDefaults.filledTonalIconButtonColors(
                                containerColor = Color(0xAA1F2A24),
                                contentColor = Color(0xFFFBF8F3)
                            ),
                            modifier = Modifier.testTag("home_customize_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = stringResource(R.string.action_customize)
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Together with their families",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = Color(0xFFEFE6D8)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = config.coupleNames,
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${config.weddingDateDisplay}  ·  ${config.venueCity}",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFFF4E7D7),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        item {
            CenteredEditorialColumn(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    // Countdown Card
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = if (uiState.countdown.isPast) "CELEBRATION IN PROGRESS" else "COUNTING DOWN TO FOREVER",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CountdownTile(
                                value = uiState.countdown.days,
                                label = stringResource(R.string.label_days),
                                modifier = Modifier.weight(1f)
                            )
                            CountdownTile(
                                value = uiState.countdown.hours,
                                label = stringResource(R.string.label_hours),
                                modifier = Modifier.weight(1f)
                            )
                            CountdownTile(
                                value = uiState.countdown.minutes,
                                label = stringResource(R.string.label_minutes),
                                modifier = Modifier.weight(1f)
                            )
                            CountdownTile(
                                value = uiState.countdown.seconds,
                                label = stringResource(R.string.label_seconds),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Primary Actions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onNavigateToRsvp,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_rsvp_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.MarkEmailRead,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (uiState.rsvp.submitted) "View RSVP" else stringResource(R.string.action_rsvp_now)
                            )
                        }

                        FilledTonalButton(
                            onClick = {
                                val ok = WeddingIntents.addEventToCalendar(
                                    context = context,
                                    title = "${config.coupleNames} Wedding",
                                    location = "${config.venueName}, ${config.venueAddress}",
                                    description = config.welcomeNote,
                                    startMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 16, 30),
                                    endMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 23, 30)
                                )
                                if (!ok) onShowMessage("No calendar app found on this device")
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_save_date_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CalendarToday,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = stringResource(R.string.action_add_to_calendar))
                        }
                    }

                    // Quick Summary Card
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = config.welcomeNote,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            BotanicalDivider()
                            InfoRow(
                                icon = Icons.Filled.LocationOn,
                                label = "Ceremony & Reception",
                                value = "${config.venueName} · ${config.ceremonyTimeDisplay}"
                            )
                            InfoRow(
                                icon = Icons.Filled.Checkroom,
                                label = "Attire",
                                value = config.dressCode
                            )
                            if (config.websiteUrl.isNotBlank()) {
                                OutlinedButton(
                                    onClick = {
                                        val opened = WeddingIntents.openWebsite(context, config.websiteUrl)
                                        if (!opened) onShowMessage("Unable to open website URL")
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("home_open_website_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Language,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = config.websiteUrl.removePrefix("https://").removePrefix("http://"))
                                }
                            }
                        }
                    }

                    // Our Story Header
                    SectionHeader(
                        eyebrow = "Chapters",
                        title = "Our Story",
                        subtitle = "From an autumn downpour in Kyoto to the olive groves of Napa Valley."
                    )
                }
            }
        }

        items(uiState.storyMilestones) { milestone ->
            CenteredEditorialColumn(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
            ) {
                StoryMilestoneCard(milestone = milestone)
            }
        }

        item {
            CenteredEditorialColumn(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    BotanicalDivider()
                    SectionHeader(
                        eyebrow = "Guestbook",
                        title = "Warm Wishes",
                        subtitle = "Leave a note for ${config.coupleNames} to treasure."
                    )

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = wishAuthor,
                                onValueChange = { wishAuthor = it },
                                label = { Text("Your Name") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("wish_author_input")
                            )
                            OutlinedTextField(
                                value = wishRelation,
                                onValueChange = { wishRelation = it },
                                label = { Text("How you know us (optional)") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("wish_relation_input")
                            )
                            OutlinedTextField(
                                value = wishMessage,
                                onValueChange = { wishMessage = it },
                                label = { Text("Your wedding wish or advice") },
                                minLines = 2,
                                maxLines = 4,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("wish_message_input")
                            )
                            Button(
                                onClick = {
                                    if (wishAuthor.isBlank() || wishMessage.isBlank()) {
                                        onShowMessage("Please add your name and a wish message")
                                    } else {
                                        onAddWish(wishAuthor, wishRelation, wishMessage)
                                        wishAuthor = ""
                                        wishRelation = ""
                                        wishMessage = ""
                                        onShowMessage("Your wish has been added to the guestbook")
                                    }
                                },
                                modifier = Modifier
                                    .align(Alignment.End)
                                    .height(48.dp)
                                    .testTag("wish_submit_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Favorite,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Sign Guestbook")
                            }
                        }
                    }
                }
            }
        }

        items(uiState.guestWishes, key = { it.id }) { wish ->
            CenteredEditorialColumn(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 5.dp)
            ) {
                GuestWishCard(wish = wish)
            }
        }
    }
}

@Composable
private fun InfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun StoryMilestoneCard(milestone: StoryMilestone) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "${milestone.year} · ${milestone.subtitle}".uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            Text(
                text = milestone.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = milestone.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun GuestWishCard(wish: GuestWish) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "\"${wish.message}\"",
                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "— ${wish.author} · ${wish.relation}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = wish.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
