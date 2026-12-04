package com.estateagent.app.ui.deal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.*
import com.estateagent.app.util.Fmt
import com.estateagent.app.util.formatDateTime

@Composable
private fun statusColor(s: DealStatus): Color = when (s) {
    DealStatus.COMPLETED -> Success
    DealStatus.PENDING -> Warning
    DealStatus.CANCELLED -> MaterialTheme.colorScheme.error
}

private enum class DealFilter(val label: String) {
    ALL("All"),
    PENDING("Pending"),
    COMPLETED("Completed"),
    COLLAB("Collaborative"),
    CANCELLED("Cancelled"),
}

// ---------------- List ----------------
@Composable
fun DealListScreen(onBack: () -> Unit, onAdd: () -> Unit, onOpen: (String) -> Unit, vm: DealListViewModel = hiltViewModel()) {
    val rows by vm.rows.collectAsStateWithLifecycle()
    val done = rows.filter { it.txn.status == DealStatus.COMPLETED }
    var filter by remember { mutableStateOf(DealFilter.ALL) }
    var query by remember { mutableStateOf("") }

    val filtered = remember(rows, filter, query) {
        val q = query.trim()
        rows.filter { r ->
            val matchesFilter = when (filter) {
                DealFilter.ALL -> true
                DealFilter.PENDING -> r.txn.status == DealStatus.PENDING
                DealFilter.COMPLETED -> r.txn.status == DealStatus.COMPLETED
                DealFilter.COLLAB -> r.txn.isCollaborative
                DealFilter.CANCELLED -> r.txn.status == DealStatus.CANCELLED
            }
            val matchesQuery = q.isEmpty() ||
                (r.propertyTitle?.contains(q, true) == true) ||
                (r.customerName?.contains(q, true) == true)
            matchesFilter && matchesQuery
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Deals & commissions", onBack) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAdd,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("New deal") },
            )
        },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Spacer(Modifier.height(2.dp))
            // Summary Hero Card
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(Color(0xFF1E3A8A), Color(0xFF1D4ED8))),
                            shape = MaterialTheme.shapes.large,
                        )
                        .padding(16.dp),
                ) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(0.8f)) {
                            Text("Completed", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.8f))
                            Text("${done.size}", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                        }
                        Column(Modifier.weight(1.1f)) {
                            Text("Deal value", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.8f))
                            Text(Fmt.money(done.sumOf { it.txn.dealAmount }), style = MaterialTheme.typography.titleLarge, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Column(Modifier.weight(1.1f)) {
                            Text("Brokerage", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.8f))
                            Text(Fmt.money(done.sumOf { it.txn.totalCommission }), style = MaterialTheme.typography.titleLarge, color = Color(0xFFBBF7D0), maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }

            SearchBarField(query, { query = it }, "Search property or customer...")

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(DealFilter.entries) { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { filter = if (filter == f && f != DealFilter.ALL) DealFilter.ALL else f },
                        label = { Text(f.label) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }

            if (filtered.isEmpty()) {
                val hasFilters = filter != DealFilter.ALL || query.isNotBlank()
                EmptyState(
                    icon = Icons.Default.Handshake,
                    title = if (hasFilters) "No matching deals" else "No deals recorded yet",
                    subtitle = if (hasFilters) "Try clearing your search or filter selection."
                    else "Record closed or pending deals and split commissions with partner agents.",
                    actionLabel = if (hasFilters) "Clear filters" else "New deal",
                    onAction = if (hasFilters) { { filter = DealFilter.ALL; query = "" } } else onAdd,
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 88.dp)) {
                    items(filtered, key = { it.txn.id }) { r ->
                        val t = r.txn
                        val cs = MaterialTheme.colorScheme
                        AppCard(onClick = { onOpen(t.id) }, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        r.propertyTitle ?: "Property",
                                        Modifier.weight(1f),
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    StatusPill(t.status.name, statusColor(t.status))
                                }
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Default.Person, null, tint = cs.onSurfaceVariant, modifier = Modifier.size(15.dp))
                                    Text(r.customerName ?: "Customer", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                                }
                                HorizontalDivider(color = SubtleDivider)
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Column {
                                        Text("${t.dealType} value", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                                        Text(Fmt.money(t.dealAmount), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text("Commission", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                                        Text(Fmt.money(t.totalCommission), style = MaterialTheme.typography.titleSmall, color = cs.primary, fontWeight = FontWeight.Bold)
                                    }
                                }
                                if (t.isCollaborative) {
                                    StatusPill("Collaborative split", cs.secondary, icon = Icons.Default.Groups)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ---------------- Edit ----------------
@Composable
fun DealEditScreen(onBack: () -> Unit, vm: DealEditViewModel = hiltViewModel()) {
    val f = vm.form
    val customers by vm.customers.collectAsStateWithLifecycle()
    val properties by vm.properties.collectAsStateWithLifecycle()

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            AppTopBar(if (vm.isNew) "New deal" else "Edit deal", onBack) {
                TextButton(enabled = f.propertyId != null && f.customerId != null, onClick = { vm.save(onBack) }) { Text("Save") }
            }
        },
        bottomBar = {
            if (vm.loaded) {
                StickyBottomBar {
                    Button(
                        onClick = { vm.save(onBack) },
                        enabled = f.propertyId != null && f.customerId != null,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (vm.isNew) "Save deal" else "Update deal")
                    }
                }
            }
        },
    ) { pad ->
        if (!vm.loaded) return@Scaffold LoadingBox(pad, "Loading deal...")

        FormColumn(pad) {
            vm.error?.let { NoticeBanner(it, isError = true) }

            SectionCard("Property & customer", Icons.Default.Handshake) {
                PickerField(
                    label = "Property *",
                    selectedText = properties.firstOrNull { it.id == f.propertyId }?.title,
                    items = properties,
                    itemText = { "${it.title} - ${it.location}" },
                    leadingIcon = Icons.Default.Apartment,
                ) { p ->
                    vm.form = f.copy(propertyId = p.id, dealType = p.listingType, amount = f.amount.ifBlank { if (p.price > 0) Fmt.num(p.price) else "" })
                }
                PickerField(
                    label = "Customer *",
                    selectedText = customers.firstOrNull { it.id == f.customerId }?.name,
                    items = customers,
                    itemText = { "${it.name} ${it.phone}" },
                    leadingIcon = Icons.Default.Person,
                ) { vm.form = f.copy(customerId = it.id) }
            }

            SectionCard("Financial terms", Icons.Default.CurrencyRupee) {
                ChipRow("Deal type", ListingType.entries.map { it.name }, f.dealType.name, allowClear = false) {
                    vm.form = f.copy(dealType = ListingType.valueOf(it))
                }
                AppField(
                    if (f.dealType == ListingType.RENT) "Agreed monthly rent (₹)" else "Final sale price (₹)",
                    f.amount,
                    kb = KeyboardType.Number,
                ) { vm.form = f.copy(amount = it) }
                AppField("Total brokerage / commission (₹)", f.commission, kb = KeyboardType.Number) {
                    vm.form = f.copy(commission = it)
                }
                DateTimeField("Transaction date", f.date, { vm.form = f.copy(date = it) })
            }

            SectionCard("Status & collaboration", Icons.Default.Groups) {
                ChipRow("Status", DealStatus.entries.map { it.name }, f.status.name, allowClear = false) {
                    vm.form = f.copy(status = DealStatus.valueOf(it))
                }
                if (f.status == DealStatus.COMPLETED) {
                    NoticeBanner("Completing this deal marks the property as ${if (f.dealType == ListingType.RENT) "Rented" else "Sold"}.")
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Collaborative deal", style = MaterialTheme.typography.titleSmall)
                            Text("Split brokerage with partner agents", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(f.collaborative, { vm.form = f.copy(collaborative = it) })
                    }
                }
                AppField("Notes", f.notes, lines = 3) { vm.form = f.copy(notes = it) }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

// ---------------- Detail ----------------
private val ROLES = listOf("Listing agent", "Buyer's agent", "Referral", "Co-broker", "Other")
private class AgentTarget(val agent: CollaboratingAgentEntity?, val alloc: CommissionAllocationEntity?)
private class PayTarget(val agent: CollaboratingAgentEntity, val alloc: CommissionAllocationEntity, val balance: Double)

@Composable
fun DealDetailScreen(onBack: () -> Unit, onEdit: (String) -> Unit, vm: DealDetailViewModel = hiltViewModel()) {
    val deal by vm.deal.collectAsStateWithLifecycle()
    val agents by vm.agents.collectAsStateWithLifecycle()
    val allocations by vm.allocations.collectAsStateWithLifecycle()
    val payments by vm.payments.collectAsStateWithLifecycle()
    val history by vm.history.collectAsStateWithLifecycle()
    var agentDialog by remember { mutableStateOf<AgentTarget?>(null) }
    var payDialog by remember { mutableStateOf<PayTarget?>(null) }
    var removeTarget by remember { mutableStateOf<Pair<CollaboratingAgentEntity, CommissionAllocationEntity?>?>(null) }
    var notice by remember { mutableStateOf<String?>(null) }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Deal details", onBack) { deal?.let { IconButton({ onEdit(it.txn.id) }) { Icon(Icons.Default.Edit, "Edit") } } } },
    ) { pad ->
        val row = deal ?: return@Scaffold LoadingBox(pad, "Loading deal...")
        val cs = MaterialTheme.colorScheme
        val t = row.txn
        val allocated = allocations.sumOf { it.amount }
        val remaining = t.totalCommission - allocated

        FormColumn(pad) {
            notice?.let { NoticeBanner(it, isError = true, onDismiss = { notice = null }) }

            // Header Card
            AppCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(row.propertyTitle ?: "Property", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
                        StatusPill(t.status.name, statusColor(t.status))
                    }
                    InfoRow("Customer", row.customerName ?: "", Icons.Default.Person)
                    InfoRow("Deal type", t.dealType.name, Icons.Default.Sell)
                    InfoRow(if (t.dealType == ListingType.RENT) "Monthly rent" else "Sale price", Fmt.money(t.dealAmount), Icons.Default.CurrencyRupee)
                    InfoRow("Total commission", Fmt.money(t.totalCommission), Icons.Default.AccountBalanceWallet)
                    InfoRow("Transaction date", formatDateTime(t.transactionDate), Icons.Default.Event)
                    InfoRow("Notes", t.notes, Icons.AutoMirrored.Filled.Notes)
                }
            }

            if (!t.isCollaborative) {
                NoticeBanner("Individual deal: the full commission of ${Fmt.money(t.totalCommission)} belongs to you.", isSuccess = true)
            } else {
                // Commission Split Summary Card
                val ok = kotlin.math.abs(remaining) <= 0.5
                val progress = if (t.totalCommission > 0) (allocated / t.totalCommission).toFloat().coerceIn(0f, 1f) else 0f
                SectionCard("Commission split", Icons.Default.Groups) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (ok) SuccessContainer else WarningContainer,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    "Allocated ${Fmt.money(allocated)} of ${Fmt.money(t.totalCommission)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (ok) Success else Warning,
                                )
                                Text("${agents.size} agent(s)", style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
                            }
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                                color = if (ok) Success else Warning,
                                trackColor = Color.White.copy(alpha = 0.7f),
                            )
                            Text(
                                when {
                                    ok -> "Fully allocated"
                                    remaining > 0 -> "${Fmt.money(remaining)} still unallocated"
                                    else -> "Over-allocated by ${Fmt.money(-remaining)}"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (ok) Success else Warning,
                            )
                        }
                    }

                    if (t.totalCommission <= 0) {
                        NoticeBanner("Set the total commission first (Edit deal) so agent shares can be calculated.")
                    }

                    agents.forEach { a ->
                        val alloc = allocations.firstOrNull { it.agentId == a.id }
                        val paid = alloc?.let { al -> payments.filter { it.allocationId == al.id }.sumOf { it.amount } } ?: 0.0
                        val balance = (alloc?.amount ?: 0.0) - paid
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = cs.surfaceContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    InitialAvatar(a.name, size = 38.dp)
                                    Column(Modifier.weight(1f)) {
                                        Text(a.name, style = MaterialTheme.typography.titleMedium)
                                        val sub = listOf(a.role, a.phone).filter { it.isNotBlank() }.joinToString(" • ")
                                        if (sub.isNotBlank()) Text(sub, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                    }
                                    if (a.isOwner) StatusPill("You", cs.primary)
                                    else if (alloc != null) when {
                                        balance <= 0.5 -> StatusPill("Paid", Success)
                                        paid > 0.5 -> StatusPill("Partial", Warning)
                                        else -> StatusPill("Pending", cs.error)
                                    }
                                }

                                if (alloc != null) {
                                    val share = if (alloc.mode == AllocationMode.PERCENT) "${Fmt.num(alloc.value)}% = ${Fmt.money(alloc.amount)}" else "Fixed ${Fmt.money(alloc.amount)}"
                                    Text("Share: $share", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                    if (!a.isOwner) {
                                        val payProg = if (alloc.amount > 0) (paid / alloc.amount).toFloat().coerceIn(0f, 1f) else 0f
                                        LinearProgressIndicator(
                                            progress = { payProg },
                                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)),
                                            color = if (balance <= 0.5) Success else cs.primary,
                                            trackColor = cs.surfaceVariant,
                                        )
                                        Text(
                                            "Paid ${Fmt.money(paid)} • Balance ${Fmt.money(balance.coerceAtLeast(0.0))}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = cs.onSurfaceVariant,
                                        )
                                    }
                                    val agentPayments = payments.filter { it.allocationId == alloc.id }
                                    if (agentPayments.isNotEmpty()) {
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            agentPayments.forEach {
                                                Text(
                                                    "• ${Fmt.money(it.amount)} on ${formatDateTime(it.paidAt)}" + if (it.reference.isNotBlank()) " (${it.reference})" else "",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = cs.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    if (!a.isOwner && alloc != null && balance > 0.5) {
                                        FilledTonalButton(
                                            onClick = { payDialog = PayTarget(a, alloc, balance) },
                                            shape = RoundedCornerShape(10.dp),
                                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                        ) { Text("Record payment") }
                                    }
                                    TextButton({ agentDialog = AgentTarget(a, alloc) }) { Text("Edit") }
                                    TextButton(
                                        onClick = { removeTarget = a to alloc },
                                        colors = ButtonDefaults.textButtonColors(contentColor = cs.error),
                                    ) { Text("Remove") }
                                }
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { notice = null; agentDialog = AgentTarget(null, null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Icon(Icons.Default.PersonAdd, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Add collaborating agent")
                    }
                }

                SectionCard("Allocation history", Icons.Default.History) {
                    if (history.isEmpty()) {
                        Text("No changes recorded yet.", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                    } else {
                        history.forEachIndexed { idx, h ->
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(h.description, style = MaterialTheme.typography.bodyMedium)
                                Text(formatDateTime(h.createdAt), style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                            }
                            if (idx < history.lastIndex) HorizontalDivider(color = SubtleDivider)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }

        agentDialog?.let { tg ->
            AgentDialog(tg, t.totalCommission, { agentDialog = null }) { name, phone, role, owner, mode, value, report ->
                vm.saveAgent(tg.agent, tg.alloc, name, phone, role, owner, mode, value, report)
            }
        }
        payDialog?.let { tg ->
            PaymentDialog(tg, { payDialog = null }) { amount, ref, at, report ->
                vm.addPayment(tg.alloc, tg.agent.name, amount, ref, at, report)
            }
        }
        removeTarget?.let { (agent, alloc) ->
            ConfirmDialog(
                title = "Remove ${agent.name}?",
                text = "This removes the agent and their commission share from this deal.",
                confirmText = "Remove",
                isDestructive = true,
                onConfirm = {
                    vm.removeAgent(agent, alloc) { notice = it }
                    removeTarget = null
                },
                onDismiss = { removeTarget = null },
            )
        }
    }
}

@Composable
private fun AgentDialog(
    target: AgentTarget, total: Double, onDismiss: () -> Unit,
    onSave: (String, String, String, Boolean, AllocationMode, Double, (String?) -> Unit) -> Unit,
) {
    var name by remember { mutableStateOf(target.agent?.name ?: "") }
    var phone by remember { mutableStateOf(target.agent?.phone ?: "") }
    var role by remember { mutableStateOf(target.agent?.role ?: "") }
    var isOwner by remember { mutableStateOf(target.agent?.isOwner ?: false) }
    var mode by remember { mutableStateOf(target.alloc?.mode ?: AllocationMode.PERCENT) }
    var value by remember { mutableStateOf(target.alloc?.value?.let { Fmt.num(it) } ?: "") }
    var err by remember { mutableStateOf<String?>(null) }
    val preview = value.toDoubleOrNull()?.let { if (mode == AllocationMode.PERCENT) it / 100 * total else it }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (target.agent == null) "Add agent" else "Edit agent") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("This is me (owner share)", Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        Switch(isOwner, { isOwner = it })
                    }
                }
                AppField("Name", name) { name = it }
                AppField("Phone", phone, kb = KeyboardType.Phone) { phone = it }
                ChipRow("Role", ROLES, role) { role = it }
                ChipRow(
                    "Share type",
                    listOf("Percentage (%)", "Fixed amount (₹)"),
                    if (mode == AllocationMode.PERCENT) "Percentage (%)" else "Fixed amount (₹)",
                    allowClear = false,
                ) {
                    mode = if (it.startsWith("Percentage")) AllocationMode.PERCENT else AllocationMode.FIXED
                }
                AppField(if (mode == AllocationMode.PERCENT) "Percent" else "Amount (₹)", value, kb = KeyboardType.Decimal) { value = it }
                preview?.let {
                    Text("Calculated share: ${Fmt.money(it)} of ${Fmt.money(total)}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
                err?.let { NoticeBanner(it, isError = true) }
            }
        },
        confirmButton = {
            Button({ onSave(name, phone, role, isOwner, mode, value.toDoubleOrNull() ?: 0.0) { e -> if (e == null) onDismiss() else err = e } }) {
                Text("Save")
            }
        },
        dismissButton = { TextButton(onDismiss) { Text("Cancel") } },
    )
}

@Composable
private fun PaymentDialog(target: PayTarget, onDismiss: () -> Unit, onSave: (Double, String, Long, (String?) -> Unit) -> Unit) {
    var amount by remember { mutableStateOf(Fmt.num(round2(target.balance))) }
    var ref by remember { mutableStateOf("") }
    var at by remember { mutableStateOf(System.currentTimeMillis()) }
    var err by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Payment to ${target.agent.name}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Remaining balance: ${Fmt.money(target.balance)}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                AppField("Amount (₹)", amount, kb = KeyboardType.Decimal) { amount = it }
                AppField("Reference (UPI / cheque / note)", ref) { ref = it }
                DateTimeField("Paid on", at, { at = it })
                err?.let { NoticeBanner(it, isError = true) }
            }
        },
        confirmButton = {
            Button({ onSave(amount.toDoubleOrNull() ?: 0.0, ref, at) { e -> if (e == null) onDismiss() else err = e } }) {
                Text("Save payment")
            }
        },
        dismissButton = { TextButton(onDismiss) { Text("Cancel") } },
    )
}
