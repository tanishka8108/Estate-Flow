package com.estateagent.app.ui.property

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.data.local.ListingType
import com.estateagent.app.data.local.PropertyCategory
import com.estateagent.app.data.local.PropertyEntity
import com.estateagent.app.data.local.PropertyStatus
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.util.Fmt

private enum class PropertyFilter(val label: String) {
    ALL("All"),
    AVAILABLE("Available"),
    RENT("For Rent"),
    SALE("For Sale"),
    RESIDENTIAL("Residential"),
    COMMERCIAL("Commercial"),
    RENTED("Rented"),
    SOLD("Sold"),
}

@Composable
private fun propertyStatusColor(s: PropertyStatus): Color = when (s) {
    PropertyStatus.AVAILABLE -> Success
    PropertyStatus.RENTED -> MaterialTheme.colorScheme.secondary
    PropertyStatus.SOLD -> Warning
    PropertyStatus.ARCHIVED -> MaterialTheme.colorScheme.outline
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PropertyListScreen(onAdd: () -> Unit, onOpen: (String) -> Unit, vm: PropertyViewModel = hiltViewModel()) {
    val list by vm.properties.collectAsStateWithLifecycle()
    val q by vm.query.collectAsStateWithLifecycle()
    var activeFilter by remember { mutableStateOf(PropertyFilter.ALL) }
    var archiveTarget by remember { mutableStateOf<PropertyEntity?>(null) }

    val filtered = remember(list, activeFilter) {
        when (activeFilter) {
            PropertyFilter.ALL -> list
            PropertyFilter.AVAILABLE -> list.filter { it.status == PropertyStatus.AVAILABLE }
            PropertyFilter.RENT -> list.filter { it.listingType == ListingType.RENT }
            PropertyFilter.SALE -> list.filter { it.listingType == ListingType.SALE }
            PropertyFilter.RESIDENTIAL -> list.filter { it.category == PropertyCategory.RESIDENTIAL }
            PropertyFilter.COMMERCIAL -> list.filter { it.category == PropertyCategory.COMMERCIAL }
            PropertyFilter.RENTED -> list.filter { it.status == PropertyStatus.RENTED }
            PropertyFilter.SOLD -> list.filter { it.status == PropertyStatus.SOLD }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Add property") },
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ScreenHeader(
                title = "Properties",
                subtitle = "${filtered.size} ${if (filtered.size == 1) "listing" else "listings"} shown",
            )

            SearchBarField(
                value = q,
                onValueChange = { vm.query.value = it },
                placeholder = "Search title, location, landmark...",
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(PropertyFilter.entries) { f ->
                    FilterChip(
                        selected = activeFilter == f,
                        onClick = { activeFilter = if (activeFilter == f && f != PropertyFilter.ALL) PropertyFilter.ALL else f },
                        label = { Text(f.label) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (filtered.isEmpty()) {
                val hasFilters = q.isNotBlank() || activeFilter != PropertyFilter.ALL
                EmptyState(
                    icon = Icons.Default.Apartment,
                    title = if (hasFilters) "No matching properties" else "No properties yet",
                    subtitle = if (hasFilters) "Try adjusting your search or clearing the active filter."
                    else "Add your first residential or commercial property to start matching and sharing.",
                    actionLabel = if (hasFilters) "Clear filters" else "Add property",
                    onAction = if (hasFilters) {
                        { vm.query.value = ""; activeFilter = PropertyFilter.ALL }
                    } else onAdd,
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 88.dp),
                ) {
                    items(filtered, key = { it.id }) { p ->
                        PropertyListCard(
                            p = p,
                            onOpen = { onOpen(p.id) },
                            onArchive = { archiveTarget = p },
                        )
                    }
                }
            }
        }
    }

    archiveTarget?.let { target ->
        ConfirmDialog(
            title = "Archive property?",
            text = "\"${target.title}\" will be hidden from active listings. Existing deals and history remain intact.",
            confirmText = "Archive",
            isDestructive = true,
            onConfirm = { vm.archive(target.id); archiveTarget = null },
            onDismiss = { archiveTarget = null },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PropertyListCard(
    p: PropertyEntity,
    onOpen: () -> Unit,
    onArchive: () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val isRent = p.listingType == ListingType.RENT
    var menuOpen by remember { mutableStateOf(false) }

    AppCard(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    StatusPill(
                        text = if (isRent) "RENT" else "SALE",
                        color = if (isRent) Info else cs.primary,
                    )
                    StatusPill(
                        text = p.status.name.lowercase().replaceFirstChar { it.uppercase() },
                        color = propertyStatusColor(p.status),
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = cs.surfaceContainer,
                    ) {
                        Text(
                            p.category.name.lowercase().replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelSmall,
                            color = cs.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }

                Box {
                    IconButton(onClick = { menuOpen = true }, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.MoreVert, "More actions", tint = cs.onSurfaceVariant, modifier = Modifier.size(20.dp))
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("Open details") },
                            leadingIcon = { Icon(Icons.AutoMirrored.Filled.OpenInNew, null) },
                            onClick = { menuOpen = false; onOpen() },
                        )
                        DropdownMenuItem(
                            text = { Text("Archive listing", color = cs.error) },
                            leadingIcon = { Icon(Icons.Default.Archive, null, tint = cs.error) },
                            onClick = { menuOpen = false; onArchive() },
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    p.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                val locText = listOf(p.location, p.landmarks).filter { it.isNotBlank() }.joinToString(" • ")
                if (locText.isNotBlank()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.LocationOn, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(15.dp))
                        Text(
                            locText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            val specs = buildList {
                p.bedrooms?.let { add("$it BHK") }
                (p.carpetArea ?: p.builtUpArea)?.let { add("${Fmt.num(it)} sq.ft") }
                p.floorNumber?.let { add(Fmt.ordinal(it)) }
                if (p.furnishing.isNotBlank()) add(p.furnishing)
            }
            if (specs.isNotEmpty()) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    specs.forEach { spec ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = cs.surfaceContainer,
                        ) {
                            Text(
                                spec,
                                style = MaterialTheme.typography.labelMedium,
                                color = cs.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            )
                        }
                    }
                }
            }

            if (p.price > 0) {
                HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.6f))
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            Fmt.money(p.price),
                            style = MaterialTheme.typography.titleLarge,
                            color = cs.primary,
                            fontWeight = FontWeight.Bold,
                        )
                        if (isRent) {
                            Text("/month", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant, modifier = Modifier.padding(bottom = 2.dp))
                        }
                    }
                    if (isRent && p.deposit > 0) {
                        Text(
                            "Deposit ${Fmt.money(p.deposit)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = cs.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
