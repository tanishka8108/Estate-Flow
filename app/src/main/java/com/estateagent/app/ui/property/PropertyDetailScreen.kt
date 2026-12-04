package com.estateagent.app.ui.property

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImage
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.ui.theme.WhatsAppGreen
import com.estateagent.app.util.Fmt
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.io.File
import javax.inject.Inject

@HiltViewModel
class PropertyDetailViewModel @Inject constructor(
    propertyDao: PropertyDao, mediaDao: MediaDao, savedState: SavedStateHandle,
) : ViewModel() {
    private val id: String = checkNotNull(savedState["id"])
    val property: StateFlow<PropertyEntity?> = propertyDao.observeById(id)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    val media: StateFlow<List<PropertyMediaEntity>> = mediaDao.observe(id)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
private fun SpecTile(icon: ImageVector, value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Column(
            Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
            Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PropertyDetailScreen(
    onBack: () -> Unit, onEdit: (String) -> Unit, onShare: (String) -> Unit,
    vm: PropertyDetailViewModel = hiltViewModel(),
) {
    val p by vm.property.collectAsStateWithLifecycle()
    val media by vm.media.collectAsStateWithLifecycle()
    val ctx = LocalContext.current
    var previewItem by remember { mutableStateOf<PropertyMediaEntity?>(null) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar("Property details", onBack) {
                p?.let {
                    IconButton({ onEdit(it.id) }) { Icon(Icons.Default.Edit, "Edit") }
                }
            }
        },
        bottomBar = {
            p?.let { prop ->
                StickyBottomBar {
                    OutlinedButton(
                        onClick = { onEdit(prop.id) },
                        modifier = Modifier.weight(0.38f),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Edit, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Edit")
                    }
                    Button(
                        onClick = { onShare(prop.id) },
                        modifier = Modifier.weight(0.62f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen),
                    ) {
                        Icon(Icons.Default.Share, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Share on WhatsApp")
                    }
                }
            }
        },
    ) { pad ->
        val prop = p ?: return@Scaffold LoadingBox(pad, "Loading property...")
        val cs = MaterialTheme.colorScheme
        val rent = prop.listingType == ListingType.RENT
        val shown = remember(media) {
            media.filter { it.type == MediaType.PHOTO || it.type == MediaType.VIDEO }
                .sortedByDescending { it.isCover }
        }
        val area = { d: Double? -> d?.let { "${Fmt.num(it)} sq.ft." } ?: "" }

        Column(
            Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Hero Media Carousel
            if (shown.isNotEmpty()) {
                val pagerState = rememberPagerState(pageCount = { shown.size })
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                        .clip(MaterialTheme.shapes.large)
                        .background(cs.surfaceVariant),
                ) {
                    HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                        val item = shown[page]
                        Box(
                            Modifier
                                .fillMaxSize()
                                .clickable { if (item.type == MediaType.PHOTO) previewItem = item },
                            contentAlignment = Alignment.Center,
                        ) {
                            if (item.type == MediaType.PHOTO) {
                                AsyncImage(
                                    model = File(item.localUri),
                                    contentDescription = prop.title,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop,
                                )
                            } else {
                                Box(Modifier.fillMaxSize().background(Color(0xFF1E293B)), contentAlignment = Alignment.Center) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Box(Modifier.size(56.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.55f)), contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.PlayArrow, "Video", tint = Color.White, modifier = Modifier.size(32.dp))
                                        }
                                        Text("Video attachment", style = MaterialTheme.typography.labelMedium, color = Color.White)
                                    }
                                }
                            }
                            if (item.isCover) {
                                Surface(
                                    Modifier.align(Alignment.TopStart).padding(12.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color.Black.copy(alpha = 0.65f),
                                ) {
                                    Row(Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Icon(Icons.Default.Star, null, tint = Color(0xFFFBBF24), modifier = Modifier.size(13.dp))
                                        Text("Cover", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                    Surface(
                        Modifier.align(Alignment.BottomEnd).padding(12.dp),
                        shape = RoundedCornerShape(50),
                        color = Color.Black.copy(alpha = 0.65f),
                    ) {
                        Text(
                            "${pagerState.currentPage + 1} / ${shown.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            // Hero Title, Status & Price Card
            AppCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        StatusPill(if (rent) "FOR RENT" else "FOR SALE", if (rent) Info else cs.primary)
                        StatusPill(
                            prop.status.name.lowercase().replaceFirstChar { it.uppercase() },
                            when (prop.status) {
                                PropertyStatus.AVAILABLE -> Success
                                PropertyStatus.RENTED -> cs.secondary
                                PropertyStatus.SOLD -> Warning
                                PropertyStatus.ARCHIVED -> cs.outline
                            },
                        )
                        StatusPill(prop.category.name.lowercase().replaceFirstChar { it.uppercase() }, cs.onSurfaceVariant)
                    }

                    Text(prop.title, style = MaterialTheme.typography.headlineSmall)

                    if (prop.price > 0) {
                        Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(Fmt.money(prop.price), style = MaterialTheme.typography.headlineMedium, color = cs.primary)
                            if (rent) Text("per month", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant, modifier = Modifier.padding(bottom = 3.dp))
                        }
                        if (rent && prop.deposit > 0) {
                            Text("Security deposit: ${Fmt.money(prop.deposit)}", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                        }
                    }

                    if (prop.location.isNotBlank() || prop.landmarks.isNotBlank()) {
                        HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.5f))
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.LocationOn, null, tint = cs.primary, modifier = Modifier.padding(top = 2.dp).size(18.dp))
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                if (prop.location.isNotBlank()) Text(prop.location, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                if (prop.landmarks.isNotBlank()) Text("Near ${prop.landmarks}", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            }
                        }
                    }

                    if (prop.mapLink.isNotBlank()) {
                        OutlinedButton(
                            onClick = {
                                try {
                                    ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(prop.mapLink.trim())))
                                } catch (_: Exception) {
                                    Toast.makeText(ctx, "Unable to open map link", Toast.LENGTH_SHORT).show()
                                }
                            },
                            shape = RoundedCornerShape(10.dp),
                        ) {
                            Icon(Icons.Default.Map, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Open in Google Maps")
                        }
                    }
                }
            }

            // Quick Key Specs Grid
            val quickSpecs = buildList {
                prop.bedrooms?.let { add(Triple(Icons.Default.Bed, "$it BHK", "Bedrooms")) }
                prop.bathrooms?.let { add(Triple(Icons.Default.Bathtub, "$it", "Bathrooms")) }
                prop.balconies?.let { add(Triple(Icons.Default.Balcony, "$it", "Balconies")) }
                (prop.carpetArea ?: prop.builtUpArea)?.let { add(Triple(Icons.Default.SquareFoot, "${Fmt.num(it)}", "Sq.ft.")) }
                prop.floorNumber?.let {
                    val fStr = if (it == 0) "Ground" else "$it" + (prop.totalFloors?.let { t -> "/$t" } ?: "")
                    add(Triple(Icons.Default.Layers, fStr, "Floor"))
                }
                if (prop.facing.isNotBlank()) add(Triple(Icons.Default.Explore, prop.facing, "Facing"))
            }
            if (quickSpecs.isNotEmpty()) {
                quickSpecs.chunked(3).forEach { row ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { (icon, v, lbl) ->
                            SpecTile(icon, v, lbl, Modifier.weight(1f))
                        }
                        repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }

            // Areas & Configuration
            val areaRows = listOf(
                "Carpet area" to area(prop.carpetArea),
                "Built-up area" to area(prop.builtUpArea),
                "Plot area" to area(prop.plotArea),
                "Floor" to (prop.floorNumber?.let { Fmt.ordinal(it) + (prop.totalFloors?.let { t -> " of $t" } ?: "") } ?: ""),
                "Furnishing" to prop.furnishing,
                "Parking" to prop.parking,
                "Facing" to prop.facing,
            ).filter { it.second.isNotBlank() }

            if (areaRows.isNotEmpty()) {
                SectionCard("Specifications", Icons.Default.Tune) {
                    areaRows.forEach { (k, v) -> InfoRow(k, v) }
                }
            }

            // Utilities & Amenities
            if (prop.amenities.isNotEmpty() || prop.waterSupply.isNotBlank() || prop.electricity.isNotBlank()) {
                SectionCard("Amenities & utilities", Icons.Default.AutoAwesome) {
                    InfoRow("Water supply", prop.waterSupply, Icons.Default.WaterDrop)
                    InfoRow("Electricity", prop.electricity, Icons.Default.Bolt)
                    if (prop.amenities.isNotEmpty()) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            prop.amenities.forEach { amenity ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = cs.primaryContainer.copy(alpha = 0.55f),
                                ) {
                                    Row(
                                        Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    ) {
                                        Icon(Icons.Default.Check, null, tint = cs.primary, modifier = Modifier.size(14.dp))
                                        Text(amenity, style = MaterialTheme.typography.labelMedium, color = cs.onPrimaryContainer)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Description
            if (prop.description.isNotBlank()) {
                SectionCard("Description", Icons.Default.Description) {
                    Text(prop.description, style = MaterialTheme.typography.bodyLarge, color = cs.onSurface)
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }

    // Full-screen photo preview lightbox
    previewItem?.let { item ->
        Dialog(
            onDismissRequest = { previewItem = null },
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            Box(Modifier.fillMaxSize().background(Color.Black)) {
                AsyncImage(
                    model = File(item.localUri),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    contentScale = ContentScale.Fit,
                )
                IconButton(
                    onClick = { previewItem = null },
                    modifier = Modifier.align(Alignment.TopEnd).padding(16.dp).clip(CircleShape).background(Color.Black.copy(alpha = 0.6f)),
                ) {
                    Icon(Icons.Default.Close, "Close preview", tint = Color.White)
                }
            }
        }
    }
}
