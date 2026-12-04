package com.estateagent.app.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.estateagent.app.data.local.ListingType
import com.estateagent.app.data.local.PropertyEntity
import java.io.File
import java.text.NumberFormat
import java.util.Locale

object Fmt {
    private val nf = NumberFormat.getNumberInstance(Locale("en", "IN")).apply { maximumFractionDigits = 0 }
    fun money(v: Double) = "₹" + nf.format(v)
    fun num(d: Double) = if (d % 1.0 == 0.0) d.toLong().toString() else d.toString()
    fun ordinal(n: Int): String = when {
        n == 0 -> "Ground Floor"
        n % 100 in 11..13 -> "${n}th Floor"
        n % 10 == 1 -> "${n}st Floor"
        n % 10 == 2 -> "${n}nd Floor"
        n % 10 == 3 -> "${n}rd Floor"
        else -> "${n}th Floor"
    }
}

/** Builds the WhatsApp details message from saved property data. Agent can edit it afterwards. */
fun buildMessage(p: PropertyEntity, agentPhone: String, custom: String): String {
    val rent = p.listingType == ListingType.RENT
    val lines = mutableListOf<String>()
    val t = p.title.trim()
    val hasSuffix = t.contains("rent", true) || t.contains("sale", true)
    lines += "🏠 " + if (hasSuffix) t else "$t on ${if (rent) "Rent" else "Sale"}"
    val place = listOf(p.landmarks, p.location).filter { it.isNotBlank() }.joinToString(", ")
    if (place.isNotBlank()) lines += "📍 $place"
    if (p.price > 0) lines += "💰 ${if (rent) "Rent" else "Price"}: ${Fmt.money(p.price)}"
    if (rent && p.deposit > 0) lines += "🔐 Deposit: ${Fmt.money(p.deposit)}"
    p.floorNumber?.let { lines += "🏢 Floor: ${Fmt.ordinal(it)}" }
    (p.carpetArea ?: p.builtUpArea)?.let { lines += "📐 Area: ${Fmt.num(it)} Sq.ft." }
    val rooms = listOfNotNull(
        p.bedrooms?.let { "$it Bedroom" }, p.bathrooms?.let { "$it Bathroom" }, p.balconies?.let { "$it Balcony" },
    )
    if (rooms.isNotEmpty()) lines += "🛏️ " + rooms.joinToString(", ")
    if (p.furnishing.isNotBlank()) lines += "🪑 ${p.furnishing}"
    if (p.parking.isNotBlank()) lines += "🚗 Parking: ${p.parking}"
    if (p.amenities.isNotEmpty()) lines += "✨ ${p.amenities.joinToString(", ")}"
    if (p.waterSupply.isNotBlank()) lines += "💧 ${p.waterSupply}"
    if (p.electricity.isNotBlank()) lines += "⚡ ${p.electricity}"
    if (p.facing.isNotBlank()) lines += "🧭 ${p.facing} Facing"
    if (p.mapLink.isNotBlank()) lines += "🗺️ Location: ${p.mapLink}"
    if (custom.isNotBlank()) lines += custom.trim()
    val phone = agentPhone.trim()
    lines += "📞 Contact for more details or to schedule a visit." + if (phone.isNotBlank()) " $phone" else ""
    return lines.joinToString("\n\n")
}

object WhatsApp {
    private val packages = listOf("com.whatsapp", "com.whatsapp.w4b")

    fun shareMedia(ctx: Context, paths: List<String>) {
        if (paths.isEmpty()) return
        val uris = ArrayList<Uri>(paths.map { FileProvider.getUriForFile(ctx, "${ctx.packageName}.fileprovider", File(it)) })
        val intent = Intent(Intent.ACTION_SEND_MULTIPLE).apply {
            type = "*/*"
            putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris)
            val clip = ClipData.newRawUri("media", uris.first())
            uris.drop(1).forEach { clip.addItem(ClipData.Item(it)) }
            clipData = clip
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        launch(ctx, intent)
    }

    fun shareText(ctx: Context, text: String) {
        launch(ctx, Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_TEXT, text) })
    }

    // WhatsApp, then WhatsApp Business, then the normal Android share sheet.
    private fun launch(ctx: Context, base: Intent) {
        for (pkg in packages) {
            try { ctx.startActivity(Intent(base).setPackage(pkg)); return } catch (_: ActivityNotFoundException) {}
        }
        ctx.startActivity(Intent.createChooser(base, "Share via"))
    }
}
