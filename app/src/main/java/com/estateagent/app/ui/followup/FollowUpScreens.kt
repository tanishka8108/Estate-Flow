package com.estateagent.app.ui.followup

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.reminders.ReminderScheduler
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.DefaultCardBorder
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.ui.theme.WhatsAppGreen
import com.estateagent.app.util.Contact
import com.estateagent.app.util.formatDateTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FollowUpListViewModel @Inject constructor(
    private val dao: FollowUpDao, private val reminders: ReminderScheduler,
) : ViewModel() {
    val rows: StateFlow<List<FollowUpRow>> = dao.observeRows()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun complete(f: FollowUpEntity, outcome: String) {
        viewModelScope.launch {
            val notes = if (outcome.isBlank()) f.notes else (f.notes + "\nOutcome: " + outcome.trim()).trim()
            dao.upsert(f.copy(status = FollowUpStatus.DONE, completedAt = now(), notes = notes, updatedAt = now(), syncStatus = SyncStatus.PENDING))
            reminders.cancelFollowUp(f.id)
        }
    }
}

private enum class FollowUpFilter(val label: String) {
    ALL("All"),
    OVERDUE("Overdue"),
    PENDING("Pending"),
    DONE("Completed"),
}

@Composable
fun FollowUpListScreen(onBack: () -> Unit, onAdd: () -> Unit, onOpen: (String) -> Unit, vm: FollowUpListViewModel = hiltViewModel()) {
    val rows by vm.rows.collectAsStateWithLifecycle()
    val ctx = LocalContext.current
    val nowMs = remember { System.currentTimeMillis() }
    var filter by remember { mutableStateOf(FollowUpFilter.ALL) }
    var doneFor by remember { mutableStateOf<FollowUpEntity?>(null) }
    var outcome by remember { mutableStateOf("") }

    val filtered = remember(rows, filter, nowMs) {
        when (filter) {
            FollowUpFilter.ALL -> rows
            FollowUpFilter.OVERDUE -> rows.filter { it.followUp.status == FollowUpStatus.PENDING && it.followUp.dueAt < nowMs }
            FollowUpFilter.PENDING -> rows.filter { it.followUp.status == FollowUpStatus.PENDING }
            FollowUpFilter.DONE -> rows.filter { it.followUp.status == FollowUpStatus.DONE }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Follow-ups", onBack) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Add follow-up") },
            )
        },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                items(FollowUpFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = if (filter == f && f != FollowUpFilter.ALL) FollowUpFilter.ALL else f },
                        label = { Text(f.label) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (filtered.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.NotificationsActive,
                    title = if (filter == FollowUpFilter.ALL) "No follow-ups yet" else "No ${filter.label.lowercase()} follow-ups",
                    subtitle = "Schedule follow-up reminders for leads and clients so no opportunity slips.",
                    actionLabel = if (filter == FollowUpFilter.ALL) "Schedule follow-up" else "Show all",
                    onAction = if (filter == FollowUpFilter.ALL) onAdd else { { filter = FollowUpFilter.ALL } },
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(filtered, key = { it.followUp.id }) { r ->
                        val f = r.followUp
                        val cs = MaterialTheme.colorScheme
                        val pending = f.status == FollowUpStatus.PENDING
                        val overdue = pending && f.dueAt < nowMs
                        val border = if (overdue) BorderStroke(1.2.dp, cs.error.copy(alpha = 0.45f)) else DefaultCardBorder

                        AppCard(onClick = { onOpen(f.id) }, modifier = Modifier.fillMaxWidth(), border = border) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                                        InitialAvatar(r.customerName ?: "C", size = 38.dp)
                                        Column {
                                            Text(r.customerName ?: "Customer", style = MaterialTheme.typography.titleMedium)
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Icon(
                                                    Icons.Default.Schedule,
                                                    null,
                                                    tint = if (overdue) cs.error else cs.onSurfaceVariant,
                                                    modifier = Modifier.size(14.dp),
                                                )
                                                Text(
                                                    formatDateTime(f.dueAt),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    fontWeight = if (overdue) FontWeight.SemiBold else FontWeight.Normal,
                                                    color = if (overdue) cs.error else cs.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                    StatusPill(
                                        text = when {
                                            overdue -> "OVERDUE"
                                            f.status == FollowUpStatus.DONE -> "DONE"
                                            f.status == FollowUpStatus.CANCELLED -> "CANCELLED"
                                            else -> "PENDING"
                                        },
                                        color = when {
                                            overdue -> cs.error
                                            f.status == FollowUpStatus.DONE -> Success
                                            f.status == FollowUpStatus.CANCELLED -> cs.outline
                                            else -> Warning
                                        },
                                    )
                                }

                                if (f.notes.isNotBlank()) {
                                    Text(f.notes, style = MaterialTheme.typography.bodyMedium, color = cs.onSurface)
                                }

                                if (pending) {
                                    HorizontalDivider(color = cs.outlineVariant.copy(alpha = 0.5f))
                                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                        FilledTonalButton(
                                            onClick = { doneFor = f; outcome = "" },
                                            shape = RoundedCornerShape(10.dp),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                        ) {
                                            Icon(Icons.Default.Check, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Mark done")
                                        }
                                        val phone = r.customerPhone.orEmpty()
                                        if (phone.isNotBlank()) {
                                            Row {
                                                IconButton({ Contact.call(ctx, phone) }) {
                                                    Icon(Icons.Default.Call, "Call", tint = cs.primary)
                                                }
                                                IconButton({ Contact.whatsApp(ctx, phone) }) {
                                                    Icon(Icons.AutoMirrored.Filled.Chat, "WhatsApp", tint = WhatsAppGreen)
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

    doneFor?.let { f ->
        AlertDialog(
            onDismissRequest = { doneFor = null },
            title = { Text("Mark follow-up done") },
            text = {
                AppField(
                    label = "Outcome / summary (optional)",
                    value = outcome,
                    lines = 3,
                    placeholder = "e.g. Client requested site visit on Saturday",
                ) { outcome = it }
            },
            confirmButton = {
                Button({ vm.complete(f, outcome); doneFor = null }) { Text("Complete") }
            },
            dismissButton = { TextButton({ doneFor = null }) { Text("Cancel") } },
        )
    }
}

data class FollowUpForm(val customerId: String? = null, val dueAt: Long? = null, val notes: String = "")

@HiltViewModel
class FollowUpEditViewModel @Inject constructor(
    private val dao: FollowUpDao, customerDao: CustomerDao,
    private val reminders: ReminderScheduler, savedState: SavedStateHandle,
) : ViewModel() {
    private val argId = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    private val fuId = if (isNew) newId() else argId
    private var base: FollowUpEntity? = null
    var form by mutableStateOf(FollowUpForm(customerId = savedState.get<String>("customerId")))
    var loaded by mutableStateOf(isNew)
    val customers = customerDao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        if (!isNew) viewModelScope.launch {
            dao.getById(argId)?.let { base = it; form = FollowUpForm(it.customerId, it.dueAt, it.notes) }
            loaded = true
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            val f = form
            val cid = f.customerId ?: return@launch
            val due = f.dueAt ?: return@launch
            val fu = (base ?: FollowUpEntity(id = fuId, customerId = cid, dueAt = due)).copy(
                customerId = cid, dueAt = due, notes = f.notes.trim(), updatedAt = now(), syncStatus = SyncStatus.PENDING,
            )
            dao.upsert(fu)
            if (fu.status == FollowUpStatus.PENDING)
                reminders.scheduleFollowUp(fu, customers.value.firstOrNull { it.id == cid }?.name ?: "Customer")
            onDone()
        }
    }
}

@Composable
fun FollowUpEditScreen(onBack: () -> Unit, vm: FollowUpEditViewModel = hiltViewModel()) {
    val f = vm.form
    val customers by vm.customers.collectAsStateWithLifecycle()

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "Schedule follow-up" else "Edit follow-up", onBack) {
                TextButton(enabled = f.customerId != null && f.dueAt != null, onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.customerId != null && f.dueAt != null,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Schedule follow-up" else "Update follow-up")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading follow-up...")
        FormColumn(pad) {
            SectionCard("Reminder details", Icons.Default.NotificationsActive) {
                PickerField(
                    label = "Customer *",
                    selectedText = customers.firstOrNull { it.id == f.customerId }?.name,
                    items = customers,
                    itemText = { "${it.name} ${it.phone}" },
                    leadingIcon = Icons.Default.Person,
                ) { vm.form = f.copy(customerId = it.id) }
                DateTimeField("Remind me at *", f.dueAt, { vm.form = f.copy(dueAt = it) })
                AppField("Notes", f.notes, lines = 4, placeholder = "What to discuss on the call...") { vm.form = f.copy(notes = it) }
            }
            NoticeBanner("You'll receive a notification at the chosen time (delivery may vary by a few minutes based on device battery settings).")
            Spacer(Modifier.height(12.dp))
        }
    }
}
