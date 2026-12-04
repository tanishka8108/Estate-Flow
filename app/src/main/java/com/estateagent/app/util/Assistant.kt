package com.estateagent.app.util

import com.estateagent.app.data.local.*

data class SearchCriteria(
    val listing: ListingType?, val bhk: Int?, val minPrice: Double?, val maxPrice: Double?,
    val keywords: List<String>, val furnishing: String?, val parking: Boolean,
)

/**
 * Built-in assistant. It works fully offline on your saved data using rules and templates
 * (no AI service, nothing leaves the phone).
 */
object Assistant {
    private val STOP = setOf(
        "the", "for", "and", "with", "near", "show", "find", "search", "get", "need", "want", "looking", "flat", "flats", "house",
        "apartment", "property", "properties", "rent", "sale", "buy", "rental", "lease", "under", "below", "upto", "within", "max",
        "maximum", "budget", "above", "over", "min", "minimum", "from", "between", "bhk", "please", "available", "price", "less",
        "than", "more", "around", "lakh", "lakhs", "crore", "crores", "furnished", "semi", "unfurnished", "parking", "any", "good",
        "purchase", "sell", "can", "you", "have", "has", "that", "this", "some", "into", "area",
    )
    private const val SUFFIX = "k|thousand|lakhs?|lacs?|l|cr|crores?"
    private val BETWEEN = Regex("between\\s+(\\d+(?:\\.\\d+)?)\\s*($SUFFIX)?\\s+(?:and|to)\\s+(\\d+(?:\\.\\d+)?)\\s*($SUFFIX)?")
    private val NUM = Regex("(under|below|upto|up to|within|max|maximum|less than|above|over|min|minimum|more than|from)?\\s*(?:rs\\.?|₹)?\\s*(\\d+(?:\\.\\d+)?)\\s*($SUFFIX)?(?![a-z0-9])")
    private val MAX_WORDS = setOf("under", "below", "upto", "up to", "within", "max", "maximum", "less than")
    private val MIN_WORDS = setOf("above", "over", "min", "minimum", "more than", "from")

    private fun amount(n: String, s: String): Double = (n.toDoubleOrNull() ?: 0.0) * when {
        s.isEmpty() -> 1.0
        s == "k" || s == "thousand" -> 1e3
        s.startsWith("l") -> 1e5
        s.startsWith("cr") -> 1e7
        else -> 1.0
    }

    fun parse(q: String): SearchCriteria {
        var s = " " + q.lowercase().replace(",", "") + " "
        val listing = when {
            Regex("\\b(rent|rental|lease)\\b").containsMatchIn(s) -> ListingType.RENT
            Regex("\\b(sale|buy|purchase|sell)\\b").containsMatchIn(s) -> ListingType.SALE
            else -> null
        }
        var bhk: Int? = null
        Regex("(\\d+)\\s*-?\\s*bhk").find(s)?.let { bhk = it.groupValues[1].toIntOrNull(); s = s.replace(it.value, " ") }
        var min: Double? = null
        var max: Double? = null
        BETWEEN.find(s)?.let { m ->
            val sb = m.groupValues[4]
            min = amount(m.groupValues[1], m.groupValues[2].ifEmpty { sb })
            max = amount(m.groupValues[3], sb)
            s = s.replace(m.value, " ")
        }
        NUM.findAll(s).toList().forEach { m ->
            val kw = m.groupValues[1]
            val v = amount(m.groupValues[2], m.groupValues[3])
            when {
                kw in MAX_WORDS -> max = v
                kw in MIN_WORDS -> min = v
                v >= 1000 -> max = v
            }
        }
        s = NUM.replace(s, " ")
        val keywords = s.split(Regex("[^a-z0-9]+")).filter { w -> w.length >= 3 && w !in STOP && !w.all { c -> c.isDigit() } }.distinct()
        val furnishing = when {
            "unfurnished" in s -> "Unfurnished"
            "semi" in s && "furnished" in s -> "Semi-furnished"
            "furnished" in s -> "Furnished"
            else -> null
        }
        return SearchCriteria(listing, bhk, min, max, keywords, furnishing, "parking" in s)
    }

    fun explain(c: SearchCriteria): String {
        val parts = listOfNotNull(
            c.bhk?.let { "$it BHK" }, c.listing?.name, c.furnishing, if (c.parking) "with parking" else null,
            c.minPrice?.let { "from ${Fmt.money(it)}" }, c.maxPrice?.let { "up to ${Fmt.money(it)}" },
            if (c.keywords.isNotEmpty()) "matching: ${c.keywords.joinToString(", ")}" else null,
        )
        return if (parts.isEmpty()) "Showing all available properties" else "Looking for: " + parts.joinToString(" • ")
    }

    fun search(all: List<PropertyEntity>, c: SearchCriteria): List<PropertyEntity> {
        val scored = all.asSequence()
            .filter { it.status == PropertyStatus.AVAILABLE }
            .filter { c.listing == null || it.listingType == c.listing }
            .filter { c.bhk == null || it.bedrooms == c.bhk }
            .filter { c.minPrice == null || it.price >= c.minPrice }
            .filter { c.maxPrice == null || it.price <= c.maxPrice }
            .filter { c.furnishing == null || it.furnishing.equals(c.furnishing, true) }
            .filter { !c.parking || (it.parking.isNotBlank() && !it.parking.equals("None", true)) }
            .map { p ->
                val hay = "${p.title} ${p.location} ${p.landmarks} ${p.amenities.joinToString(" ")} ${p.description}".lowercase()
                p to c.keywords.count { k -> k in hay }
            }
            .filter { c.keywords.isEmpty() || it.second > 0 }
            .toList()
        return scored.sortedWith(compareByDescending<Pair<PropertyEntity, Int>> { it.second }.thenBy { it.first.price }).map { it.first }
    }

    /** Suitable available properties for a customer, best first. Needs the customer's requirements filled in. */
    fun matchCustomer(c: CustomerEntity, all: List<PropertyEntity>): List<Pair<PropertyEntity, Int>> {
        val locWords = c.preferredLocation.lowercase().split(Regex("[^a-z0-9]+")).filter { it.length >= 3 }
        return all.filter { it.status == PropertyStatus.AVAILABLE }
            .filter { c.listingPreference == null || it.listingType == c.listingPreference }
            .filter { c.preferredType == null || it.category == c.preferredType }
            .filter { c.budgetMax == null || it.price <= c.budgetMax }
            .map { p ->
                var score = 0
                if (c.budgetMax != null || c.budgetMin != null) score += 2
                if (c.budgetMin != null && p.price < c.budgetMin) score -= 1
                c.bedroomsRequired?.let { b -> val d = kotlin.math.abs((p.bedrooms ?: -9) - b); if (d == 0) score += 3 else if (d == 1) score += 1 }
                val hay = "${p.location} ${p.landmarks} ${p.title}".lowercase()
                if (locWords.isNotEmpty() && locWords.any { it in hay }) score += 4
                c.areaRequired?.let { a -> val area = p.carpetArea ?: p.builtUpArea; if (area != null && area >= a * 0.9) score += 1 }
                if (c.listingPreference != null) score += 1
                p to score
            }
            .filter { it.second > 0 }
            .sortedByDescending { it.second }
            .take(10)
    }

    fun summarize(c: CustomerEntity): String {
        val want = when (c.listingPreference) { ListingType.RENT -> "rent"; ListingType.SALE -> "buy"; null -> "find" }
        val what = listOfNotNull(c.bedroomsRequired?.let { "$it BHK" }, c.preferredType?.name?.lowercase(), "property").joinToString(" ")
        val budget = when {
            c.budgetMin != null && c.budgetMax != null -> "budget ${Fmt.money(c.budgetMin)} - ${Fmt.money(c.budgetMax)}"
            c.budgetMax != null -> "budget up to ${Fmt.money(c.budgetMax)}"
            c.budgetMin != null -> "budget from ${Fmt.money(c.budgetMin)}"
            else -> null
        }
        val parts = listOfNotNull(
            if (c.preferredLocation.isNotBlank()) "in ${c.preferredLocation}" else null, budget,
            c.areaRequired?.let { "around ${Fmt.num(it)} sq.ft." },
        )
        return "${c.name} wants to $want a $what" + (if (parts.isNotEmpty()) " " + parts.joinToString(", ") else "") + "." +
            (if (c.notes.isNotBlank()) " Notes: ${c.notes}" else "")
    }

    fun describe(p: PropertyEntity): String {
        val rent = p.listingType == ListingType.RENT
        val s = mutableListOf<String>()
        val hasSuffix = p.title.contains("rent", true) || p.title.contains("sale", true)
        s += p.title + (if (!hasSuffix) (if (rent) " available for rent" else " available for sale") else "") +
            (if (p.location.isNotBlank()) " in ${p.location}" else "") + (if (p.landmarks.isNotBlank()) ", close to ${p.landmarks}" else "") + "."
        val size = (p.carpetArea ?: p.builtUpArea)?.let { "${Fmt.num(it)} sq.ft. of ${if (p.carpetArea != null) "carpet" else "built-up"} space" }
        val rooms = listOfNotNull(
            p.bedrooms?.let { "$it bedroom${if (it > 1) "s" else ""}" }, p.bathrooms?.let { "$it bathroom${if (it > 1) "s" else ""}" },
            p.balconies?.takeIf { it > 0 }?.let { "$it balcon${if (it > 1) "ies" else "y"}" },
        )
        if (size != null || rooms.isNotEmpty())
            s += "This ${p.category.name.lowercase()} property offers ${listOfNotNull(size, rooms.takeIf { it.isNotEmpty() }?.joinToString(", ")).joinToString(" with ")}" +
                (p.floorNumber?.let { " on the ${Fmt.ordinal(it).lowercase()}" + (p.totalFloors?.let { t -> " of a $t-storey building" } ?: "") } ?: "") + "."
        val extras = listOfNotNull(
            p.furnishing.ifBlank { null }, p.parking.ifBlank { null }?.takeIf { !it.equals("None", true) }?.let { "$it parking" },
            p.facing.ifBlank { null }?.let { "${it.lowercase()}-facing" }, p.waterSupply.ifBlank { null }, p.electricity.ifBlank { null },
        )
        if (extras.isNotEmpty()) s += "Highlights: ${extras.joinToString(", ")}."
        if (p.amenities.isNotEmpty()) s += "Amenities include ${p.amenities.joinToString(", ").lowercase()}."
        if (p.price > 0) s += if (rent) "Rent is ${Fmt.money(p.price)} per month" + (if (p.deposit > 0) " with a deposit of ${Fmt.money(p.deposit)}." else ".")
        else "Asking price is ${Fmt.money(p.price)}."
        s += "Contact us today to schedule a site visit."
        return s.joinToString(" ")
    }

    /** Ready-to-send follow-up messages. [property] is optional (e.g. the best match for this customer). */
    fun followUps(c: CustomerEntity, status: LeadStatus?, property: PropertyEntity?, agent: String): List<Pair<String, String>> {
        val me = if (agent.isNotBlank()) agent else "your property agent"
        val want = when (c.listingPreference) { ListingType.RENT -> "a rental"; ListingType.SALE -> "a property to buy"; null -> "a property" }
        val where = if (c.preferredLocation.isNotBlank()) " in ${c.preferredLocation}" else ""
        val list = mutableListOf<Pair<String, String>>()
        list += "Check-in" to "Hello ${c.name}, this is $me. Are you still looking for $want$where? I have a few good options and can share photos and details whenever you are ready."
        if (property != null) list += "New matching property" to
            "Hi ${c.name}, a property matching your requirement just became available: ${property.title}${if (property.location.isNotBlank()) " at ${property.location}" else ""}" +
            (if (property.price > 0) " for ${Fmt.money(property.price)}" else "") + ". Shall I send the photos and details?"
        list += "After site visit" to "Hi ${c.name}, thank you for visiting ${property?.title ?: "the property"} today. What did you think? I'm happy to answer questions or arrange another visit."
        list += "Negotiation" to "Hi ${c.name}, I spoke with the owner about ${property?.title ?: "the property"} and can try to work out a good deal. Could we talk today about the final terms?"
        list += "Gentle reminder" to "Hi ${c.name}, just a gentle reminder about our discussion. Please let me know if you'd like to move ahead or see other options."
        val first = when (status) {
            LeadStatus.NEW, LeadStatus.CONTACTED -> "Check-in"
            LeadStatus.INTERESTED -> if (property != null) "New matching property" else "After site visit"
            LeadStatus.NEGOTIATION -> "Negotiation"
            else -> "Gentle reminder"
        }
        return list.sortedBy { if (it.first == first) 0 else 1 }
    }
}
