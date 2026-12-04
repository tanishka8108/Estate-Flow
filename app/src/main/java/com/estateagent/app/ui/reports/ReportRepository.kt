package com.estateagent.app.ui.reports

import com.estateagent.app.data.local.*
import com.estateagent.app.util.CsvExport
import com.estateagent.app.util.Fmt
import com.estateagent.app.util.formatDateTime
import java.time.Instant
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

enum class ReportPeriod(val label: String) { THIS_MONTH("This month"), LAST_MONTH("Last month"), THIS_YEAR("This year"), ALL("All time") }

data class ReportData(
    val totalProperties: Int, val available: Int, val rented: Int, val sold: Int, val rentListings: Int, val saleListings: Int,
    val leadsTotal: Int, val leadsConverted: Int, val leadsLost: Int, val conversionRate: Double,
    val visitsTotal: Int, val visitsCompleted: Int,
    val dealsCompleted: Int, val dealsPending: Int, val dealsCancelled: Int, val dealValue: Double,
    val totalCommission: Double, val yourCommission: Double, val payoutsPaid: Double, val payoutsPending: Double,
    val collaborativeDeals: Int, val monthly: List<Pair<String, Double>>,
)

@Singleton
class ReportRepository @Inject constructor(private val dao: ReportDao) {
    class Raw(
        val properties: List<PropertyEntity>, val customers: List<CustomerEntity>, val leads: List<LeadEntity>,
        val visits: List<SiteVisitEntity>, val transactions: List<TransactionEntity>, val agents: List<CollaboratingAgentEntity>,
        val allocations: List<CommissionAllocationEntity>, val payments: List<CommissionPaymentEntity>,
    )

    suspend fun raw() = Raw(dao.properties(), dao.customers(), dao.leads(), dao.visits(), dao.transactions(), dao.agents(), dao.allocations(), dao.payments())

    private fun range(p: ReportPeriod): LongRange? {
        val z = ZoneId.systemDefault()
        val first = LocalDate.now(z).withDayOfMonth(1)
        fun ms(d: LocalDate) = d.atStartOfDay(z).toInstant().toEpochMilli()
        return when (p) {
            ReportPeriod.THIS_MONTH -> ms(first) until ms(first.plusMonths(1))
            ReportPeriod.LAST_MONTH -> ms(first.minusMonths(1)) until ms(first)
            ReportPeriod.THIS_YEAR -> ms(LocalDate.of(first.year, 1, 1)) until ms(LocalDate.of(first.year + 1, 1, 1))
            ReportPeriod.ALL -> null
        }
    }

    private fun filtered(raw: Raw, period: ReportPeriod): Triple<List<LeadEntity>, List<SiteVisitEntity>, List<TransactionEntity>> {
        val r = range(period)
        fun inR(t: Long) = r == null || t in r
        return Triple(raw.leads.filter { inR(it.createdAt) }, raw.visits.filter { inR(it.scheduledAt) }, raw.transactions.filter { inR(it.transactionDate) })
    }

    fun compute(raw: Raw, period: ReportPeriod): ReportData {
        val (leads, visits, tx) = filtered(raw, period)
        val props = raw.properties.filter { it.status != PropertyStatus.ARCHIVED }
        val done = tx.filter { it.status == DealStatus.COMPLETED }
        val ownerIds = raw.agents.filter { it.isOwner }.map { it.id }.toSet()
        val otherIds = raw.agents.filter { !it.isOwner }.map { it.id }.toSet()
        val collabIds = tx.filter { it.isCollaborative && it.status != DealStatus.CANCELLED }.map { it.id }.toSet()
        val allocs = raw.allocations.filter { it.transactionId in collabIds }
        val payoutAllocs = allocs.filter { it.agentId in otherIds }
        val payoutIds = payoutAllocs.map { it.id }.toSet()
        val paid = raw.payments.filter { it.allocationId in payoutIds }.sumOf { it.amount }
        val due = payoutAllocs.sumOf { it.amount }
        val yours = done.sumOf { t ->
            if (!t.isCollaborative) t.totalCommission
            else allocs.filter { it.transactionId == t.id && it.agentId in ownerIds }.sumOf { it.amount }
        }
        val z = ZoneId.systemDefault()
        val cur = YearMonth.now(z)
        val byMonth = raw.transactions.filter { it.status == DealStatus.COMPLETED }
            .groupBy { YearMonth.from(Instant.ofEpochMilli(it.transactionDate).atZone(z)) }
        val monthly = (11 downTo 0).map { cur.minusMonths(it.toLong()) }.map { m ->
            m.format(DateTimeFormatter.ofPattern("MMM")) to (byMonth[m]?.sumOf { it.totalCommission } ?: 0.0)
        }
        val converted = leads.count { it.status == LeadStatus.CONVERTED }
        return ReportData(
            props.size, props.count { it.status == PropertyStatus.AVAILABLE }, props.count { it.status == PropertyStatus.RENTED },
            props.count { it.status == PropertyStatus.SOLD }, props.count { it.listingType == ListingType.RENT }, props.count { it.listingType == ListingType.SALE },
            leads.size, converted, leads.count { it.status == LeadStatus.LOST }, if (leads.isEmpty()) 0.0 else converted * 100.0 / leads.size,
            visits.size, visits.count { it.status == VisitStatus.COMPLETED },
            done.size, tx.count { it.status == DealStatus.PENDING }, tx.count { it.status == DealStatus.CANCELLED }, done.sumOf { it.dealAmount },
            done.sumOf { it.totalCommission }, yours, paid, (due - paid).coerceAtLeast(0.0),
            tx.count { it.isCollaborative && it.status != DealStatus.CANCELLED }, monthly,
        )
    }

    /** CSV files. [everything] = all five tables; otherwise a summary plus that period's deals. */
    fun csvFiles(raw: Raw, period: ReportPeriod, everything: Boolean): Map<String, String> {
        val d = compute(raw, period)
        val (leads, _, tx) = filtered(raw, period)
        val pTitle = raw.properties.associate { it.id to it.title }
        val cName = raw.customers.associate { it.id to it.name }
        val files = linkedMapOf<String, String>()
        files["summary.csv"] = CsvExport.csv(listOf(listOf("Metric", "Value"), listOf("Period", period.label),
            listOf("Total properties", "${d.totalProperties}"), listOf("Available", "${d.available}"), listOf("Rented", "${d.rented}"), listOf("Sold", "${d.sold}"),
            listOf("Leads", "${d.leadsTotal}"), listOf("Converted leads", "${d.leadsConverted}"), listOf("Conversion rate %", "%.1f".format(d.conversionRate)),
            listOf("Site visits", "${d.visitsTotal}"), listOf("Completed deals", "${d.dealsCompleted}"), listOf("Total deal value", Fmt.num(d.dealValue)),
            listOf("Total commission", Fmt.num(d.totalCommission)), listOf("Your commission", Fmt.num(d.yourCommission)),
            listOf("Payouts paid", Fmt.num(d.payoutsPaid)), listOf("Payouts pending", Fmt.num(d.payoutsPending)), listOf("Collaborative deals", "${d.collaborativeDeals}")))
        files["deals.csv"] = CsvExport.csv(listOf(listOf("Date", "Property", "Customer", "Type", "Deal amount", "Commission", "Status", "Collaborative")) +
            tx.sortedBy { it.transactionDate }.map { listOf(formatDateTime(it.transactionDate), pTitle[it.propertyId] ?: "", cName[it.customerId] ?: "", it.dealType.name,
                Fmt.num(it.dealAmount), Fmt.num(it.totalCommission), it.status.name, if (it.isCollaborative) "Yes" else "No") })
        if (everything) {
            files["properties.csv"] = CsvExport.csv(listOf(listOf("Title", "Category", "Type", "Price", "Deposit", "Location", "Landmarks", "Bedrooms", "Floor", "Carpet sq.ft", "Status", "Map link")) +
                raw.properties.map { listOf(it.title, it.category.name, it.listingType.name, Fmt.num(it.price), Fmt.num(it.deposit), it.location, it.landmarks,
                    it.bedrooms?.toString() ?: "", it.floorNumber?.toString() ?: "", it.carpetArea?.let { a -> Fmt.num(a) } ?: "", it.status.name, it.mapLink) })
            files["customers.csv"] = CsvExport.csv(listOf(listOf("Name", "Phone", "Email", "Looking to", "Location", "Budget min", "Budget max", "Bedrooms", "Notes")) +
                raw.customers.map { listOf(it.name, it.phone, it.email, it.listingPreference?.name ?: "", it.preferredLocation, it.budgetMin?.let { b -> Fmt.num(b) } ?: "",
                    it.budgetMax?.let { b -> Fmt.num(b) } ?: "", it.bedroomsRequired?.toString() ?: "", it.notes) })
            files["leads.csv"] = CsvExport.csv(listOf(listOf("Created", "Customer", "Property", "Source", "Stage", "Priority", "Notes")) +
                leads.map { listOf(formatDateTime(it.createdAt), cName[it.customerId] ?: "", it.propertyId?.let { id -> pTitle[id] } ?: "", it.source, it.status.name, it.priority.name, it.notes) })
        }
        return files
    }
}
