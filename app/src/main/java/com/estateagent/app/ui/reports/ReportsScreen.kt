package com.estateagent.app.ui.reports

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.ui.common.*
import com.estateagent.app.ui.theme.Info
import com.estateagent.app.ui.theme.SubtleDivider
import com.estateagent.app.ui.theme.Success
import com.estateagent.app.ui.theme.Warning
import com.estateagent.app.util.CsvExport
import com.estateagent.app.util.Fmt
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(private val repo: ReportRepository) : ViewModel() {
    var period by mutableStateOf(ReportPeriod.THIS_MONTH); private set
    var data by mutableStateOf<ReportData?>(null); private set
    private var raw: ReportRepository.Raw? = null

    fun refresh() {
        viewModelScope.launch { val r = repo.raw(); raw = r; data = repo.compute(r, period) }
    }
    fun select(p: ReportPeriod) { period = p; raw?.let { data = repo.compute(it, p) } }
    fun exportFiles(): Map<String, String>? = raw?.let { repo.csvFiles(it, period, false) }
}

@Composable
private fun MetricGrid(items: List<Pair<String, String>>) {
    val cs = MaterialTheme.colorScheme
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { (label, value) ->
                    Surface(
                        Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = cs.surfaceContainer,
                    ) {
                        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(value, style = MaterialTheme.typography.titleLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(label, style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant, maxLines = 1)
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

private fun short(v: Double) = when {
    v >= 1e5 -> "%.1fL".format(v / 1e5)
    v >= 1e3 -> "%.0fk".format(v / 1e3)
    else -> "%.0f".format(v)
}

@Composable
private fun BarChart(data: List<Pair<String, Double>>) {
    val cs = MaterialTheme.colorScheme
    val max = (data.maxOfOrNull { it.second } ?: 0.0).coerceAtLeast(1.0)
    val hasAny = data.any { it.second > 0 }

    SectionCard("Monthly commission (last 12 months)", Icons.Default.BarChart) {
        if (!hasAny) {
            Text(
                "No completed commission recorded in the last 12 months yet.",
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 12.dp),
            )
        } else {
            Row(
                Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .height(165.dp)
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                data.forEachIndexed { idx, (label, v) ->
                    val isPeak = v > 0 && v >= max * 0.99
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                        if (v > 0) {
                            Text(
                                short(v),
                                fontSize = 10.sp,
                                fontWeight = if (isPeak) FontWeight.Bold else FontWeight.Medium,
                                color = if (isPeak) cs.primary else cs.onSurfaceVariant,
                            )
                            Spacer(Modifier.height(4.dp))
                        }
                        Box(
                            Modifier
                                .width(24.dp)
                                .height((v / max * 108).dp.coerceAtLeast(4.dp))
                                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                .background(
                                    if (v <= 0) cs.surfaceVariant
                                    else if (isPeak || idx == data.lastIndex) cs.primary
                                    else cs.primary.copy(alpha = 0.65f),
                                ),
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(label, style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun ReportsScreen(onBack: () -> Unit, vm: ReportsViewModel = hiltViewModel()) {
    val ctx = LocalContext.current
    LaunchedEffect(Unit) { vm.refresh() }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { AppTopBar("Reports & analytics", onBack) },
    ) { pad ->
        val d = vm.data ?: return@Scaffold LoadingBox(pad, "Computing analytics...")
        val cs = MaterialTheme.colorScheme

        FormColumn(pad) {
            ChipRow("Reporting period", ReportPeriod.entries.map { it.label }, vm.period.label, allowClear = false) { s ->
                vm.select(ReportPeriod.entries.first { it.label == s })
            }

            // Financial Hero Card
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(Color(0xFF1E3A8A), Color(0xFF0E7490))),
                            shape = MaterialTheme.shapes.large,
                        )
                        .padding(18.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Your commission (${vm.period.label})", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.8f))
                        Text(Fmt.money(d.yourCommission), style = MaterialTheme.typography.displaySmall, color = Color.White)
                        HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text("Deal value", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.75f))
                                Text(Fmt.money(d.dealValue), style = MaterialTheme.typography.titleMedium, color = Color.White)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Total brokerage", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.75f))
                                Text(Fmt.money(d.totalCommission), style = MaterialTheme.typography.titleMedium, color = Color(0xFFBBF7D0))
                            }
                        }
                    }
                }
            }

            BarChart(d.monthly)

            SectionCard("Properties (current)", Icons.Default.Apartment) {
                MetricGrid(listOf(
                    "Total" to "${d.totalProperties}", "Available" to "${d.available}",
                    "Rented" to "${d.rented}", "Sold" to "${d.sold}",
                    "Rent listings" to "${d.rentListings}", "Sale listings" to "${d.saleListings}",
                ))
            }

            SectionCard("Leads & site visits", Icons.Default.TrackChanges) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Lead conversion rate", style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
                    Text("%.0f%%".format(d.conversionRate), style = MaterialTheme.typography.titleSmall, color = Success, fontWeight = FontWeight.Bold)
                }
                LinearProgressIndicator(
                    progress = { (d.conversionRate / 100.0).toFloat().coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                    color = Success,
                    trackColor = cs.surfaceVariant,
                )
                HorizontalDivider(color = SubtleDivider)
                MetricGrid(listOf(
                    "New leads" to "${d.leadsTotal}", "Converted" to "${d.leadsConverted}",
                    "Lost" to "${d.leadsLost}", "Site visits" to "${d.visitsTotal}",
                    "Visits completed" to "${d.visitsCompleted}",
                ))
            }

            SectionCard("Deals & payouts", Icons.Default.Payments) {
                MetricGrid(listOf(
                    "Completed" to "${d.dealsCompleted}", "Pending" to "${d.dealsPending}",
                    "Cancelled" to "${d.dealsCancelled}", "Collaborative" to "${d.collaborativeDeals}",
                    "Payouts paid" to Fmt.money(d.payoutsPaid), "Payouts pending" to Fmt.money(d.payoutsPending),
                ))
            }

            Button(
                onClick = { vm.exportFiles()?.let { CsvExport.share(ctx, it) } },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Icon(Icons.Default.Share, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Export report (CSV)")
            }
            Text(
                "Opens the share sheet so you can send CSV files to Google Drive, email, or WhatsApp.",
                style = MaterialTheme.typography.bodySmall,
                color = cs.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
