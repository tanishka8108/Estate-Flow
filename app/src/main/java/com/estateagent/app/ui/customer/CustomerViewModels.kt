package com.estateagent.app.ui.customer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estateagent.app.data.local.*
import com.estateagent.app.util.Fmt
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class CustomerListViewModel @Inject constructor(dao: CustomerDao) : ViewModel() {
    val query = MutableStateFlow("")
    val customers: StateFlow<List<CustomerEntity>> = query.flatMapLatest { dao.observe(it.trim()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

data class CustomerForm(
    val name: String = "", val phone: String = "", val email: String = "",
    val category: PropertyCategory? = null, val listing: ListingType? = null,
    val location: String = "", val budgetMin: String = "", val budgetMax: String = "",
    val bedrooms: String = "", val area: String = "", val notes: String = "",
)

@HiltViewModel
class CustomerEditViewModel @Inject constructor(private val dao: CustomerDao, savedState: SavedStateHandle) : ViewModel() {
    private val argId = savedState.get<String>("id") ?: "new"
    val isNew = argId == "new"
    private val customerId = if (isNew) newId() else argId
    private var base: CustomerEntity? = null
    var form by mutableStateOf(CustomerForm())
    var loaded by mutableStateOf(isNew)

    init {
        if (!isNew) viewModelScope.launch {
            dao.getById(argId)?.let { c ->
                base = c
                form = CustomerForm(
                    c.name, c.phone, c.email, c.preferredType, c.listingPreference, c.preferredLocation,
                    c.budgetMin?.let { Fmt.num(it) } ?: "", c.budgetMax?.let { Fmt.num(it) } ?: "",
                    c.bedroomsRequired?.toString() ?: "", c.areaRequired?.let { Fmt.num(it) } ?: "", c.notes,
                )
            }
            loaded = true
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            val f = form
            val b = base ?: CustomerEntity(id = customerId, name = f.name)
            dao.upsert(b.copy(
                name = f.name.trim(), phone = f.phone.trim(), email = f.email.trim(),
                preferredType = f.category, listingPreference = f.listing, preferredLocation = f.location.trim(),
                budgetMin = f.budgetMin.toDoubleOrNull(), budgetMax = f.budgetMax.toDoubleOrNull(),
                bedroomsRequired = f.bedrooms.toIntOrNull(), areaRequired = f.area.toDoubleOrNull(),
                notes = f.notes.trim(), updatedAt = now(), syncStatus = SyncStatus.PENDING,
            ))
            onDone()
        }
    }
}

@HiltViewModel
class CustomerDetailViewModel @Inject constructor(
    customerDao: CustomerDao, leadDao: LeadDao, followUpDao: FollowUpDao, visitDao: SiteVisitDao,
    private val interestDao: CustomerInterestDao, propertyDao: PropertyDao, savedState: SavedStateHandle,
) : ViewModel() {
    private val id: String = checkNotNull(savedState["id"])
    private fun <T> Flow<T>.keep(init: T) = stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), init)

    val customer = customerDao.observeById(id).keep(null)
    val leads = leadDao.observeByCustomer(id).keep(emptyList())
    val followUps = followUpDao.observeByCustomer(id).keep(emptyList())
    val visits = visitDao.observeByCustomer(id).keep(emptyList())
    val interested = interestDao.observeProperties(id).keep(emptyList())
    val allProperties = propertyDao.observe("").keep(emptyList())

    fun addInterest(pid: String) {
        viewModelScope.launch {
            val ex = interestDao.find(id, pid)
            interestDao.upsert(
                ex?.copy(isDeleted = false, updatedAt = now(), syncStatus = SyncStatus.PENDING)
                    ?: CustomerInterestEntity(customerId = id, propertyId = pid)
            )
        }
    }

    fun removeInterest(pid: String) {
        viewModelScope.launch {
            interestDao.find(id, pid)?.let { interestDao.upsert(it.copy(isDeleted = true, updatedAt = now(), syncStatus = SyncStatus.PENDING)) }
        }
    }
}
