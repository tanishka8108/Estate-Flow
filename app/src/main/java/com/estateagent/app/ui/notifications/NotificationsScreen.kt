package com.estateagent.app.ui.notifications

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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.util.Fmt
import com.estateagent.app.util.formatDateTime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class NotificationItem(val title: String, val text: String, val severity: Int, val kind: String)

@HiltViewModel
class NotificationsViewModel @Inject constructor(
    followUpDao: FollowUpDao, visitDao: SiteVisitDao, txnDao: TransactionDao, reportDao: ReportDao,
) : ViewModel() {
    val items: StateFlow<List<NotificationItem>> = combine(
        followUpDao.observeRows(), visitDao.observeRows(System.currentTimeMillis()), txnDao.observeRows(), reportDao.observePayouts(),
    ) { fu, vs, tx, po ->
        val now = System.currentTimeMillis()
        val day = 24 * 60 * 60 * 1000L
        val out = mutableListOf<NotificationItem>()
        fu.filter { it.followUp.status == FollowUpStatus.PENDING }.forEach { r ->
            val due = r.followUp.dueAt
            val name = r.customerName ?: "Customer"
            if (due < now) out += NotificationItem("Overdue follow-up: $name", "Was due ${formatDateTime(due)}", 0, "followup")
            else if (due < now + day) out += NotificationItem("Follow-up due soon: $name", formatDateTime(due), 1, "followup")
        }
        vs.filter { (it.visit.status == VisitStatus.SCHEDULED || it.visit.status == VisitStatus.RESCHEDULED) && it.visit.scheduledAt >= now && it.visit.scheduledAt < now + 2 * day }
            .forEach { out += NotificationItem("Site visit: ${it.customerName ?: "Customer"}", "${it.propertyTitle ?: "Property"} • ${formatDateTime(it.visit.scheduledAt)}", 1, "visit") }
        tx.filter { it.txn.status == DealStatus.PENDING }
            .forEach { out += NotificationItem("Pending deal: ${it.propertyTitle ?: "Property"}", "${it.customerName ?: "Customer"} • commission ${Fmt.money(it.txn.totalCommission)}", 2, "deal") }
        po.filter { it.amount - it.paid > 0.5 }
            .forEach { out += NotificationItem("Commission payment pending", "${Fmt.money(it.amount - it.paid)} to ${it.agentName} (${it.propertyTitle ?: "deal"})", 1, "payout") }
        out.sortedBy { it.severity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

private enum class NotificationFilter(val label: String) {
    ALL("All"),
    URGENT("Urgent"),
    UPCOMING("Due & Upcoming"),
}

@Composable
fun NotificationsScreen(onBack: () -> Unit, vm: NotificationsViewModel = hiltViewModel()) {
    val items by vm.items.collectAsStateWithLifecycle()
    var filter by remember { mutableStateOf(NotificationFilter.ALL) }

    val filtered = remember(items, filter) {
        when (filter) {
            NotificationFilter.ALL -> items
            NotificationFilter.URGENT -> items.filter { it.severity == 0 }
            NotificationFilter.UPCOMING -> items.filter { it.severity > 0 }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Notifications", onBack) },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (items.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                    items(NotificationFilter.entries) { f ->
                        FilterChip(
                            selected = filter == f,
                            onClick = { filter = if (filter == f && f != NotificationFilter.ALL) NotificationFilter.ALL else f },
                            label = { Text(f.label) },
                            shape = RoundedCornerShape(10.dp),
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {
                Box(Modifier.fillMaxSize().padding(top = 24.dp)) {
                    EmptyState(
                        icon = Icons.Default.CheckCircle,
                        title = "You're all caught up!",
                        subtitle = if (items.isEmpty()) "No overdue follow-ups, upcoming visits, or pending payouts right now."
                        else "Nothing in this filter category.",
                        actionLabel = if (filter != NotificationFilter.ALL && items.isNotEmpty()) "Show all" else null,
                        onAction = if (filter != NotificationFilter.ALL && items.isNotEmpty()) { { filter = NotificationFilter.ALL } } else null,
                    )
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
                    items(filtered) { n ->
                        val cs = MaterialTheme.colorScheme
                        val color = when (n.severity) {
                            0 -> cs.error
                            1 -> Info
                            else -> Warning
                        }
                        val icon = when (n.kind) {
                            "followup" -> Icons.Default.NotificationsActive
                            "visit" -> Icons.Default.Event
                            "payout" -> Icons.Default.Payments
                            else -> Icons.Default.Description
                        }
                        val tag = when (n.kind) {
                            "followup" -> if (n.severity == 0) "Overdue" else "Follow-up"
                            "visit" -> "Visit"
                            "payout" -> "Payout"
                            else -> "Deal"
                        }
                        AppCard(Modifier.fillMaxWidth()) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                IconBadge(icon, color, size = 40.dp)
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(n.title, style = MaterialTheme.typography.titleSmall)
                                    Text(n.text, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                                }
                                StatusPill(tag, color)
                            }
                        }
                    }
                }
            }
        }
    }
}
