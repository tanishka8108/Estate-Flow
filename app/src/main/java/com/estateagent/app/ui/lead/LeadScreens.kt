package com.estateagent.app.ui.lead

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.reminders.ReminderScheduler
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.util.formatDateTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeadListViewModel @Inject constructor(dao: LeadDao) : ViewModel() {
    val filter = MutableStateFlow<LeadStatus?>(null)
    val rows: StateFlow<List<LeadRow>> = combine(dao.observeRows(), filter) { list, f ->
        if (f == null) list else list.filter { it.lead.status == f }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

data class LeadForm(
    val customerId: String? = null, val propertyId: String? = null, val source: String = "",
    val status: LeadStatus = LeadStatus.NEW, val priority: Priority = Priority.MEDIUM,
    val followUpDate: Long? = null, val notes: String = "", val lostReason: String = "",
)

@HiltViewModel
class LeadEditViewModel @Inject constructor(
    private val leadDao: LeadDao, private val followUpDao: FollowUpDao,
    customerDao: CustomerDao, propertyDao: PropertyDao,
    private val reminders: ReminderScheduler, savedState: SavedStateHandle,
) : ViewModel() {
    private val argId = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    private val leadId = if (isNew) newId() else argId
    private var base: LeadEntity? = null
    var form by mutableStateOf(LeadForm(customerId = savedState.get<String>("customerId")))
    var loaded by mutableStateOf(isNew)

    val customers = customerDao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val properties = propertyDao.observe("").stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        if (!isNew) viewModelScope.launch {
            leadDao.getById(argId)?.let { l ->
                base = l
                form = LeadForm(l.customerId, l.propertyId, l.source, l.status, l.priority, l.followUpDate, l.notes, l.lostReason)
            }
            loaded = true
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            val f = form
            val cid = f.customerId ?: return@launch
            val lead = (base ?: LeadEntity(id = leadId, customerId = cid)).copy(
                customerId = cid, propertyId = f.propertyId, source = f.source, status = f.status, priority = f.priority,
                followUpDate = f.followUpDate, notes = f.notes.trim(), lostReason = f.lostReason.trim(),
                updatedAt = now(), syncStatus = SyncStatus.PENDING,
            )
            leadDao.upsert(lead)
            val fd = f.followUpDate
            val open = lead.status != LeadStatus.CONVERTED && lead.status != LeadStatus.LOST
            if (fd != null && fd != base?.followUpDate && open) {
                val fu = FollowUpEntity(customerId = cid, leadId = lead.id, dueAt = fd, notes = "Lead follow-up")
                followUpDao.upsert(fu)
                reminders.scheduleFollowUp(fu, customers.value.firstOrNull { it.id == cid }?.name ?: "Customer")
            }
            onDone()
        }
    }
}

@Composable
private fun leadStageColor(s: LeadStatus): Color = when (s) {
    LeadStatus.NEW -> MaterialTheme.colorScheme.primary
    LeadStatus.CONTACTED -> Info
    LeadStatus.INTERESTED -> MaterialTheme.colorScheme.secondary
    LeadStatus.NEGOTIATION -> Warning
    LeadStatus.CONVERTED -> Success
    LeadStatus.LOST -> MaterialTheme.colorScheme.error
}

@Composable
private fun priorityColor(p: Priority): Color = when (p) {
    Priority.HIGH -> MaterialTheme.colorScheme.error
    Priority.MEDIUM -> Warning
    Priority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant
}

@Composable
fun LeadListScreen(onAdd: () -> Unit, onOpen: (String) -> Unit, vm: LeadListViewModel = hiltViewModel()) {
    val rows by vm.rows.collectAsStateWithLifecycle()
    val filter by vm.filter.collectAsStateWithLifecycle()
    var query by remember { mutableStateOf("") }

    val shown = remember(rows, query) {
        val q = query.trim()
        if (q.isEmpty()) rows
        else rows.filter {
            (it.customerName?.contains(q, true) == true) ||
                (it.propertyTitle?.contains(q, true) == true) ||
                it.lead.source.contains(q, true) ||
                it.lead.notes.contains(q, true)
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Add lead") },
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ScreenHeader(
                title = "Leads",
                subtitle = "${shown.size} ${if (shown.size == 1) "lead" else "leads"} in view",
            )
            SearchBarField(
                value = query,
                onValueChange = { query = it },
                placeholder = "Search customer, property, source...",
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = filter == null,
                        onClick = { vm.filter.value = null },
                        label = { Text("All") },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
                items(LeadStatus.entries) { s ->
                    FilterChip(
                        selected = filter == s,
                        onClick = { vm.filter.value = if (filter == s) null else s },
                        label = { Text(s.name.lowercase().replaceFirstChar { it.uppercase() }) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (shown.isEmpty()) {
                val hasFilters = filter != null || query.isNotBlank()
                EmptyState(
                    icon = Icons.Default.TrackChanges,
                    title = if (hasFilters) "No matching leads" else "No leads yet",
                    subtitle = if (hasFilters) "Try clearing your stage filter or search query."
                    else "Track customer enquiries, interest stages, and scheduled follow-ups.",
                    actionLabel = if (hasFilters) "Clear filters" else "Add lead",
                    onAction = if (hasFilters) {
                        { vm.filter.value = null; query = "" }
                    } else onAdd,
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(shown, key = { it.lead.id }) { r ->
                        val cs = MaterialTheme.colorScheme
                        val name = r.customerName ?: "Unknown customer"
                        AppCard(onClick = { onOpen(r.lead.id) }, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    InitialAvatar(name, size = 40.dp)
                                    Column(Modifier.weight(1f)) {
                                        Text(name, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        r.propertyTitle?.let {
                                            Text(it, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                    StatusPill(r.lead.status.name, leadStageColor(r.lead.status))
                                }

                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    StatusPill("${r.lead.priority.name} priority", priorityColor(r.lead.priority))
                                    if (r.lead.source.isNotBlank()) {
                                        Surface(shape = RoundedCornerShape(8.dp), color = cs.surfaceContainer) {
                                            Text(
                                                r.lead.source,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = cs.onSurfaceVariant,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            )
                                        }
                                    }
                                }

                                r.lead.followUpDate?.let { dt ->
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Default.Schedule, null, tint = cs.primary, modifier = Modifier.size(15.dp))
                                        Text("Follow-up: ${formatDateTime(dt)}", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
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

private val SOURCES = listOf("Walk-in", "Phone call", "WhatsApp", "Referral", "Website / Portal", "Social media", "Other")

@Composable
fun LeadEditScreen(onBack: () -> Unit, vm: LeadEditViewModel = hiltViewModel()) {
    val f = vm.form
    val customers by vm.customers.collectAsStateWithLifecycle()
    val properties by vm.properties.collectAsStateWithLifecycle()

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "Add lead" else "Edit lead", onBack) {
                TextButton(enabled = f.customerId != null, onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.customerId != null,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Save lead" else "Update lead")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading lead...")

        FormColumn(pad) {
            if (customers.isEmpty()) {
                NoticeBanner("Add a customer first, then create a lead for them.", isError = true)
            }

            SectionCard("Customer & property", Icons.Default.Person) {
                PickerField(
                    label = "Customer *",
                    selectedText = customers.firstOrNull { it.id == f.customerId }?.name,
                    items = customers,
                    itemText = { "${it.name} ${it.phone}" },
                    leadingIcon = Icons.Default.Person,
                ) { vm.form = f.copy(customerId = it.id) }

                PickerField(
                    label = "Property (optional)",
                    selectedText = properties.firstOrNull { it.id == f.propertyId }?.title,
                    items = properties,
                    itemText = { "${it.title} - ${it.location}" },
                    leadingIcon = Icons.Default.Apartment,
                ) { vm.form = f.copy(propertyId = it.id) }
            }

            SectionCard("Lead qualification", Icons.Default.TrackChanges) {
                ChipRow("Source", SOURCES, f.source) { vm.form = f.copy(source = it) }
                ChipRow("Stage", LeadStatus.entries.map { it.name }, f.status.name, allowClear = false) {
                    vm.form = f.copy(status = LeadStatus.valueOf(it))
                }
                ChipRow("Priority", Priority.entries.map { it.name }, f.priority.name, allowClear = false) {
                    vm.form = f.copy(priority = Priority.valueOf(it))
                }
                if (f.status == LeadStatus.LOST) {
                    AppField("Reason lost", f.lostReason) { vm.form = f.copy(lostReason = it) }
                }
            }

            SectionCard("Follow-up & notes", Icons.Default.NotificationsActive) {
                DateTimeField(
                    label = "Next follow-up",
                    millis = f.followUpDate,
                    onChange = { vm.form = f.copy(followUpDate = it) },
                    onClear = { vm.form = f.copy(followUpDate = null) },
                )
                Text(
                    "Setting a new follow-up date creates a reminder automatically.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                AppField("Conversation notes", f.notes, lines = 4) { vm.form = f.copy(notes = it) }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
