package com.estateagent.app.ui.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.estateagent.app.ui.common.AppCard
import com.estateagent.app.ui.common.AppLogo
import com.estateagent.app.ui.common.IconBadge
import com.estateagent.app.ui.common.ScreenHeader
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning

@Composable
private fun MenuItem(title: String, subtitle: String, icon: ImageVector, tint: Color, onClick: () -> Unit) {
    ListItem(
        headlineContent = { Text(title, style = MaterialTheme.typography.titleSmall) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        leadingContent = { IconBadge(icon, tint, size = 40.dp, cornerRadius = 11.dp) },
        trailingContent = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = MaterialTheme.colorScheme.outline) },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        modifier = Modifier.clickable(onClick = onClick),
    )
}

@Composable
private fun GroupSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        AppCard(modifier = Modifier.fillMaxWidth(), content = content)
    }
}

@Composable
fun MoreScreen(
    onDeals: () -> Unit, onFollowUps: () -> Unit, onVisits: () -> Unit, onAssistant: () -> Unit,
    onReports: () -> Unit, onNotifications: () -> Unit, onSettings: () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            title = "Workspace & tools",
            subtitle = "Manage deals, reminders, analytics, and settings",
            trailing = { AppLogo(size = 42.dp, cornerRadius = 12.dp) },
        )

        GroupSection("Business operations") {
            MenuItem("Deals & commissions", "Transactions, commission splits, payouts", Icons.Default.Handshake, cs.primary, onDeals)
            HorizontalDivider(color = SubtleDivider)
            MenuItem("Follow-ups & reminders", "Calls to make, overdue items", Icons.Default.NotificationsActive, Warning, onFollowUps)
            HorizontalDivider(color = SubtleDivider)
            MenuItem("Site visits", "Scheduled visits and feedback", Icons.Default.Event, Info, onVisits)
        }

        GroupSection("Intelligence & insights") {
            MenuItem("Smart Assistant", "Natural search, customer matching, message writing", Icons.Default.AutoAwesome, Color(0xFF7C3AED), onAssistant)
            HorizontalDivider(color = SubtleDivider)
            MenuItem("Reports & analytics", "Charts, monthly & yearly reports, CSV export", Icons.Default.BarChart, Success, onReports)
            HorizontalDivider(color = SubtleDivider)
            MenuItem("Notifications", "Everything that needs your attention", Icons.Default.Notifications, cs.secondary, onNotifications)
        }

        GroupSection("System") {
            MenuItem("Settings & backup", "Profile, app lock, reminders, backup & restore", Icons.Default.Settings, cs.onSurfaceVariant, onSettings)
        }

        Spacer(Modifier.height(12.dp))
    }
}
