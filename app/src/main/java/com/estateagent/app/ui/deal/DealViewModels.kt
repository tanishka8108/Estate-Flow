package com.estateagent.app.ui.deal

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.util.Fmt
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.abs

fun round2(x: Double) = Math.round(x * 100) / 100.0

@HiltViewModel
class DealListViewModel @Inject constructor(dao: TransactionDao) : ViewModel() {
    val rows: StateFlow<List<TransactionRow>> = dao.observeRows()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

data class DealForm(
    val propertyId: String? = null, val customerId: String? = null, val dealType: ListingType = ListingType.RENT,
    val amount: String = "", val commission: String = "", val date: Long = now(),
    val status: DealStatus = DealStatus.PENDING, val collaborative: Boolean = false, val notes: String = "",
)

@HiltViewModel
class DealEditViewModel @Inject constructor(
    private val dao: TransactionDao, private val propertyDao: PropertyDao, customerDao: CustomerDao,
    private val activityDao: ActivityLogDao, savedState: SavedStateHandle,
) : ViewModel() {
    private val argId = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    private val dealId = if (isNew) newId() else argId
    private var base: TransactionEntity? = null
    var form by mutableStateOf(DealForm(propertyId = savedState.get<String>("propertyId"), customerId = savedState.get<String>("customerId")))
    var loaded by mutableStateOf(isNew)
    var error by mutableStateOf<String?>(null)

    val customers = customerDao.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val properties = propertyDao.observe("").stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        if (!isNew) viewModelScope.launch {
            dao.getById(argId)?.let {
                base = it
                form = DealForm(it.propertyId, it.customerId, it.dealType, Fmt.num(it.dealAmount),
                    if (it.totalCommission > 0) Fmt.num(it.totalCommission) else "", it.transactionDate, it.status, it.isCollaborative, it.notes)
            }
            loaded = true
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            error = null
            val f = form
            val pid = f.propertyId ?: return@launch
            val cid = f.customerId ?: return@launch
            val commission = f.commission.toDoubleOrNull() ?: 0.0
            val amount = f.amount.toDoubleOrNull() ?: 0.0

            // Percentage shares follow the commission total, so recalculate them.
            val old = dao.allocationsOnce(dealId)
            val updated = old.map {
                if (it.mode == AllocationMode.PERCENT) it.copy(amount = round2(it.value / 100 * commission)) else it
            }
            val allocated = updated.sumOf { it.amount }
            if (f.collaborative && allocated > commission + 0.5) {
                error = "Agent shares (${Fmt.money(allocated)}) exceed the total commission (${Fmt.money(commission)}). Adjust the split first."
                return@launch
            }
            if (f.collaborative && f.status == DealStatus.COMPLETED && abs(allocated - commission) > 0.5) {
                error = "Before completing, the commission split must add up to the total. Allocated ${Fmt.money(allocated)} of ${Fmt.money(commission)}."
                return@launch
            }

            val t = (base ?: TransactionEntity(id = dealId, propertyId = pid, customerId = cid, dealType = f.dealType, dealAmount = amount)).copy(
                propertyId = pid, customerId = cid, dealType = f.dealType, dealAmount = amount, totalCommission = commission,
                transactionDate = f.date, status = f.status, isCollaborative = f.collaborative, notes = f.notes.trim(),
                updatedAt = now(), syncStatus = SyncStatus.PENDING,
            )
            dao.upsert(t)
            updated.forEachIndexed { i, a ->
                if (a.amount != old[i].amount) dao.upsertAllocation(a.copy(updatedAt = now(), syncStatus = SyncStatus.PENDING))
            }
            if (f.status == DealStatus.COMPLETED) propertyDao.getById(pid)?.let { p ->
                propertyDao.upsert(p.copy(
                    status = if (f.dealType == ListingType.RENT) PropertyStatus.RENTED else PropertyStatus.SOLD,
                    updatedAt = now(), syncStatus = SyncStatus.PENDING,
                ))
            }
            activityDao.upsert(ActivityLogEntity(type = "DEAL", description = "Deal ${f.status.name.lowercase()} - commission ${Fmt.money(commission)}", refId = dealId))
            onDone()
        }
    }
}

@HiltViewModel
class DealDetailViewModel @Inject constructor(
    private val dao: TransactionDao, private val activityDao: ActivityLogDao, savedState: SavedStateHandle,
) : ViewModel() {
    private val id: String = checkNotNull(savedState["id"])
    private fun <T> Flow<T>.keep(init: T) = stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), init)

    val deal = dao.observeRowById(id).keep(null)
    val agents = dao.observeAgents(id).keep(emptyList())
    val allocations = dao.observeAllocations(id).keep(emptyList())
    val payments = dao.observePayments(id).keep(emptyList())
    val history = activityDao.observeByRef(id).keep(emptyList())

    private suspend fun log(text: String) = activityDao.upsert(ActivityLogEntity(type = "COMMISSION", description = text, refId = id))

    /** Adds or edits an agent and their share. [onResult] gets an error message, or null on success. */
    fun saveAgent(
        agent: CollaboratingAgentEntity?, alloc: CommissionAllocationEntity?, name: String, phone: String, role: String,
        isOwner: Boolean, mode: AllocationMode, value: Double, onResult: (String?) -> Unit,
    ) {
        viewModelScope.launch {
            val total = deal.value?.txn?.totalCommission ?: 0.0
            val finalName = if (isOwner && name.isBlank()) "You" else name.trim()
            if (finalName.isBlank()) return@launch onResult("Enter the agent's name")
            if (total <= 0) return@launch onResult("Set the total commission on the deal first (Edit deal)")
            if (value <= 0) return@launch onResult("Enter a share greater than zero")
            if (mode == AllocationMode.PERCENT && value > 100) return@launch onResult("Percentage cannot exceed 100")
            val amount = round2(if (mode == AllocationMode.PERCENT) value / 100 * total else value)
            val others = allocations.value.filter { it.id != alloc?.id }.sumOf { it.amount }
            if (others + amount > total + 0.5)
                return@launch onResult("Shares would total ${Fmt.money(others + amount)} - more than the commission of ${Fmt.money(total)}. Maximum for this agent: ${Fmt.money((total - others).coerceAtLeast(0.0))}")
            if (isOwner && agents.value.any { it.isOwner && it.id != agent?.id }) return@launch onResult("You are already added to this deal")
            if (alloc != null) {
                val paid = payments.value.filter { it.allocationId == alloc.id }.sumOf { it.amount }
                if (amount < paid - 0.5) return@launch onResult("Share can't be lower than the ${Fmt.money(paid)} already paid")
            }
            val a = (agent ?: CollaboratingAgentEntity(transactionId = id, name = finalName)).copy(
                name = finalName, phone = phone.trim(), role = role, isOwner = isOwner, updatedAt = now(), syncStatus = SyncStatus.PENDING,
            )
            dao.upsertAgent(a)
            dao.upsertAllocation((alloc ?: CommissionAllocationEntity(transactionId = id, agentId = a.id, mode = mode, value = value, amount = amount))
                .copy(mode = mode, value = value, amount = amount, updatedAt = now(), syncStatus = SyncStatus.PENDING))
            val share = if (mode == AllocationMode.PERCENT) "${Fmt.num(value)}%" else "fixed"
            log("${if (agent == null) "Added" else "Updated"} ${a.name} (${role.ifBlank { "agent" }}): $share = ${Fmt.money(amount)}")
            onResult(null)
        }
    }

    fun removeAgent(agent: CollaboratingAgentEntity, alloc: CommissionAllocationEntity?, onResult: (String?) -> Unit) {
        viewModelScope.launch {
            if (alloc != null && payments.value.any { it.allocationId == alloc.id })
                return@launch onResult("${agent.name} has payments recorded, so can't be removed")
            dao.upsertAgent(agent.copy(isDeleted = true, updatedAt = now(), syncStatus = SyncStatus.PENDING))
            alloc?.let { dao.upsertAllocation(it.copy(isDeleted = true, updatedAt = now(), syncStatus = SyncStatus.PENDING)) }
            log("Removed ${agent.name}")
            onResult(null)
        }
    }

    fun addPayment(alloc: CommissionAllocationEntity, agentName: String, amount: Double, reference: String, paidAt: Long, onResult: (String?) -> Unit) {
        viewModelScope.launch {
            val paid = payments.value.filter { it.allocationId == alloc.id }.sumOf { it.amount }
            val balance = alloc.amount - paid
            if (amount <= 0) return@launch onResult("Enter an amount")
            if (amount > balance + 0.5) return@launch onResult("Amount is more than the balance of ${Fmt.money(balance)}")
            dao.upsertPayment(CommissionPaymentEntity(allocationId = alloc.id, amount = round2(amount), paidAt = paidAt, reference = reference.trim()))
            log("Paid ${Fmt.money(amount)} to $agentName" + if (reference.isNotBlank()) " (ref ${reference.trim()})" else "")
            onResult(null)
        }
    }
}
