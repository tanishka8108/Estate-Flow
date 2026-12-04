package com.estateagent.app.ui.visit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Notes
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
class VisitListViewModel @Inject constructor(
    private val dao: SiteVisitDao, private val reminders: ReminderScheduler,
) : ViewModel() {
    val rows: StateFlow<List<VisitRow>> = dao.observeRows(System.currentTimeMillis())
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun setStatus(v: SiteVisitEntity, status: VisitStatus) {
        viewModelScope.launch {
            dao.upsert(v.copy(status = status, updatedAt = now(), syncStatus = SyncStatus.PENDING))
            reminders.cancelVisit(v.id)
        }
    }
}

private enum class VisitFilter(val label: String) {
    ALL("All"),
    UPCOMING("Upcoming"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled"),
}

@Composable
private fun visitColor(s: VisitStatus): Color = when (s) {
    VisitStatus.SCHEDULED -> Info
    VisitStatus.RESCHEDULED -> Warning
    VisitStatus.COMPLETED -> Success
    VisitStatus.CANCELLED -> MaterialTheme.colorScheme.error
}

@Composable
fun VisitListScreen(onBack: () -> Unit, onAdd: () -> Unit, onOpen: (String) -> Unit, vm: VisitListViewModel = hiltViewModel()) {
    val rows by vm.rows.collectAsStateWithLifecycle()
    var filter by remember { mutableStateOf(VisitFilter.ALL) }
    var cancelTarget by remember { mutableStateOf<SiteVisitEntity?>(null) }

    val filtered = remember(rows, filter) {
        when (filter) {
            VisitFilter.ALL -> rows
            VisitFilter.UPCOMING -> rows.filter { it.visit.status == VisitStatus.SCHEDULED || it.visit.status == VisitStatus.RESCHEDULED }
            VisitFilter.COMPLETED -> rows.filter { it.visit.status == VisitStatus.COMPLETED }
            VisitFilter.CANCELLED -> rows.filter { it.visit.status == VisitStatus.CANCELLED }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Site visits", onBack) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.Event, null) },
                text = { Text("Schedule visit") },
            )
        },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                items(VisitFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = if (filter == f && f != VisitFilter.ALL) VisitFilter.ALL else f },
                        label = { Text(f.label) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (filtered.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.Event,
                    title = if (filter == VisitFilter.ALL) "No site visits scheduled" else "No ${filter.label.lowercase()} visits",
                    subtitle = "Schedule property tours with customers and capture post-visit feedback.",
                    actionLabel = if (filter == VisitFilter.ALL) "Schedule visit" else "Show all",
                    onAction = if (filter == VisitFilter.ALL) onAdd else { { filter = VisitFilter.ALL } },
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(filtered, key = { it.visit.id }) { r ->
                        val v = r.visit
                        val cs = MaterialTheme.colorScheme
                        val open = v.status == VisitStatus.SCHEDULED || v.status == VisitStatus.RESCHEDULED

                        AppCard(onClick = { onOpen(v.id) }, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                                        IconBadge(Icons.Default.Event, visitColor(v.status), size = 38.dp)
                                        Column {
                                            Text(r.customerName ?: "Customer", style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            Text(r.propertyTitle ?: "Property", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                    StatusPill(v.status.name, visitColor(v.status))
                                }

                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Default.Schedule, null, tint = cs.primary, modifier = Modifier.size(15.dp))
                                    Text(formatDateTime(v.scheduledAt), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                }

                                if (v.meetingLocation.isNotBlank()) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Default.LocationOn, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(15.dp))
                                        Text("Meet at: ${v.meetingLocation}", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                    }
                                }

                                if (v.feedback.isNotBlank()) {
                                    Surface(shape = RoundedCornerShape(8.dp), color = cs.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                                        Text(
                                            "Feedback: ${v.feedback}",
                                            style = MaterialTheme.typography.bodySmall,
                                            modifier = Modifier.padding(10.dp),
                                        )
                                    }
                                }

                                if (open) {
                                    HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.5f))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        FilledTonalButton(
                                            onClick = { vm.setStatus(v, VisitStatus.COMPLETED) },
                                            shape = RoundedCornerShape(10.dp),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                        ) {
                                            Icon(Icons.Default.Check, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Mark completed")
                                        }
                                        TextButton(
                                            onClick = { cancelTarget = v },
                                            colors = ButtonDefaults.textButtonColors(contentColor = cs.error),
                                        ) { Text("Cancel visit") }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    cancelTarget?.let { target ->
        ConfirmDialog(
            title = "Cancel site visit?",
            text = "This will mark the visit as cancelled and remove its scheduled reminder.",
            confirmText = "Cancel visit",
            isDestructive = true,
            onConfirm = { vm.setStatus(target, VisitStatus.CANCELLED); cancelTarget = null },
            onDismiss = { cancelTarget = null },
        )
    }
}

data class VisitForm(
    val customerId: String? = null, val propertyId: String? = null, val scheduledAt: Long? = null,
    val meetingLocation: String = "", val status: VisitStatus = VisitStatus.SCHEDULED, val feedback: String = "",
)

@HiltViewModel
class VisitEditViewModel @Inject constructor(
    private val dao: SiteVisitDao, customerDao: CustomerDao, propertyDao: PropertyDao,
    private val reminders: ReminderScheduler, savedState: SavedStateHandle,
) : ViewModel() {
    private val argId = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    private val visitId = if (isNew) newId() else argId
    private var base: SiteVisitEntity? = null
    var form by mutableStateOf(VisitForm(customerId = savedState.get<String>("customerId"), propertyId = savedState.get<String>("propertyId")))
    var loaded by mutableStateOf(isNew)
    val customers = customerDao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val properties = propertyDao.observe("").stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        if (!isNew) viewModelScope.launch {
            dao.getById(argId)?.let {
                base = it
                form = VisitForm(it.customerId, it.propertyId, it.scheduledAt, it.meetingLocation, it.status, it.feedback)
            }
            loaded = true
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            val f = form
            val cid = f.customerId ?: return@launch
            val pid = f.propertyId ?: return@launch
            val at = f.scheduledAt ?: return@launch
            val b = base
            var status = f.status
            if (b != null && b.scheduledAt != at && status == VisitStatus.SCHEDULED) status = VisitStatus.RESCHEDULED
            val v = (b ?: SiteVisitEntity(id = visitId, customerId = cid, propertyId = pid, scheduledAt = at)).copy(
                customerId = cid, propertyId = pid, scheduledAt = at, meetingLocation = f.meetingLocation.trim(),
                status = status, feedback = f.feedback.trim(), updatedAt = now(), syncStatus = SyncStatus.PENDING,
            )
            dao.upsert(v)
            if (status == VisitStatus.SCHEDULED || status == VisitStatus.RESCHEDULED)
                reminders.scheduleVisit(v, customers.value.firstOrNull { it.id == cid }?.name ?: "Customer",
                    properties.value.firstOrNull { it.id == pid }?.title ?: "Property")
            else reminders.cancelVisit(v.id)
            onDone()
        }
    }
}

@Composable
fun VisitEditScreen(onBack: () -> Unit, vm: VisitEditViewModel = hiltViewModel()) {
    val f = vm.form
    val customers by vm.customers.collectAsStateWithLifecycle()
    val properties by vm.properties.collectAsStateWithLifecycle()

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "Schedule site visit" else "Edit site visit", onBack) {
                TextButton(enabled = f.customerId != null && f.propertyId != null && f.scheduledAt != null, onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.customerId != null && f.propertyId != null && f.scheduledAt != null,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Schedule visit" else "Update visit")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading site visit...")
        FormColumn(pad) {
            SectionCard("Customer & property", Icons.Default.People) {
                PickerField(
                    label = "Customer *",
                    selectedText = customers.firstOrNull { it.id == f.customerId }?.name,
                    items = customers,
                    itemText = { "${it.name} ${it.phone}" },
                    leadingIcon = Icons.Default.Person,
                ) { vm.form = f.copy(customerId = it.id) }

                PickerField(
                    label = "Property *",
                    selectedText = properties.firstOrNull { it.id == f.propertyId }?.title,
                    items = properties,
                    itemText = { "${it.title} - ${it.location}" },
                    leadingIcon = Icons.Default.Apartment,
                ) { p ->
                    vm.form = f.copy(propertyId = p.id, meetingLocation = f.meetingLocation.ifBlank { p.location })
                }
            }

            SectionCard("Schedule & status", Icons.Default.Event) {
                DateTimeField("Visit time *", f.scheduledAt, { vm.form = f.copy(scheduledAt = it) })
                AppField("Meeting location", f.meetingLocation, leadingIcon = Icons.Default.LocationOn) { vm.form = f.copy(meetingLocation = it) }
                ChipRow("Status", VisitStatus.entries.map { it.name }, f.status.name, allowClear = false) {
                    vm.form = f.copy(status = VisitStatus.valueOf(it))
                }
            }

            SectionCard("Visit notes", Icons.AutoMirrored.Filled.Notes) {
                AppField("Customer feedback / visit notes", f.feedback, lines = 4) { vm.form = f.copy(feedback = it) }
            }

            NoticeBanner("You get a reminder before the visit (customize the lead time in Settings).")
            Spacer(Modifier.height(12.dp))
        }
    }
}
