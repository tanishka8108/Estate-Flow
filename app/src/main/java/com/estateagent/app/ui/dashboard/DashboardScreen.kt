package com.estateagent.app.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.estateagent.app.ui.common.AppCard
import com.estateagent.app.ui.common.IconBadge
import com.estateagent.app.ui.common.LoadingBox
import com.estateagent.app.ui.common.ScreenHeader
import com.estateagent.app.ui.theme.*
import com.estateagent.app.util.Fmt

@Composable
private fun QuickActionTile(
    label: String,
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit,
) {
    AppCard(
        onClick = onClick,
        modifier = Modifier.widthIn(min = 104.dp),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            IconBadge(icon = icon, tint = tint, size = 38.dp, cornerRadius = 12.dp)
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onClick: (() -> Unit)? = null,
) {
    AppCard(modifier = modifier, onClick = onClick) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                IconBadge(icon = icon, tint = tint, size = 36.dp, cornerRadius = 10.dp)
                if (onClick != null) {
                    Icon(
                        Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(value, style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                if (!subtitle.isNullOrBlank()) {
                    Text(subtitle, style = MaterialTheme.typography.labelSmall, color = tint, maxLines = 1)
                }
            }
        }
    }
}

@Composable
private fun TwoUp(a: @Composable (Modifier) -> Unit, b: @Composable (Modifier) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        a(Modifier.weight(1f))
        b(Modifier.weight(1f))
    }
}

@Composable
private fun LegendItem(label: String, count: Int, color: Color, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(color))
        Text("$label ($count)", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
    }
}

@Composable
fun DashboardScreen(
    onAddProperty: () -> Unit,
    onAddCustomer: () -> Unit,
    onSchedule: () -> Unit,
    onNewDeal: () -> Unit,
    onFollowUps: () -> Unit,
    onVisits: () -> Unit,
    onAssistant: () -> Unit,
    onNotifications: () -> Unit,
    onProperties: () -> Unit = {},
    onCustomers: () -> Unit = {},
    onLeads: () -> Unit = {},
    onDeals: () -> Unit = {},
    vm: DashboardViewModel = hiltViewModel(),
) {
    val s by vm.stats.collectAsStateWithLifecycle()
    val cs = MaterialTheme.colorScheme

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            title = "Dashboard",
            subtitle = "Your real estate workspace at a glance",
            trailing = {
                val badgeCount = s?.followUpsDue ?: 0
                Surface(
                    onClick = onNotifications,
                    shape = CircleShape,
                    color = cs.surface,
                    border = DefaultCardBorder,
                ) {
                    Box(Modifier.padding(10.dp)) {
                        BadgedBox(badge = { if (badgeCount > 0) Badge { Text("$badgeCount") } }) {
                            Icon(Icons.Default.Notifications, "Notifications", tint = cs.onSurface)
                        }
                    }
                }
            },
        )

        // Quick Actions
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Quick actions", style = MaterialTheme.typography.titleSmall, color = cs.onSurfaceVariant)
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickActionTile("Add property", Icons.Default.AddHome, cs.primary, onAddProperty)
                QuickActionTile("Customer", Icons.Default.PersonAdd, cs.secondary, onAddCustomer)
                QuickActionTile("Site visit", Icons.Default.Event, Info, onSchedule)
                QuickActionTile("New deal", Icons.Default.Handshake, cs.tertiary, onNewDeal)
                QuickActionTile("Assistant", Icons.Default.AutoAwesome, Color(0xFF7C3AED), onAssistant)
            }
        }

        val st = s
        if (st == null) {
            LoadingBox(PaddingValues(vertical = 48.dp), "Loading dashboard...")
            return@Column
        }

        // Priority Attention Strip if items need action
        if (st.followUpsDue > 0 || st.upcomingVisits > 0) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Needs attention", style = MaterialTheme.typography.titleSmall, color = cs.onSurfaceVariant)
                if (st.followUpsDue > 0) {
                    Surface(
                        onClick = onFollowUps,
                        shape = MaterialTheme.shapes.medium,
                        color = cs.errorContainer.copy(alpha = 0.7f),
                        border = BorderStroke(1.dp, cs.error.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            IconBadge(Icons.Default.NotificationsActive, cs.error, size = 38.dp)
                            Column(Modifier.weight(1f)) {
                                Text(
                                    "${st.followUpsDue} follow-up${if (st.followUpsDue == 1) "" else "s"} due",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = cs.onErrorContainer,
                                )
                                Text("Tap to call, WhatsApp, or complete", style = MaterialTheme.typography.bodySmall, color = cs.onErrorContainer.copy(alpha = 0.85f))
                            }
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = cs.onErrorContainer)
                        }
                    }
                }
                if (st.upcomingVisits > 0) {
                    Surface(
                        onClick = onVisits,
                        shape = MaterialTheme.shapes.medium,
                        color = InfoContainer.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, Info.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            IconBadge(Icons.Default.Event, Info, size = 38.dp)
                            Column(Modifier.weight(1f)) {
                                Text(
                                    "${st.upcomingVisits} upcoming site visit${if (st.upcomingVisits == 1) "" else "s"}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFF0C4A6E),
                                )
                                Text("View schedule and meeting locations", style = MaterialTheme.typography.bodySmall, color = Color(0xFF0369A1))
                            }
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Info)
                        }
                    }
                }
            }
        }

        // Hero Financial Summary Card
        Card(
            onClick = onDeals,
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(listOf(Color(0xFF1E3A8A), Color(0xFF1D4ED8), Color(0xFF0E7490))),
                        shape = MaterialTheme.shapes.large,
                    )
                    .padding(18.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text("Your commission", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.82f))
                            Spacer(Modifier.height(4.dp))
                            Text(
                                Fmt.money(st.yourCommission),
                                style = MaterialTheme.typography.displaySmall,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.White.copy(alpha = 0.16f),
                        ) {
                            Row(Modifier.padding(horizontal = 10.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text("${st.completedDeals} closed", style = MaterialTheme.typography.labelMedium, color = Color.White)
                                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Color.White, modifier = Modifier.size(16.dp))
                            }
                        }
                    }

                    HorizontalDivider(color = Color.White.copy(alpha = 0.18f))

                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text("Total brokerage", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.75f))
                            Text(Fmt.money(st.totalCommission), style = MaterialTheme.typography.titleMedium, color = Color.White, maxLines = 1)
                        }
                        val pendingPayout = (st.payoutsDue - st.payoutsPaid).coerceAtLeast(0.0)
                        Column(Modifier.weight(1f)) {
                            Text("Payouts pending", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.75f))
                            Text(
                                Fmt.money(pendingPayout),
                                style = MaterialTheme.typography.titleMedium,
                                color = if (pendingPayout > 0.5) Color(0xFFFDE68A) else Color(0xFFBBF7D0),
                                maxLines = 1,
                            )
                        }
                        Column(Modifier.weight(1f)) {
                            Text("Payouts paid", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.75f))
                            Text(Fmt.money(st.payoutsPaid), style = MaterialTheme.typography.titleMedium, color = Color(0xFFBBF7D0), maxLines = 1)
                        }
                    }
                }
            }
        }

        // Properties Portfolio Card with visual proportional breakdown
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Property portfolio", style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = onProperties, contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)) {
                    Text("View all")
                }
            }
            AppCard(onClick = onProperties, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            IconBadge(Icons.Default.Apartment, cs.primary, size = 40.dp)
                            Column {
                                Text("${st.totalProperties}", style = MaterialTheme.typography.headlineSmall)
                                Text("Total active properties", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            }
                        }
                        Text("${st.available} available", style = MaterialTheme.typography.labelLarge, color = Success)
                    }
                    if (st.totalProperties > 0) {
                        val total = st.totalProperties.toFloat().coerceAtLeast(1f)
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(cs.surfaceVariant),
                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            if (st.available > 0) Box(Modifier.weight(st.available / total).fillMaxHeight().background(Success))
                            if (st.rented > 0) Box(Modifier.weight(st.rented / total).fillMaxHeight().background(cs.secondary))
                            if (st.sold > 0) Box(Modifier.weight(st.sold / total).fillMaxHeight().background(cs.tertiary))
                        }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        LegendItem("Available", st.available, Success)
                        LegendItem("Rented", st.rented, cs.secondary)
                        LegendItem("Sold", st.sold, cs.tertiary)
                    }
                }
            }
        }

        // People & Schedule
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("People & pipeline", style = MaterialTheme.typography.titleMedium)
            TwoUp(
                { StatCard("Customers", "${st.customers}", Icons.Default.People, cs.primary, it, onClick = onCustomers) },
                { StatCard("Active leads", "${st.activeLeads}", Icons.Default.TrackChanges, cs.secondary, it, onClick = onLeads) },
            )
            TwoUp(
                { StatCard("Upcoming visits", "${st.upcomingVisits}", Icons.Default.Event, Info, it, onClick = onVisits) },
                {
                    StatCard(
                        "Follow-ups due",
                        "${st.followUpsDue}",
                        Icons.Default.NotificationsActive,
                        if (st.followUpsDue > 0) cs.error else Success,
                        it,
                        subtitle = if (st.followUpsDue > 0) "Action needed" else "All clear",
                        onClick = onFollowUps,
                    )
                },
            )
        }

        // Deals Breakdown
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Deals summary", style = MaterialTheme.typography.titleMedium)
            TwoUp(
                { StatCard("Completed deals", "${st.completedDeals}", Icons.Default.Verified, Success, it, onClick = onDeals) },
                { StatCard("Collaborative", "${st.collaborativeDeals}", Icons.Default.Groups, cs.secondary, it, onClick = onDeals) },
            )
        }

        Spacer(Modifier.height(12.dp))
    }
}
