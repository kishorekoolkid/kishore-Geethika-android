package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.weddingDataStore: DataStore<Preferences> by preferencesDataStore(name = "everafter_wedding_prefs")

class WeddingDataStore(private val context: Context) {

    private object Keys {
        val COUPLE_NAMES = stringPreferencesKey("couple_names")
        val WEDDING_DATE = stringPreferencesKey("wedding_date_display")
        val CEREMONY_TIME = stringPreferencesKey("ceremony_time_display")
        val VENUE_NAME = stringPreferencesKey("venue_name")
        val VENUE_CITY = stringPreferencesKey("venue_city")
        val VENUE_ADDRESS = stringPreferencesKey("venue_address")
        val DRESS_CODE = stringPreferencesKey("dress_code")
        val WELCOME_NOTE = stringPreferencesKey("welcome_note")
        val WEBSITE_URL = stringPreferencesKey("website_url")
        val SAVED_EVENTS = stringSetPreferencesKey("saved_event_ids")
        val GIFTED_ITEMS = stringSetPreferencesKey("gifted_registry_ids")
        val RSVP_NAME = stringPreferencesKey("rsvp_name")
        val RSVP_EMAIL = stringPreferencesKey("rsvp_email")
        val RSVP_ATTENDING = booleanPreferencesKey("rsvp_attending")
        val RSVP_PARTY_SIZE = intPreferencesKey("rsvp_party_size")
        val RSVP_MEAL = stringPreferencesKey("rsvp_meal")
        val RSVP_DIETARY = stringPreferencesKey("rsvp_dietary")
        val RSVP_SONG = stringPreferencesKey("rsvp_song")
        val RSVP_SUBMITTED = booleanPreferencesKey("rsvp_submitted")
        val CUSTOM_WISHES_JSON = stringPreferencesKey("custom_wishes_json")
    }

    val configFlow: Flow<WeddingConfig> = context.weddingDataStore.data.map { prefs ->
        val default = WeddingConfig()
        WeddingConfig(
            coupleNames = prefs[Keys.COUPLE_NAMES] ?: default.coupleNames,
            weddingDateDisplay = prefs[Keys.WEDDING_DATE] ?: default.weddingDateDisplay,
            ceremonyTimeDisplay = prefs[Keys.CEREMONY_TIME] ?: default.ceremonyTimeDisplay,
            venueName = prefs[Keys.VENUE_NAME] ?: default.venueName,
            venueCity = prefs[Keys.VENUE_CITY] ?: default.venueCity,
            venueAddress = prefs[Keys.VENUE_ADDRESS] ?: default.venueAddress,
            dressCode = prefs[Keys.DRESS_CODE] ?: default.dressCode,
            welcomeNote = prefs[Keys.WELCOME_NOTE] ?: default.welcomeNote,
            websiteUrl = prefs[Keys.WEBSITE_URL] ?: default.websiteUrl
        )
    }

    val savedEventsFlow: Flow<Set<String>> = context.weddingDataStore.data.map { prefs ->
        prefs[Keys.SAVED_EVENTS] ?: setOf("evt_ceremony", "evt_dinner")
    }

    val giftedRegistryFlow: Flow<Set<String>> = context.weddingDataStore.data.map { prefs ->
        prefs[Keys.GIFTED_ITEMS] ?: emptySet()
    }

    val rsvpFlow: Flow<GuestRsvp> = context.weddingDataStore.data.map { prefs ->
        GuestRsvp(
            guestName = prefs[Keys.RSVP_NAME] ?: "",
            email = prefs[Keys.RSVP_EMAIL] ?: "",
            attending = prefs[Keys.RSVP_ATTENDING] ?: true,
            partySize = prefs[Keys.RSVP_PARTY_SIZE] ?: 1,
            mealPreference = prefs[Keys.RSVP_MEAL] ?: WeddingSampleContent.mealOptions.first(),
            dietaryNotes = prefs[Keys.RSVP_DIETARY] ?: "",
            songRequest = prefs[Keys.RSVP_SONG] ?: "",
            submitted = prefs[Keys.RSVP_SUBMITTED] ?: false
        )
    }

    val customWishesFlow: Flow<List<GuestWish>> = context.weddingDataStore.data.map { prefs ->
        val raw = prefs[Keys.CUSTOM_WISHES_JSON] ?: "[]"
        parseWishes(raw)
    }

    suspend fun updateWeddingConfig(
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
        context.weddingDataStore.edit { prefs ->
            prefs[Keys.COUPLE_NAMES] = coupleNames.trim()
            prefs[Keys.WEDDING_DATE] = weddingDateDisplay.trim()
            prefs[Keys.CEREMONY_TIME] = ceremonyTimeDisplay.trim()
            prefs[Keys.VENUE_NAME] = venueName.trim()
            prefs[Keys.VENUE_CITY] = venueCity.trim()
            prefs[Keys.VENUE_ADDRESS] = venueAddress.trim()
            prefs[Keys.DRESS_CODE] = dressCode.trim()
            prefs[Keys.WELCOME_NOTE] = welcomeNote.trim()
            prefs[Keys.WEBSITE_URL] = websiteUrl.trim()
        }
    }

    suspend fun resetWeddingConfig() {
        context.weddingDataStore.edit { prefs ->
            prefs.remove(Keys.COUPLE_NAMES)
            prefs.remove(Keys.WEDDING_DATE)
            prefs.remove(Keys.CEREMONY_TIME)
            prefs.remove(Keys.VENUE_NAME)
            prefs.remove(Keys.VENUE_CITY)
            prefs.remove(Keys.VENUE_ADDRESS)
            prefs.remove(Keys.DRESS_CODE)
            prefs.remove(Keys.WELCOME_NOTE)
            prefs.remove(Keys.WEBSITE_URL)
        }
    }

    suspend fun toggleSavedEvent(eventId: String) {
        context.weddingDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_EVENTS] ?: setOf("evt_ceremony", "evt_dinner")
            prefs[Keys.SAVED_EVENTS] = if (eventId in current) current - eventId else current + eventId
        }
    }

    suspend fun toggleGiftedItem(itemId: String) {
        context.weddingDataStore.edit { prefs ->
            val current = prefs[Keys.GIFTED_ITEMS] ?: emptySet()
            prefs[Keys.GIFTED_ITEMS] = if (itemId in current) current - itemId else current + itemId
        }
    }

    suspend fun saveRsvp(rsvp: GuestRsvp) {
        context.weddingDataStore.edit { prefs ->
            prefs[Keys.RSVP_NAME] = rsvp.guestName.trim()
            prefs[Keys.RSVP_EMAIL] = rsvp.email.trim()
            prefs[Keys.RSVP_ATTENDING] = rsvp.attending
            prefs[Keys.RSVP_PARTY_SIZE] = rsvp.partySize
            prefs[Keys.RSVP_MEAL] = rsvp.mealPreference
            prefs[Keys.RSVP_DIETARY] = rsvp.dietaryNotes.trim()
            prefs[Keys.RSVP_SONG] = rsvp.songRequest.trim()
            prefs[Keys.RSVP_SUBMITTED] = rsvp.submitted
        }
    }

    suspend fun addWish(wish: GuestWish) {
        context.weddingDataStore.edit { prefs ->
            val existing = parseWishes(prefs[Keys.CUSTOM_WISHES_JSON] ?: "[]")
            val updated = listOf(wish) + existing
            prefs[Keys.CUSTOM_WISHES_JSON] = serializeWishes(updated)
        }
    }

    private fun parseWishes(raw: String): List<GuestWish> {
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        GuestWish(
                            id = obj.optString("id", "wish_$i"),
                            author = obj.optString("author", "Guest"),
                            relation = obj.optString("relation", "Wedding Guest"),
                            message = obj.optString("message", ""),
                            dateLabel = obj.optString("dateLabel", "Just now")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun serializeWishes(wishes: List<GuestWish>): String {
        val array = JSONArray()
        wishes.forEach { wish ->
            array.put(
                JSONObject().apply {
                    put("id", wish.id)
                    put("author", wish.author)
                    put("relation", wish.relation)
                    put("message", wish.message)
                    put("dateLabel", wish.dateLabel)
                }
            )
        }
        return array.toString()
    }
}
