package com.estateagent.app.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.estateagent.app.ui.assistant.AssistantScreen
import com.estateagent.app.ui.customer.*
import com.estateagent.app.ui.dashboard.DashboardScreen
import com.estateagent.app.ui.deal.*
import com.estateagent.app.ui.followup.*
import com.estateagent.app.ui.lead.*
import com.estateagent.app.ui.more.MoreScreen
import com.estateagent.app.ui.notifications.NotificationsScreen
import com.estateagent.app.ui.property.PropertyDetailScreen
import com.estateagent.app.ui.property.PropertyEditScreen
import com.estateagent.app.ui.property.PropertyListScreen
import com.estateagent.app.ui.reports.ReportsScreen
import com.estateagent.app.ui.settings.SettingsScreen
import com.estateagent.app.ui.share.ShareScreen
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.visit.*

private enum class Tab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    Dashboard("dashboard", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    Properties("properties", "Properties", Icons.Filled.Apartment, Icons.Outlined.Apartment),
    Customers("customers", "Customers", Icons.Filled.People, Icons.Outlined.People),
    Leads("leads", "Leads", Icons.Filled.TrackChanges, Icons.Outlined.TrackChanges),
    More("more", "More", Icons.Filled.GridView, Icons.Outlined.GridView),
}

private val idArg = navArgument("id") { type = NavType.StringType }
private fun optArg(name: String) = navArgument(name) { type = NavType.StringType; nullable = true; defaultValue = null }

@Composable
fun AppNav(onLogout: () -> Unit = {}) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val route = backStack?.destination?.route
    val cs = MaterialTheme.colorScheme

    fun switchTab(tabRoute: String) {
        nav.navigate(tabRoute) {
            popUpTo(nav.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        containerColor = cs.background,
        bottomBar = {
            if (Tab.entries.any { it.route == route }) {
                Column {
                    HorizontalDivider(color = SubtleDivider)
                    NavigationBar(
                        containerColor = cs.surface,
                        tonalElevation = 0.dp,
                    ) {
                        Tab.entries.forEach { t ->
                            val selected = route == t.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { switchTab(t.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) t.selectedIcon else t.unselectedIcon,
                                        contentDescription = t.label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = t.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = cs.primary,
                                    selectedTextColor = cs.primary,
                                    indicatorColor = cs.primaryContainer,
                                    unselectedIconColor = cs.onSurfaceVariant,
                                    unselectedTextColor = cs.onSurfaceVariant,
                                ),
                            )
                        }
                    }
                }
            }
        },
    ) { pad ->
        NavHost(
            navController = nav,
            startDestination = Tab.Dashboard.route,
            modifier = Modifier.padding(pad),
            enterTransition = { fadeIn(animationSpec = tween(180)) },
            exitTransition = { fadeOut(animationSpec = tween(150)) },
        ) {
            composable(Tab.Dashboard.route) {
                DashboardScreen(
                    onAddProperty = { nav.navigate("property_edit/new") },
                    onAddCustomer = { nav.navigate("customer_edit/new") },
                    onSchedule = { nav.navigate("visit_edit/new") },
                    onNewDeal = { nav.navigate("deal_edit/new") },
                    onFollowUps = { nav.navigate("followups") },
                    onVisits = { nav.navigate("visits") },
                    onAssistant = { nav.navigate("assistant") },
                    onNotifications = { nav.navigate("notifications") },
                    onProperties = { switchTab(Tab.Properties.route) },
                    onCustomers = { switchTab(Tab.Customers.route) },
                    onLeads = { switchTab(Tab.Leads.route) },
                    onDeals = { nav.navigate("deals") },
                )
            }

            // Properties
            composable(Tab.Properties.route) {
                PropertyListScreen(onAdd = { nav.navigate("property_edit/new") }, onOpen = { nav.navigate("property/$it") })
            }
            composable("property/{id}", listOf(idArg)) {
                PropertyDetailScreen(
                    onBack = { nav.popBackStack() }, onEdit = { nav.navigate("property_edit/$it") },
                    onShare = { nav.navigate("share/$it") },
                )
            }
            composable("property_edit/{id}", listOf(idArg)) { PropertyEditScreen(onBack = { nav.popBackStack() }) }
            composable("share/{id}", listOf(idArg)) { ShareScreen(onBack = { nav.popBackStack() }) }

            // Customers
            composable(Tab.Customers.route) {
                CustomerListScreen(onAdd = { nav.navigate("customer_edit/new") }, onOpen = { nav.navigate("customer/$it") })
            }
            composable("customer/{id}", listOf(idArg)) {
                CustomerDetailScreen(
                    onBack = { nav.popBackStack() },
                    onEdit = { nav.navigate("customer_edit/$it") },
                    onNewLead = { nav.navigate("lead_edit/new?customerId=$it") },
                    onNewFollowUp = { nav.navigate("followup_edit/new?customerId=$it") },
                    onNewVisit = { nav.navigate("visit_edit/new?customerId=$it") },
                    onOpenProperty = { nav.navigate("property/$it") },
                )
            }
            composable("customer_edit/{id}", listOf(idArg)) { CustomerEditScreen(onBack = { nav.popBackStack() }) }

            // Leads
            composable(Tab.Leads.route) {
                LeadListScreen(onAdd = { nav.navigate("lead_edit/new") }, onOpen = { nav.navigate("lead_edit/$it") })
            }
            composable("lead_edit/{id}?customerId={customerId}", listOf(idArg, optArg("customerId"))) {
                LeadEditScreen(onBack = { nav.popBackStack() })
            }

            // More: follow-ups and visits
            composable(Tab.More.route) {
                MoreScreen(
                    onDeals = { nav.navigate("deals") }, onFollowUps = { nav.navigate("followups") }, onVisits = { nav.navigate("visits") },
                    onAssistant = { nav.navigate("assistant") }, onReports = { nav.navigate("reports") },
                    onNotifications = { nav.navigate("notifications") }, onSettings = { nav.navigate("settings") },
                )
            }
            composable("followups") {
                FollowUpListScreen(
                    onBack = { nav.popBackStack() }, onAdd = { nav.navigate("followup_edit/new") },
                    onOpen = { nav.navigate("followup_edit/$it") },
                )
            }
            composable("followup_edit/{id}?customerId={customerId}", listOf(idArg, optArg("customerId"))) {
                FollowUpEditScreen(onBack = { nav.popBackStack() })
            }
            composable("assistant") { AssistantScreen(onBack = { nav.popBackStack() }, onOpenProperty = { nav.navigate("property/$it") }) }
            composable("reports") { ReportsScreen(onBack = { nav.popBackStack() }) }
            composable("notifications") { NotificationsScreen(onBack = { nav.popBackStack() }) }
            composable("settings") { SettingsScreen(onBack = { nav.popBackStack() }, onLogout = onLogout) }
            composable("deals") {
                DealListScreen(onBack = { nav.popBackStack() }, onAdd = { nav.navigate("deal_edit/new") }, onOpen = { nav.navigate("deal/$it") })
            }
            composable("deal/{id}", listOf(idArg)) {
                DealDetailScreen(onBack = { nav.popBackStack() }, onEdit = { nav.navigate("deal_edit/$it") })
            }
            composable("deal_edit/{id}?propertyId={propertyId}&customerId={customerId}",
                listOf(idArg, optArg("propertyId"), optArg("customerId"))) {
                DealEditScreen(onBack = { nav.popBackStack() })
            }
            composable("visits") {
                VisitListScreen(
                    onBack = { nav.popBackStack() }, onAdd = { nav.navigate("visit_edit/new") },
                    onOpen = { nav.navigate("visit_edit/$it") },
                )
            }
            composable("visit_edit/{id}?customerId={customerId}&propertyId={propertyId}",
                listOf(idArg, optArg("customerId"), optArg("propertyId"))) {
                VisitEditScreen(onBack = { nav.popBackStack() })
            }
        }
    }
}
