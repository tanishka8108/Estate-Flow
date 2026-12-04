package com.estateagent.app.ui.assistant

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.WhatsAppGreen
import com.estateagent.app.util.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AssistantViewModel @Inject constructor(
    private val propertyDao: PropertyDao, customerDao: CustomerDao, leadDao: LeadDao, private val settings: AppSettings,
) : ViewModel() {
    val properties = propertyDao.observe("").stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val customers = customerDao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val leads = leadDao.observeRows().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val agentName: String get() = settings.agentName
    val agentPhone: String get() = settings.phone
    fun saveDescription(p: PropertyEntity, text: String) {
        viewModelScope.launch { propertyDao.upsert(p.copy(description = text.trim(), updatedAt = now(), syncStatus = SyncStatus.PENDING)) }
    }
}

private fun copyText(ctx: Context, text: String) {
    ctx.getSystemService(ClipboardManager::class.java).setPrimaryClip(ClipData.newPlainText("text", text))
    Toast.makeText(ctx, "Copied to clipboard", Toast.LENGTH_SHORT).show()
}

@Composable
private fun PropertyCard(p: PropertyEntity, note: String? = null, onClick: () -> Unit, trailing: @Composable () -> Unit = {}) {
    val cs = MaterialTheme.colorScheme
    AppCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconBadge(Icons.Default.Apartment, if (p.listingType == ListingType.RENT) Info else cs.primary, size = 40.dp)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(p.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (p.location.isNotBlank()) {
                    Text(p.location, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "${p.listingType} • ${Fmt.money(p.price)}" + (p.bedrooms?.let { " • $it BHK" } ?: ""),
                        style = MaterialTheme.typography.labelMedium,
                        color = cs.primary,
                    )
                    if (!note.isNullOrBlank()) {
                        StatusPill(note, Success)
                    }
                }
            }
            trailing()
        }
    }
}

private data class AssistantTabItem(val title: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssistantScreen(onBack: () -> Unit, onOpenProperty: (String) -> Unit, vm: AssistantViewModel = hiltViewModel()) {
    val props by vm.properties.collectAsStateWithLifecycle()
    val customers by vm.customers.collectAsStateWithLifecycle()
    val leads by vm.leads.collectAsStateWithLifecycle()
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        AssistantTabItem("Search", Icons.Default.Search),
        AssistantTabItem("Match", Icons.Default.AutoAwesome),
        AssistantTabItem("Write", Icons.Default.EditNote),
        AssistantTabItem("Follow-up", Icons.AutoMirrored.Filled.Chat),
    )

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Smart Assistant", onBack) },
    ) { pad ->
        Column(Modifier.fillMaxSize().padding(pad)) {
            PrimaryTabRow(
                selectedTabIndex = tab,
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                tabs.forEachIndexed { i, item ->
                    Tab(
                        selected = tab == i,
                        onClick = { tab = i },
                        icon = { Icon(item.icon, null, modifier = Modifier.size(18.dp)) },
                        text = { Text(item.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    )
                }
            }
            when (tab) {
                0 -> SearchTab(props, onOpenProperty)
                1 -> MatchTab(props, customers, vm.agentPhone, onOpenProperty)
                2 -> WriteTab(props, vm)
                else -> FollowUpTab(props, customers, leads, vm.agentName)
            }
        }
    }
}

private val SAMPLE_QUERIES = listOf("2 BHK rent under 15k", "3 BHK sale", "Furnished with parking")

@Composable
private fun SearchTab(props: List<PropertyEntity>, onOpen: (String) -> Unit) {
    var q by remember { mutableStateOf("") }
    val crit = remember(q) { Assistant.parse(q) }
    val results = remember(q, props) { Assistant.search(props, crit) }

    FormColumn(PaddingValues(0.dp)) {
        SectionCard("Natural language property search", Icons.Default.Search) {
            Text(
                "Ask in plain words to search your saved available properties offline.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            SearchBarField(q, { q = it }, "e.g. 2 BHK rent under 15k near Baner")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SAMPLE_QUERIES) { sample ->
                    SuggestionChip(
                        onClick = { q = sample },
                        label = { Text(sample) },
                        shape = RoundedCornerShape(10.dp),
                    )
                }
            }
            Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), modifier = Modifier.fillMaxWidth()) {
                Text(
                    Assistant.explain(crit),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }
        }

        if (results.isEmpty()) {
            EmptyState(
                icon = Icons.Default.SearchOff,
                title = "No available properties match",
                subtitle = "Try broader budget, area, or bedroom criteria.",
                actionLabel = if (q.isNotBlank()) "Clear query" else null,
                onAction = if (q.isNotBlank()) { { q = "" } } else null,
            )
        } else {
            results.forEach { p -> PropertyCard(p, onClick = { onOpen(p.id) }) }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun MatchTab(props: List<PropertyEntity>, customers: List<CustomerEntity>, agentPhone: String, onOpen: (String) -> Unit) {
    val ctx = LocalContext.current
    var cid by remember { mutableStateOf<String?>(null) }
    val c = customers.firstOrNull { it.id == cid }
    val matches = remember(c, props) { c?.let { Assistant.matchCustomer(it, props) } ?: emptyList() }

    FormColumn(PaddingValues(0.dp)) {
        SectionCard("Match customer requirements", Icons.Default.AutoAwesome) {
            PickerField("Customer", c?.name, customers, { "${it.name} ${it.phone}" }, Icons.Default.Person) { cid = it.id }
            if (c != null) {
                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                    Text(Assistant.summarize(c), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                }
            }
        }
        if (c == null) {
            EmptyState(
                icon = Icons.Default.People,
                title = "Choose a customer",
                subtitle = "Select a customer above to see ranked available properties matching their requirements.",
            )
        } else if (matches.isEmpty()) {
            EmptyState(
                icon = Icons.Default.Apartment,
                title = "No suitable properties found",
                subtitle = "Add budget, preferred location, and bedrooms to this customer's profile for stronger matches.",
            )
        } else {
            matches.forEach { (p, score) ->
                PropertyCard(p, "Match $score", onClick = { onOpen(p.id) }) {
                    if (c.phone.isNotBlank()) {
                        IconButton({ Contact.whatsApp(ctx, c.phone, buildMessage(p, agentPhone, "")) }) {
                            Icon(Icons.AutoMirrored.Filled.Chat, "Send on WhatsApp", tint = WhatsAppGreen)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun WriteTab(props: List<PropertyEntity>, vm: AssistantViewModel) {
    val ctx = LocalContext.current
    var pid by remember { mutableStateOf<String?>(null) }
    val p = props.firstOrNull { it.id == pid }
    var text by remember(pid) { mutableStateOf(p?.let { Assistant.describe(it) } ?: "") }
    var savedBanner by remember { mutableStateOf(false) }

    FormColumn(PaddingValues(0.dp)) {
        SectionCard("Choose property", Icons.Default.Apartment) {
            PickerField("Property", p?.title, props, { "${it.title} - ${it.location}" }, Icons.Default.Apartment) {
                pid = it.id
                savedBanner = false
            }
        }
        if (p == null) {
            EmptyState(
                icon = Icons.Default.EditNote,
                title = "Generate listing copy",
                subtitle = "Select a property to auto-write a clean description and WhatsApp advertisement.",
            )
        } else {
            if (savedBanner) {
                NoticeBanner("Description saved to \"${p.title}\"", isSuccess = true, onDismiss = { savedBanner = false })
            }
            SectionCard("Professional description", Icons.Default.Description) {
                AppField("Editable description", text, lines = 6) { text = it }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton({ copyText(ctx, text) }, Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) {
                        Text("Copy")
                    }
                    OutlinedButton({ text = Assistant.describe(p) }, Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) {
                        Text("Regenerate")
                    }
                    Button({
                        vm.saveDescription(p, text)
                        savedBanner = true
                        Toast.makeText(ctx, "Saved to property", Toast.LENGTH_SHORT).show()
                    }, Modifier.weight(1f), shape = RoundedCornerShape(10.dp)) {
                        Text("Save")
                    }
                }
            }

            val ad = remember(p) { buildMessage(p, vm.agentPhone, "") }
            SectionCard("WhatsApp advertisement", Icons.AutoMirrored.Filled.Chat) {
                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                    Text(ad, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                }
                OutlinedButton({ copyText(ctx, ad) }, shape = RoundedCornerShape(10.dp)) {
                    Icon(Icons.Default.ContentCopy, null, Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Copy advertisement")
                }
                Text(
                    "Generated offline from saved property details. Use the property's Share on WhatsApp button to include photos.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun FollowUpTab(props: List<PropertyEntity>, customers: List<CustomerEntity>, leads: List<LeadRow>, agent: String) {
    val ctx = LocalContext.current
    var cid by remember { mutableStateOf<String?>(null) }
    val c = customers.firstOrNull { it.id == cid }

    FormColumn(PaddingValues(0.dp)) {
        SectionCard("Draft follow-up messages", Icons.AutoMirrored.Filled.Chat) {
            PickerField("Customer", c?.name, customers, { "${it.name} ${it.phone}" }, Icons.Default.Person) { cid = it.id }
            if (c != null) {
                val status = leads.firstOrNull { it.lead.customerId == c.id }?.lead?.status
                Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(Assistant.summarize(c), style = MaterialTheme.typography.bodyMedium)
                        if (status != null) {
                            Text("Latest lead stage: ${status.name}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
        if (c == null) {
            EmptyState(
                icon = Icons.AutoMirrored.Filled.Chat,
                title = "Select a customer",
                subtitle = "Get ready-to-send WhatsApp check-in and property suggestion messages tailored to the client.",
            )
        } else {
            val status = leads.firstOrNull { it.lead.customerId == c.id }?.lead?.status
            val best = Assistant.matchCustomer(c, props).firstOrNull()?.first
            Assistant.followUps(c, status, best, agent).forEach { (label, msg) ->
                AppCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
                            Text(msg, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton({ copyText(ctx, msg) }, shape = RoundedCornerShape(10.dp)) {
                                Icon(Icons.Default.ContentCopy, null, Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Copy")
                            }
                            if (c.phone.isNotBlank()) {
                                Button(
                                    onClick = { Contact.whatsApp(ctx, c.phone, msg) },
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen),
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.Send, null, Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("WhatsApp")
                                }
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}
