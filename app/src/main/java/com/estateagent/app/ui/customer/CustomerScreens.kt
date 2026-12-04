package com.estateagent.app.ui.customer

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.ui.theme.WhatsAppGreen
import com.estateagent.app.util.*

private enum class CustomerFilter(val label: String) {
    ALL("All"),
    RENT("Looking to Rent"),
    SALE("Looking to Buy"),
    RESIDENTIAL("Residential"),
    COMMERCIAL("Commercial"),
}

@Composable
fun CustomerListScreen(onAdd: () -> Unit, onOpen: (String) -> Unit, vm: CustomerListViewModel = hiltViewModel()) {
    val list by vm.customers.collectAsStateWithLifecycle()
    val q by vm.query.collectAsStateWithLifecycle()
    var filter by remember { mutableStateOf(CustomerFilter.ALL) }
    val ctx = LocalContext.current

    val filtered = remember(list, filter) {
        when (filter) {
            CustomerFilter.ALL -> list
            CustomerFilter.RENT -> list.filter { it.listingPreference == ListingType.RENT }
            CustomerFilter.SALE -> list.filter { it.listingPreference == ListingType.SALE }
            CustomerFilter.RESIDENTIAL -> list.filter { it.preferredType == PropertyCategory.RESIDENTIAL }
            CustomerFilter.COMMERCIAL -> list.filter { it.preferredType == PropertyCategory.COMMERCIAL }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.PersonAdd, null) },
                text = { Text("Add customer") },
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ScreenHeader(
                title = "Customers",
                subtitle = "${filtered.size} ${if (filtered.size == 1) "contact" else "contacts"}",
            )
            SearchBarField(
                value = q,
                onValueChange = { vm.query.value = it },
                placeholder = "Search name, phone, preferred area...",
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(CustomerFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = if (filter == f && f != CustomerFilter.ALL) CustomerFilter.ALL else f },
                        label = { Text(f.label) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (filtered.isEmpty()) {
                val hasFilters = q.isNotBlank() || filter != CustomerFilter.ALL
                EmptyState(
                    icon = Icons.Default.People,
                    title = if (hasFilters) "No matching customers" else "No customers yet",
                    subtitle = if (hasFilters) "Try another name, phone number, or clear the active filter."
                    else "Save buyer and tenant profiles with budget and location preferences.",
                    actionLabel = if (hasFilters) "Clear filters" else "Add customer",
                    onAction = if (hasFilters) {
                        { vm.query.value = ""; filter = CustomerFilter.ALL }
                    } else onAdd,
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(filtered, key = { it.id }) { c ->
                        val cs = MaterialTheme.colorScheme
                        AppCard(onClick = { onOpen(c.id) }, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    InitialAvatar(c.name, size = 44.dp)
                                    Column(Modifier.weight(1f)) {
                                        Text(c.name, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        if (c.phone.isNotBlank()) {
                                            Text(c.phone, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                        }
                                    }
                                    if (c.phone.isNotBlank()) {
                                        IconButton(onClick = { Contact.call(ctx, c.phone) }, modifier = Modifier.size(36.dp)) {
                                            Icon(Icons.Default.Call, "Call", tint = cs.primary, modifier = Modifier.size(19.dp))
                                        }
                                        IconButton(onClick = { Contact.whatsApp(ctx, c.phone) }, modifier = Modifier.size(36.dp)) {
                                            Icon(Icons.AutoMirrored.Filled.Chat, "WhatsApp", tint = WhatsAppGreen, modifier = Modifier.size(19.dp))
                                        }
                                    }
                                }

                                val tags = listOfNotNull(
                                    c.listingPreference?.let { if (it == ListingType.RENT) "Rent" else "Buy" },
                                    c.preferredType?.name?.lowercase()?.replaceFirstChar { ch -> ch.uppercase() },
                                    c.preferredLocation.ifBlank { null },
                                    c.bedroomsRequired?.let { "$it BHK" },
                                    c.budgetMax?.let { "Up to ${Fmt.money(it)}" },
                                )
                                if (tags.isNotEmpty()) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                                        tags.take(3).forEach { tag ->
                                            Surface(shape = RoundedCornerShape(8.dp), color = cs.surfaceContainer) {
                                                Text(
                                                    tag,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = cs.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CustomerEditScreen(onBack: () -> Unit, vm: CustomerEditViewModel = hiltViewModel()) {
    val f = vm.form
    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "Add customer" else "Edit customer", onBack) {
                TextButton(enabled = f.name.isNotBlank(), onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.name.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Save customer" else "Update customer")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading customer...")
        FormColumn(pad) {
            SectionCard("Contact information", Icons.Default.Person) {
                AppField(
                    label = "Full name *",
                    value = f.name,
                    leadingIcon = Icons.Default.Badge,
                    supportingText = if (f.name.isBlank()) "Required to save" else null,
                ) { vm.form = f.copy(name = it) }
                AppField("Phone number", f.phone, kb = KeyboardType.Phone, leadingIcon = Icons.Default.Phone) { vm.form = f.copy(phone = it) }
                AppField("Email address", f.email, kb = KeyboardType.Email, leadingIcon = Icons.Default.Email) { vm.form = f.copy(email = it) }
            }

            SectionCard("Property requirements", Icons.Default.Tune) {
                ChipRow("Looking to", ListingType.entries.map { it.name }, f.listing?.name ?: "") { s ->
                    vm.form = f.copy(listing = ListingType.entries.firstOrNull { it.name == s })
                }
                ChipRow("Preferred property type", PropertyCategory.entries.map { it.name }, f.category?.name ?: "") { s ->
                    vm.form = f.copy(category = PropertyCategory.entries.firstOrNull { it.name == s })
                }
                AppField("Preferred location", f.location, leadingIcon = Icons.Default.LocationOn) { vm.form = f.copy(location = it) }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppField("Budget min (₹)", f.budgetMin, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(budgetMin = it) }
                    AppField("Budget max (₹)", f.budgetMax, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(budgetMax = it) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppField("Bedrooms", f.bedrooms, Modifier.weight(1f), KeyboardType.Number) { vm.form = f.copy(bedrooms = it) }
                    AppField("Area sq.ft.", f.area, Modifier.weight(1f), KeyboardType.Decimal) { vm.form = f.copy(area = it) }
                }
            }

            SectionCard("Notes", Icons.AutoMirrored.Filled.Notes) {
                AppField("Additional preferences or notes", f.notes, lines = 4) { vm.form = f.copy(notes = it) }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomerDetailScreen(
    onBack: () -> Unit, onEdit: (String) -> Unit, onNewLead: (String) -> Unit, onNewFollowUp: (String) -> Unit,
    onNewVisit: (String) -> Unit, onOpenProperty: (String) -> Unit, vm: CustomerDetailViewModel = hiltViewModel(),
) {
    val c by vm.customer.collectAsStateWithLifecycle()
    val leads by vm.leads.collectAsStateWithLifecycle()
    val followUps by vm.followUps.collectAsStateWithLifecycle()
    val visits by vm.visits.collectAsStateWithLifecycle()
    val interested by vm.interested.collectAsStateWithLifecycle()
    val all by vm.allProperties.collectAsStateWithLifecycle()
    val ctx = LocalContext.current

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar("Customer profile", onBack) {
                c?.let { IconButton({ onEdit(it.id) }) { Icon(Icons.Default.Edit, "Edit") } }
            }
        },
    ) { pad ->
        val cust = c ?: return@Scaffold LoadingBox(pad, "Loading profile...")
        val cs = MaterialTheme.colorScheme

        FormColumn(pad) {
            // Profile Hero Card
            AppCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        InitialAvatar(cust.name, size = 56.dp)
                        Column(Modifier.weight(1f)) {
                            Text(cust.name, style = MaterialTheme.typography.headlineSmall)
                            if (cust.phone.isNotBlank()) Text(cust.phone, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                            if (cust.email.isNotBlank()) Text(cust.email, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                        }
                    }

                    if (cust.phone.isNotBlank()) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { Contact.call(ctx, cust.phone) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                Icon(Icons.Default.Call, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Call")
                            }
                            Button(
                                onClick = { Contact.whatsApp(ctx, cust.phone) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen),
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Chat, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("WhatsApp")
                            }
                        }
                    }

                    HorizontalDivider(color = SubtleDivider)

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilledTonalButton(onClick = { onNewLead(cust.id) }, shape = RoundedCornerShape(10.dp), contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)) {
                            Icon(Icons.Default.Add, null, Modifier.size(16.dp)); Spacer(Modifier.width(4.dp)); Text("Lead")
                        }
                        FilledTonalButton(onClick = { onNewFollowUp(cust.id) }, shape = RoundedCornerShape(10.dp), contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)) {
                            Icon(Icons.Default.NotificationsActive, null, Modifier.size(16.dp)); Spacer(Modifier.width(4.dp)); Text("Follow-up")
                        }
                        FilledTonalButton(onClick = { onNewVisit(cust.id) }, shape = RoundedCornerShape(10.dp), contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)) {
                            Icon(Icons.Default.Event, null, Modifier.size(16.dp)); Spacer(Modifier.width(4.dp)); Text("Site visit")
                        }
                    }
                }
            }

            // Requirements Card
            val reqRows = listOf(
                "Looking to" to (cust.listingPreference?.name ?: ""),
                "Property type" to (cust.preferredType?.name ?: ""),
                "Location" to cust.preferredLocation,
                "Budget" to listOfNotNull(cust.budgetMin?.let { Fmt.money(it) }, cust.budgetMax?.let { Fmt.money(it) }).joinToString(" - "),
                "Bedrooms" to (cust.bedroomsRequired?.toString() ?: ""),
                "Area" to (cust.areaRequired?.let { "${Fmt.num(it)} sq.ft." } ?: ""),
                "Notes" to cust.notes,
            ).filter { it.second.isNotBlank() }

            if (reqRows.isNotEmpty()) {
                SectionCard("Requirements", Icons.Default.Tune) {
                    reqRows.forEach { (k, v) -> InfoRow(k, v) }
                }
            }

            // Interested Properties
            SectionCard("Interested properties", Icons.Default.FavoriteBorder) {
                if (interested.isEmpty()) {
                    Text("No properties linked yet.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                } else {
                    interested.forEach { p ->
                        Surface(
                            onClick = { onOpenProperty(p.id) },
                            shape = RoundedCornerShape(12.dp),
                            color = cs.surfaceContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(p.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(
                                        listOf(p.location, if (p.price > 0) Fmt.money(p.price) else "").filter { it.isNotBlank() }.joinToString(" • "),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = cs.onSurfaceVariant,
                                    )
                                }
                                if (cust.phone.isNotBlank()) {
                                    IconButton({
                                        val agent = ctx.getSharedPreferences("agent", Context.MODE_PRIVATE).getString("phone", "") ?: ""
                                        Contact.whatsApp(ctx, cust.phone, buildMessage(p, agent, ""))
                                    }) { Icon(Icons.AutoMirrored.Filled.Chat, "Send details on WhatsApp", tint = WhatsAppGreen) }
                                }
                                IconButton({ vm.removeInterest(p.id) }) {
                                    Icon(Icons.Default.Close, "Remove", tint = cs.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
                PickerField(
                    label = "Add interested property",
                    selectedText = null,
                    items = all.filter { a -> interested.none { it.id == a.id } },
                    itemText = { "${it.title} - ${it.location}" },
                    leadingIcon = Icons.Default.AddHome,
                ) { vm.addInterest(it.id) }
            }

            // Leads
            SectionCard("Leads (${leads.size})", Icons.Default.TrackChanges) {
                if (leads.isEmpty()) {
                    Text("No leads recorded yet.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                } else {
                    leads.forEach { l ->
                        Surface(shape = RoundedCornerShape(10.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    StatusPill(l.status.name, cs.primary)
                                    StatusPill("${l.priority.name} priority", if (l.priority == Priority.HIGH) cs.error else cs.onSurfaceVariant)
                                }
                                if (l.source.isNotBlank()) Text("Source: ${l.source}", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                if (l.notes.isNotBlank()) Text(l.notes, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            // Follow-ups
            SectionCard("Follow-ups (${followUps.size})", Icons.Default.NotificationsActive) {
                if (followUps.isEmpty()) {
                    Text("No follow-ups scheduled.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                } else {
                    followUps.forEach { fu ->
                        Surface(shape = RoundedCornerShape(10.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text(formatDateTime(fu.dueAt), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                                    StatusPill(
                                        fu.status.name,
                                        when (fu.status) {
                                            FollowUpStatus.DONE -> Success
                                            FollowUpStatus.PENDING -> Warning
                                            FollowUpStatus.CANCELLED -> cs.outline
                                        },
                                    )
                                }
                                if (fu.notes.isNotBlank()) Text(fu.notes, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            // Site visits
            SectionCard("Site visits (${visits.size})", Icons.Default.Event) {
                if (visits.isEmpty()) {
                    Text("No site visits scheduled.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                } else {
                    visits.forEach { v ->
                        Surface(shape = RoundedCornerShape(10.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text(formatDateTime(v.scheduledAt), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                                    StatusPill(
                                        v.status.name,
                                        when (v.status) {
                                            VisitStatus.COMPLETED -> Success
                                            VisitStatus.CANCELLED -> cs.error
                                            else -> Info
                                        },
                                    )
                                }
                                if (v.meetingLocation.isNotBlank()) Text("Location: ${v.meetingLocation}", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                if (v.feedback.isNotBlank()) Text("Feedback: ${v.feedback}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}
