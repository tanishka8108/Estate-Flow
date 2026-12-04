package com.estateagent.app.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val dtFmt = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")
fun formatDateTime(ms: Long): String = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).format(dtFmt)

object Contact {
    fun call(ctx: Context, phone: String) = open(ctx, Intent(Intent.ACTION_DIAL, Uri.parse("tel:${phone.trim()}")))

    /** Opens a WhatsApp chat with this number. 10-digit numbers get the India code (91). */
    fun whatsApp(ctx: Context, phone: String, text: String = "") {
        var d = phone.filter { it.isDigit() }
        if (d.length == 10) d = "91$d"
        val url = "https://wa.me/$d" + if (text.isNotBlank()) "?text=" + Uri.encode(text) else ""
        open(ctx, Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    private fun open(ctx: Context, i: Intent) {
        try { ctx.startActivity(i) } catch (_: ActivityNotFoundException) {
            Toast.makeText(ctx, "No app found to handle this", Toast.LENGTH_SHORT).show()
        }
    }
}
