package com.example.ui.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.CalendarContract
import com.example.data.WeddingConfig

object WeddingIntents {

    fun addEventToCalendar(
        context: Context,
        title: String,
        location: String,
        description: String,
        startMillis: Long,
        endMillis: Long
    ): Boolean {
        val intent = Intent(Intent.ACTION_INSERT).apply {
            data = CalendarContract.Events.CONTENT_URI
            putExtra(CalendarContract.Events.TITLE, title)
            putExtra(CalendarContract.Events.EVENT_LOCATION, location)
            putExtra(CalendarContract.Events.DESCRIPTION, description)
            putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMillis)
            putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endMillis)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openMaps(context: Context, query: String): Boolean {
        val geoUri = Uri.parse("geo:0,0?q=${Uri.encode(query)}")
        val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
        val started = runCatching {
            context.startActivity(mapIntent)
            true
        }.getOrDefault(false)
        if (started) return true

        val webUri = Uri.parse("https://maps.google.com/?q=${Uri.encode(query)}")
        return runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, webUri))
            true
        }.getOrDefault(false)
    }

    fun openWebsite(context: Context, url: String): Boolean {
        val normalized = if (url.startsWith("http://") || url.startsWith("https://")) url else "https://$url"
        return runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(normalized)))
            true
        }.getOrDefault(false)
    }

    fun shareWeddingInvite(context: Context, config: WeddingConfig) {
        val message = buildString {
            append("You're invited to celebrate ${config.coupleNames}!\n")
            append("${config.weddingDateDisplay} at ${config.ceremonyTimeDisplay}\n")
            append("${config.venueName}, ${config.venueCity}\n")
            if (config.websiteUrl.isNotBlank()) {
                append("\nDetails & RSVP: ${config.websiteUrl}")
            }
        }
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "${config.coupleNames} Wedding Invitation")
            putExtra(Intent.EXTRA_TEXT, message)
        }
        runCatching {
            context.startActivity(Intent.createChooser(shareIntent, "Share Wedding Invite"))
        }
    }

    fun sendRsvpEmail(
        context: Context,
        hostEmail: String,
        coupleNames: String,
        subject: String,
        body: String
    ): Boolean {
        val mailUri = Uri.parse("mailto:${Uri.encode(hostEmail)}").buildUpon()
            .appendQueryParameter("subject", "$coupleNames — $subject")
            .appendQueryParameter("body", body)
            .build()
        return runCatching {
            context.startActivity(Intent(Intent.ACTION_SENDTO, mailUri))
            true
        }.getOrDefault(false)
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
    }
}
