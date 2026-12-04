package com.estateagent.app.ui.property

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*

private val FURNISHING = listOf("Unfurnished", "Semi-furnished", "Furnished")
private val PARKING = listOf("None", "Two-wheeler", "Four-wheeler", "Both")
private val FACING = listOf("East", "West", "North", "South", "North-East", "North-West", "South-East", "South-West")
private val AMENITIES = listOf("Lift", "Security", "CCTV", "Power backup", "Gym", "Garden", "Clubhouse", "Swimming pool", "Water tank", "Intercom")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PropertyEditScreen(onBack: () -> Unit, vm: PropertyEditViewModel = hiltViewModel()) {
    val media by vm.media.collectAsStateWithLifecycle()
    val f = vm.form
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickMultipleVisualMedia(30)) { vm.addMedia(it) }
    var deleteMediaTarget by remember { mutableStateOf<PropertyMediaEntity?>(null) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "Add property" else "Edit property", onBack) {
                TextButton(enabled = f.title.isNotBlank(), onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.title.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Save property" else "Update property")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading property...")

        FormColumn(pad) {
            SectionCard("Listing & category", Icons.Default.Sell) {
                Text("Listing type", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    ListingType.entries.forEachIndexed { i, t ->
                        SegmentedButton(
                            selected = f.listing == t,
                            onClick = { vm.form = f.copy(listing = t) },
                            shape = SegmentedButtonDefaults.itemShape(i, 2),
                        ) { Text(t.name.lowercase().replaceFirstChar { it.uppercase() }) }
                    }
                }
                Text("Category", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    PropertyCategory.entries.forEachIndexed { i, t ->
                        SegmentedButton(
                            selected = f.category == t,
                            onClick = { vm.form = f.copy(category = t) },
                            shape = SegmentedButtonDefaults.itemShape(i, 2),
                        ) { Text(t.name.lowercase().replaceFirstChar { it.uppercase() }) }
                    }
                }
                ChipRow("Availability", listOf("AVAILABLE", "RENTED", "SOLD"), f.status.name, allowClear = false) {
                    vm.form = f.copy(status = PropertyStatus.valueOf(it))
                }
            }

            SectionCard("Basic details", Icons.Default.Apartment) {
                AppField(
                    label = "Title *",
                    value = f.title,
                    placeholder = "e.g. 2 BHK Flat in Baner",
                    supportingText = if (f.title.isBlank()) "Required to save" else null,
                ) { vm.form = f.copy(title = it) }
                AppField("Description", f.description, lines = 3, placeholder = "Highlights, society details, ideal tenant/buyer...") {
                    vm.form = f.copy(description = it)
                }
            }

            SectionCard("Location & landmarks", Icons.Default.LocationOn) {
                AppField("Location (area / locality)", f.location) { vm.form = f.copy(location = it) }
                AppField("Nearby landmarks", f.landmarks) { vm.form = f.copy(landmarks = it) }
                AppField("Google Maps link", f.mapLink, kb = KeyboardType.Uri, placeholder = "Paste maps.google.com link") {
                    vm.form = f.copy(mapLink = it)
                }
            }

            SectionCard("Pricing", Icons.Default.CurrencyRupee) {
                AppField(
                    if (f.listing == ListingType.RENT) "Rent per month (₹)" else "Sale price (₹)",
                    f.price,
                    kb = KeyboardType.Number,
                ) { vm.form = f.copy(price = it) }
                if (f.listing == ListingType.RENT) {
                    AppField("Security deposit (₹)", f.deposit, kb = KeyboardType.Number) { vm.form = f.copy(deposit = it) }
                }
            }

            SectionCard("Dimensions & layout", Icons.Default.SquareFoot) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppField("Carpet sq.ft.", f.carpet, Modifier.weight(1f), KeyboardType.Decimal) { vm.form = f.copy(carpet = it) }
                    AppField("Built-up sq.ft.", f.builtUp, Modifier.weight(1f), KeyboardType.Decimal) { vm.form = f.copy(builtUp = it) }
                }
                AppField("Plot area sq.ft.", f.plot, kb = KeyboardType.Decimal) { vm.form = f.copy(plot = it) }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppField("Bedrooms", f.bedrooms, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(bedrooms = it) }
                    AppField("Bathrooms", f.bathrooms, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(bathrooms = it) }
                    AppField("Balconies", f.balconies, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(balconies = it) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppField("Floor (0 = G)", f.floor, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(floor = it) }
                    AppField("Total floors", f.totalFloors, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(totalFloors = it) }
                }
            }

            SectionCard("Features & utilities", Icons.Default.AutoAwesome) {
                ChipRow("Furnishing", FURNISHING, f.furnishing) { vm.form = f.copy(furnishing = it) }
                ChipRow("Parking", PARKING, f.parking) { vm.form = f.copy(parking = it) }
                ChipRow("Facing", FACING, f.facing) { vm.form = f.copy(facing = it) }
                Text("Amenities & facilities", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AMENITIES.forEach { a ->
                        val selected = a in f.amenities
                        FilterChip(
                            selected = selected,
                            onClick = { vm.form = f.copy(amenities = if (selected) f.amenities - a else f.amenities + a) },
                            label = { Text(a) },
                            leadingIcon = if (selected) {
                                { Icon(Icons.Default.Check, null, Modifier.size(16.dp)) }
                            } else null,
                            shape = RoundedCornerShape(10.dp),
                        )
                    }
                }
                AppField("Water supply", f.water, placeholder = "e.g. 24 Hrs PMC Water Supply") { vm.form = f.copy(water = it) }
                AppField("Electricity details", f.electricity) { vm.form = f.copy(electricity = it) }
            }

            SectionCard("Photos & videos", Icons.Default.PhotoLibrary) {
                Text(
                    "Tap the star icon on a photo to set it as the cover image.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                OutlinedButton(
                    onClick = { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Icon(Icons.Default.AddPhotoAlternate, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Add photos / videos")
                }
                val shown = media.filter { it.type == MediaType.PHOTO || it.type == MediaType.VIDEO }
                if (shown.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(shown, key = { it.id }) { m ->
                            Box(Modifier.size(112.dp)) {
                                MediaThumb(m, 112.dp, showCoverBadge = true)
                                IconButton(
                                    onClick = { deleteMediaTarget = m },
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(4.dp)
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(Color.Black.copy(alpha = 0.6f)),
                                ) {
                                    Icon(Icons.Default.Close, "Remove", tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                                if (m.type == MediaType.PHOTO) {
                                    IconButton(
                                        onClick = { vm.setCover(m.id) },
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .padding(4.dp)
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(Color.Black.copy(alpha = 0.6f)),
                                    ) {
                                        Icon(
                                            if (m.isCover) Icons.Default.Star else Icons.Default.StarBorder,
                                            "Cover",
                                            tint = if (m.isCover) Color(0xFFFBBF24) else Color.White,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }

    deleteMediaTarget?.let { target ->
        ConfirmDialog(
            title = "Remove media?",
            text = "This photo or video will be deleted from the property.",
            confirmText = "Remove",
            isDestructive = true,
            onConfirm = { vm.removeMedia(target); deleteMediaTarget = null },
            onDismiss = { deleteMediaTarget = null },
        )
    }
}
