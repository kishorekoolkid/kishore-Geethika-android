package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CountdownValues
import com.example.data.FaqItem
import com.example.data.GalleryPhoto
import com.example.data.GuestRsvp
import com.example.data.GuestWish
import com.example.data.RegistryItem
import com.example.data.ScheduleEvent
import com.example.data.StoryMilestone
import com.example.data.TravelStayItem
import com.example.data.WeddingConfig
import com.example.data.WeddingDataStore
import com.example.data.WeddingSampleContent
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class WeddingUiState(
    val config: WeddingConfig = WeddingConfig(),
    val countdown: CountdownValues = CountdownValues(),
    val storyMilestones: List<StoryMilestone> = WeddingSampleContent.storyMilestones,
    val scheduleEvents: List<ScheduleEvent> = WeddingSampleContent.scheduleEvents,
    val savedEventIds: Set<String> = setOf("evt_ceremony", "evt_dinner"),
    val selectedScheduleFilter: String = "All",
    val travelStays: List<TravelStayItem> = WeddingSampleContent.travelStays,
    val faqs: List<FaqItem> = WeddingSampleContent.faqs,
    val galleryPhotos: List<GalleryPhoto> = WeddingSampleContent.galleryPhotos,
    val selectedGalleryFilter: String = "All",
    val registryItems: List<RegistryItem> = WeddingSampleContent.registryItems,
    val giftedItemIds: Set<String> = emptySet(),
    val rsvp: GuestRsvp = GuestRsvp(),
    val guestWishes: List<GuestWish> = WeddingSampleContent.initialWishes
)

class WeddingViewModel(application: Application) : AndroidViewModel(application) {

    private val store = WeddingDataStore(application.applicationContext)
    private val selectedScheduleFilter = MutableStateFlow("All")
    private val selectedGalleryFilter = MutableStateFlow("All")

    private val tickerFlow = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(1000L)
        }
    }

    private val filterAndTicks = combine(
        tickerFlow,
        selectedScheduleFilter,
        selectedGalleryFilter
    ) { nowMillis, scheduleFilter, galleryFilter ->
        Triple(nowMillis, scheduleFilter, galleryFilter)
    }

    private val persistedData = combine(
        store.configFlow,
        store.savedEventsFlow,
        store.giftedRegistryFlow,
        store.rsvpFlow,
        store.customWishesFlow
    ) { config, savedEvents, giftedItems, rsvp, customWishes ->
        PersistedSnapshot(config, savedEvents, giftedItems, rsvp, customWishes)
    }

    val uiState: StateFlow<WeddingUiState> = combine(
        persistedData,
        filterAndTicks
    ) { persisted, (nowMillis, scheduleFilter, galleryFilter) ->
        WeddingUiState(
            config = persisted.config,
            countdown = computeCountdown(persisted.config.targetDateMillis, nowMillis),
            savedEventIds = persisted.savedEvents,
            selectedScheduleFilter = scheduleFilter,
            giftedItemIds = persisted.giftedItems,
            rsvp = persisted.rsvp,
            guestWishes = persisted.customWishes + WeddingSampleContent.initialWishes,
            selectedGalleryFilter = galleryFilter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = WeddingUiState(
            countdown = computeCountdown(WeddingConfig().targetDateMillis, System.currentTimeMillis())
        )
    )

    fun setScheduleFilter(filter: String) {
        selectedScheduleFilter.value = filter
    }

    fun setGalleryFilter(filter: String) {
        selectedGalleryFilter.value = filter
    }

    fun toggleSavedEvent(eventId: String) {
        viewModelScope.launch {
            store.toggleSavedEvent(eventId)
        }
    }

    fun toggleGiftedItem(itemId: String) {
        viewModelScope.launch {
            store.toggleGiftedItem(itemId)
        }
    }

    fun submitRsvp(
        guestName: String,
        email: String,
        attending: Boolean,
        partySize: Int,
        mealPreference: String,
        dietaryNotes: String,
        songRequest: String,
        wishMessage: String
    ) {
        viewModelScope.launch {
            store.saveRsvp(
                GuestRsvp(
                    guestName = guestName,
                    email = email,
                    attending = attending,
                    partySize = partySize,
                    mealPreference = mealPreference,
                    dietaryNotes = dietaryNotes,
                    songRequest = songRequest,
                    submitted = true
                )
            )
            if (wishMessage.isNotBlank()) {
                store.addWish(
                    GuestWish(
                        id = "wish_${System.currentTimeMillis()}",
                        author = guestName.trim().ifBlank { "Warm Guest" },
                        relation = if (attending) "Attending Guest" else "Sending Love",
                        message = wishMessage.trim(),
                        dateLabel = "Just now"
                    )
                )
            }
        }
    }

    fun editRsvp() {
        viewModelScope.launch {
            val current = uiState.value.rsvp
            store.saveRsvp(current.copy(submitted = false))
        }
    }

    fun addGuestWish(author: String, relation: String, message: String) {
        if (author.isBlank() || message.isBlank()) return
        viewModelScope.launch {
            store.addWish(
                GuestWish(
                    id = "wish_${System.currentTimeMillis()}",
                    author = author.trim(),
                    relation = relation.trim().ifBlank { "Wedding Guest" },
                    message = message.trim(),
                    dateLabel = "Just now"
                )
            )
        }
    }

    fun updateWeddingDetails(
        coupleNames: String,
        weddingDateDisplay: String,
        ceremonyTimeDisplay: String,
        venueName: String,
        venueCity: String,
        venueAddress: String,
        dressCode: String,
        welcomeNote: String,
        websiteUrl: String
    ) {
        viewModelScope.launch {
            store.updateWeddingConfig(
                coupleNames = coupleNames.ifBlank { "Clara & Julian" },
                weddingDateDisplay = weddingDateDisplay.ifBlank { "September 18, 2027" },
                ceremonyTimeDisplay = ceremonyTimeDisplay.ifBlank { "4:30 PM" },
                venueName = venueName.ifBlank { "Villa Aurelia Conservatory" },
                venueCity = venueCity.ifBlank { "St. Helena, Napa Valley" },
                venueAddress = venueAddress.ifBlank { "2480 Vineyard Ridge Rd, St. Helena, CA 94574" },
                dressCode = dressCode.ifBlank { "Garden Black-Tie Optional" },
                welcomeNote = welcomeNote.ifBlank { WeddingConfig().welcomeNote },
                websiteUrl = websiteUrl.ifBlank { "https://claraandjulian.wedding" }
            )
        }
    }

    fun resetWeddingDetails() {
        viewModelScope.launch {
            store.resetWeddingConfig()
        }
    }

    private fun computeCountdown(targetMillis: Long, nowMillis: Long): CountdownValues {
        val diff = targetMillis - nowMillis
        if (diff <= 0L) {
            return CountdownValues(isPast = true)
        }
        val totalSeconds = diff / 1000L
        val days = totalSeconds / 86400L
        val hours = (totalSeconds % 86400L) / 3600L
        val minutes = (totalSeconds % 3600L) / 60L
        val seconds = totalSeconds % 60L
        return CountdownValues(days = days, hours = hours, minutes = minutes, seconds = seconds)
    }

    private data class PersistedSnapshot(
        val config: WeddingConfig,
        val savedEvents: Set<String>,
        val giftedItems: Set<String>,
        val rsvp: GuestRsvp,
        val customWishes: List<GuestWish>
    )
}
