package com.example.data

import androidx.annotation.DrawableRes
import com.example.R
import java.util.Calendar
import java.util.TimeZone

data class WeddingConfig(
    val coupleNames: String = "Clara & Julian",
    val weddingDateDisplay: String = "September 18, 2027",
    val ceremonyTimeDisplay: String = "4:30 PM",
    val venueName: String = "Villa Aurelia Conservatory",
    val venueCity: String = "St. Helena, Napa Valley",
    val venueAddress: String = "2480 Vineyard Ridge Rd, St. Helena, CA 94574",
    val dressCode: String = "Garden Black-Tie Optional",
    val dressCodeNote: String = "Floor-length gowns, silk midi dresses, or classic dark suits. Block heels or wedges recommended for cobblestone garden paths.",
    val welcomeNote: String = "We are overjoyed to gather our dearest family and friends in the vineyards for a weekend of golden-hour vows, long-table feasting, and late-night dancing under the olive trees.",
    val websiteUrl: String = "https://claraandjulian.wedding",
    val hostEmail: String = "rsvp@claraandjulian.wedding",
    val targetDateMillis: Long = defaultWeddingDateMillis()
)

fun defaultWeddingDateMillis(): Long {
    val cal = Calendar.getInstance(TimeZone.getTimeZone("America/Los_Angeles"))
    cal.set(2027, Calendar.SEPTEMBER, 18, 16, 30, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}

fun eventMillis(year: Int, month: Int, day: Int, hour: Int, minute: Int): Long {
    val cal = Calendar.getInstance(TimeZone.getTimeZone("America/Los_Angeles"))
    cal.set(year, month, day, hour, minute, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}

data class CountdownValues(
    val days: Long = 0L,
    val hours: Long = 0L,
    val minutes: Long = 0L,
    val seconds: Long = 0L,
    val isPast: Boolean = false
)

data class StoryMilestone(
    val year: String,
    val title: String,
    val subtitle: String,
    val description: String
)

enum class EventCategory {
    WELCOME,
    CEREMONY,
    RECEPTION,
    FAREWELL
}

data class ScheduleEvent(
    val id: String,
    val dayGroup: String,
    val dateLabel: String,
    val timeLabel: String,
    val title: String,
    val location: String,
    val attire: String,
    val description: String,
    val startMillis: Long,
    val endMillis: Long,
    val category: EventCategory
)

data class TravelStayItem(
    val id: String,
    val category: String,
    val title: String,
    val subtitle: String,
    val distanceNote: String,
    val bookingCode: String?,
    val details: String
)

data class GalleryPhoto(
    val id: String,
    val title: String,
    val caption: String,
    val category: String,
    @DrawableRes val imageRes: Int
)

data class RegistryItem(
    val id: String,
    val title: String,
    val category: String,
    val priceLabel: String,
    val description: String,
    val url: String
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

data class GuestWish(
    val id: String,
    val author: String,
    val relation: String,
    val message: String,
    val dateLabel: String
)

data class GuestRsvp(
    val guestName: String = "",
    val email: String = "",
    val attending: Boolean = true,
    val partySize: Int = 1,
    val mealPreference: String = "Herb-Crusted Sea Bass",
    val dietaryNotes: String = "",
    val songRequest: String = "",
    val submitted: Boolean = false
)

object WeddingSampleContent {
    val storyMilestones = listOf(
        StoryMilestone(
            year = "October 2021",
            title = "A Rainy Bookshop in Kyoto",
            subtitle = "First Meeting",
            description = "We both reached for the last architecture monograph during an autumn downpour and ended up sharing matcha and two hours of effortless conversation."
        ),
        StoryMilestone(
            year = "June 2023",
            title = "Golden Hour in Big Sur",
            subtitle = "Moving West",
            description = "After two years of cross-country flights, we packed a vintage station wagon and built our home overlooking the Pacific coast."
        ),
        StoryMilestone(
            year = "April 2026",
            title = "Beneath the Olive Grove",
            subtitle = "The Proposal",
            description = "On a quiet morning walk through the St. Helena hills, Julian knelt beside an ancient stone terrace with an heirloom sapphire ring."
        )
    )

    val scheduleEvents = listOf(
        ScheduleEvent(
            id = "evt_welcome",
            dayGroup = "Friday",
            dateLabel = "Friday, Sept 17",
            timeLabel = "6:00 PM – 9:00 PM",
            title = "Sunset Aperitivo & Welcome Toast",
            location = "The Cypress Courtyard",
            attire = "Coastal Linen Cocktail",
            description = "Kick off the wedding weekend with chilled local sparkling wine, wood-fired flatbreads, and acoustic guitar under the bistro lights.",
            startMillis = eventMillis(2027, Calendar.SEPTEMBER, 17, 18, 0),
            endMillis = eventMillis(2027, Calendar.SEPTEMBER, 17, 21, 0),
            category = EventCategory.WELCOME
        ),
        ScheduleEvent(
            id = "evt_ceremony",
            dayGroup = "Saturday",
            dateLabel = "Saturday, Sept 18",
            timeLabel = "4:30 PM – 5:15 PM",
            title = "Garden Vows & Ceremony",
            location = "Olive Grove Pergola",
            attire = "Garden Black-Tie Optional",
            description = "Please arrive by 4:00 PM for chilled lavender lemonade. Shuttles depart partner hotels promptly at 3:30 PM.",
            startMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 16, 30),
            endMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 17, 15),
            category = EventCategory.CEREMONY
        ),
        ScheduleEvent(
            id = "evt_cocktail",
            dayGroup = "Saturday",
            dateLabel = "Saturday, Sept 18",
            timeLabel = "5:15 PM – 6:45 PM",
            title = "Rose Garden Cocktail Hour",
            location = "Conservatory Lawn",
            attire = "Garden Black-Tie Optional",
            description = "Signature fig-rosemary spritzes, raw bar oysters, and a string quartet as the sun sets behind the valley ridge.",
            startMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 17, 15),
            endMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 18, 45),
            category = EventCategory.RECEPTION
        ),
        ScheduleEvent(
            id = "evt_dinner",
            dayGroup = "Saturday",
            dateLabel = "Saturday, Sept 18",
            timeLabel = "7:00 PM – 11:30 PM",
            title = "Candlelit Harvest Dinner & Dancing",
            location = "Villa Aurelia Glasshouse",
            attire = "Garden Black-Tie Optional",
            description = "A four-course seasonal farm-to-table dinner, heartfelt toasts, espresso martinis, and live vinyl & brass band dancing until midnight.",
            startMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 19, 0),
            endMillis = eventMillis(2027, Calendar.SEPTEMBER, 18, 23, 30),
            category = EventCategory.RECEPTION
        ),
        ScheduleEvent(
            id = "evt_brunch",
            dayGroup = "Sunday",
            dateLabel = "Sunday, Sept 19",
            timeLabel = "10:30 AM – 1:00 PM",
            title = "Farewell Vineyard Brunch",
            location = "Terrace Pavilion",
            attire = "Relaxed Resort Casual",
            description = "Drop by before your flight for flaky almond croissants, heirloom frittatas, cold brew, and warm goodbye hugs.",
            startMillis = eventMillis(2027, Calendar.SEPTEMBER, 19, 10, 30),
            endMillis = eventMillis(2027, Calendar.SEPTEMBER, 19, 13, 0),
            category = EventCategory.FAREWELL
        )
    )

    val travelStays = listOf(
        TravelStayItem(
            id = "stay_alila",
            category = "Hotel Block",
            title = "Alila Napa Valley",
            subtitle = "Primary Guest Room Block",
            distanceNote = "6 min drive · Shuttles provided",
            bookingCode = "CLARAJULIAN27",
            details = "Adults-only vineyard retreat in downtown St. Helena. Reserve before July 15 for the wedding group rate."
        ),
        TravelStayItem(
            id = "stay_harvest",
            category = "Hotel Block",
            title = "Harvest Inn",
            subtitle = "Garden Cottage Block",
            distanceNote = "9 min drive · Shuttles provided",
            bookingCode = "CJWEDDING",
            details = "Redwood-shaded cottages nestled beside the vineyards, ideal for families and small groups."
        ),
        TravelStayItem(
            id = "travel_airports",
            category = "Airports",
            title = "SFO, OAK & STS Airports",
            subtitle = "Recommended Arrivals",
            distanceNote = "35 – 85 min drive to St. Helena",
            bookingCode = null,
            details = "Charles M. Schulz Sonoma County (STS) is closest at 35 minutes. San Francisco (SFO) and Oakland (OAK) offer the widest flight options."
        ),
        TravelStayItem(
            id = "travel_shuttle",
            category = "Shuttles",
            title = "Complimentary Weekend Shuttles",
            subtitle = "Saturday Ceremony & Reception",
            distanceNote = "Departs 3:30 PM · Return loops 10 PM – 12 AM",
            bookingCode = null,
            details = "Private coaches run continuously between partner hotels and Villa Aurelia so everyone can celebrate safely."
        )
    )

    val galleryPhotos = listOf(
        GalleryPhoto(
            id = "photo_1",
            title = "Golden Hour Under the Pergola",
            caption = "Walking the stone vineyard path where we'll say our vows this September.",
            category = "Engagement",
            imageRes = R.drawable.img_hero_couple_1797450413886
        ),
        GalleryPhoto(
            id = "photo_2",
            title = "Villa Aurelia Conservatory",
            caption = "The historic stone glasshouse glowing softly at dusk ahead of dinner.",
            category = "Venue",
            imageRes = R.drawable.img_venue_estate_1797450411310
        ),
        GalleryPhoto(
            id = "photo_3",
            title = "The Olive Grove Aisle",
            caption = "Garden roses and eucalyptus overlooking the rolling Napa hills.",
            category = "Ceremony",
            imageRes = R.drawable.img_gallery_ceremony_1797450412727
        ),
        GalleryPhoto(
            id = "photo_4",
            title = "Candlelit Banquet Table",
            caption = "Tapered beeswax candles, heirloom linen, and twilight celebration.",
            category = "Reception",
            imageRes = R.drawable.img_gallery_reception_1797450411535
        )
    )

    val registryItems = listOf(
        RegistryItem(
            id = "reg_amalfi",
            title = "Amalfi Coast Sunset Sail",
            category = "Honeymoon Fund",
            priceLabel = "$150",
            description = "Help us celebrate our first week as newlyweds cruising from Positano to Capri.",
            url = "https://www.zola.com"
        ),
        RegistryItem(
            id = "reg_cooking",
            title = "Tuscan Pasta & Wine Class",
            category = "Honeymoon Fund",
            priceLabel = "$120",
            description = "An afternoon learning handmade tagliatelle in a family-owned farmhouse kitchen.",
            url = "https://www.zola.com"
        ),
        RegistryItem(
            id = "reg_linen",
            title = "Heirloom Belgian Linen Tablecloth",
            category = "Home & Table",
            priceLabel = "$210",
            description = "For decades of Sunday dinners and holiday gatherings with everyone we love.",
            url = "https://www.crateandbarrel.com"
        ),
        RegistryItem(
            id = "reg_charity",
            title = "Napa Land Trust Conservation",
            category = "Charity Gift",
            priceLabel = "Any Amount",
            description = "In lieu of boxed gifts, donate toward preserving local oak woodlands and trails.",
            url = "https://napalandtrust.org"
        )
    )

    val faqs = listOf(
        FaqItem(
            id = "faq_rsvp",
            question = "When is the RSVP deadline?",
            answer = "Kindly submit your response by July 25, 2027 so we can finalize seating, shuttles, and seasonal dietary menus."
        ),
        FaqItem(
            id = "faq_kids",
            question = "Are children invited?",
            answer = "While we adore your little ones, our Saturday ceremony and evening reception are adults-only celebrations. Nursing infants are always welcome."
        ),
        FaqItem(
            id = "faq_unplugged",
            question = "Can I take photos during the ceremony?",
            answer = "We invite you to be fully present with us during our vows—please keep phones tucked away for the ceremony, and snap freely during cocktails and dinner!"
        ),
        FaqItem(
            id = "faq_parking",
            question = "Is valet parking available at the estate?",
            answer = "Yes, complimentary valet is available on-site, though we warmly encourage using our hotel shuttles."
        )
    )

    val initialWishes = listOf(
        GuestWish(
            id = "wish_1",
            author = "Elena & Marcus Vance",
            relation = "Maid of Honor & Brother",
            message = "Counting every single day until we toast under the olive trees! Cannot wait for Napa.",
            dateLabel = "2 days ago"
        ),
        GuestWish(
            id = "wish_2",
            author = "Aunt Sofia",
            relation = "Family",
            message = "Sending you both a lifetime of laughter, warm kitchens, and seaside adventures.",
            dateLabel = "Last week"
        )
    )

    val mealOptions = listOf(
        "Herb-Crusted Sea Bass",
        "Braised Short Rib",
        "Wild Mushroom Risotto (V)"
    )
}
