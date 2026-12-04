package com.estateagent.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

enum class SyncStatus { SYNCED, PENDING, FAILED }
enum class PropertyCategory { RESIDENTIAL, COMMERCIAL }
enum class ListingType { RENT, SALE }
enum class PropertyStatus { AVAILABLE, RENTED, SOLD, ARCHIVED }
enum class MediaType { PHOTO, VIDEO, FLOOR_PLAN, DOCUMENT }
enum class LeadStatus { NEW, CONTACTED, INTERESTED, NEGOTIATION, CONVERTED, LOST }
enum class Priority { LOW, MEDIUM, HIGH }
enum class FollowUpStatus { PENDING, DONE, CANCELLED }
enum class VisitStatus { SCHEDULED, COMPLETED, CANCELLED, RESCHEDULED }
enum class DealStatus { PENDING, COMPLETED, CANCELLED }
enum class AllocationMode { FIXED, PERCENT }

fun newId(): String = UUID.randomUUID().toString()
fun now(): Long = System.currentTimeMillis()

// Every table carries: id (UUID), updatedAt, syncStatus, isDeleted -> offline-first sync

@Entity(tableName = "properties")
data class PropertyEntity(
    @PrimaryKey val id: String = newId(),
    val title: String,
    val description: String = "",
    val category: PropertyCategory = PropertyCategory.RESIDENTIAL,
    val listingType: ListingType = ListingType.RENT,
    val price: Double = 0.0,
    val deposit: Double = 0.0,
    val location: String = "",
    val landmarks: String = "",
    val mapLink: String = "",
    val carpetArea: Double? = null,
    val builtUpArea: Double? = null,
    val plotArea: Double? = null,
    val bedrooms: Int? = null,
    val bathrooms: Int? = null,
    val balconies: Int? = null,
    val floorNumber: Int? = null,
    val totalFloors: Int? = null,
    val furnishing: String = "",
    val parking: String = "",
    val facing: String = "",
    val amenities: List<String> = emptyList(),
    val waterSupply: String = "",
    val electricity: String = "",
    val status: PropertyStatus = PropertyStatus.AVAILABLE,
    val createdAt: Long = now(),
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "property_media")
data class PropertyMediaEntity(
    @PrimaryKey val id: String = newId(),
    val propertyId: String,
    val type: MediaType,
    val localUri: String,
    val remoteUrl: String? = null,
    val sortOrder: Int = 0,
    val isCover: Boolean = false,
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "customers")
data class CustomerEntity(
    @PrimaryKey val id: String = newId(),
    val name: String,
    val phone: String = "",
    val email: String = "",
    val preferredType: PropertyCategory? = null,
    val preferredLocation: String = "",
    val budgetMin: Double? = null,
    val budgetMax: Double? = null,
    val listingPreference: ListingType? = null,
    val bedroomsRequired: Int? = null,
    val areaRequired: Double? = null,
    val notes: String = "",
    val createdAt: Long = now(),
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "customer_interests")
data class CustomerInterestEntity(
    @PrimaryKey val id: String = newId(),
    val customerId: String,
    val propertyId: String,
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "leads")
data class LeadEntity(
    @PrimaryKey val id: String = newId(),
    val customerId: String,
    val propertyId: String? = null,
    val source: String = "",
    val status: LeadStatus = LeadStatus.NEW,
    val priority: Priority = Priority.MEDIUM,
    val followUpDate: Long? = null,
    val notes: String = "",
    val lostReason: String = "",
    val createdAt: Long = now(),
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "follow_ups")
data class FollowUpEntity(
    @PrimaryKey val id: String = newId(),
    val customerId: String,
    val leadId: String? = null,
    val dueAt: Long,
    val notes: String = "",
    val status: FollowUpStatus = FollowUpStatus.PENDING,
    val completedAt: Long? = null,
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "site_visits")
data class SiteVisitEntity(
    @PrimaryKey val id: String = newId(),
    val customerId: String,
    val propertyId: String,
    val scheduledAt: Long,
    val meetingLocation: String = "",
    val status: VisitStatus = VisitStatus.SCHEDULED,
    val feedback: String = "",
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String = newId(),
    val propertyId: String,
    val customerId: String,
    val dealType: ListingType,
    val dealAmount: Double,
    val totalCommission: Double = 0.0,
    val transactionDate: Long = now(),
    val status: DealStatus = DealStatus.PENDING,
    val isCollaborative: Boolean = false,
    val notes: String = "",
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "collaborating_agents")
data class CollaboratingAgentEntity(
    @PrimaryKey val id: String = newId(),
    val transactionId: String,
    val name: String,
    val phone: String = "",
    val role: String = "",
    val isOwner: Boolean = false,
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "commission_allocations")
data class CommissionAllocationEntity(
    @PrimaryKey val id: String = newId(),
    val transactionId: String,
    val agentId: String,
    val mode: AllocationMode,
    val value: Double,
    val amount: Double,
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

// Payment status (pending / partial / paid) is DERIVED from these rows, never stored.
@Entity(tableName = "commission_payments")
data class CommissionPaymentEntity(
    @PrimaryKey val id: String = newId(),
    val allocationId: String,
    val amount: Double,
    val paidAt: Long = now(),
    val reference: String = "",
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "share_history")
data class ShareHistoryEntity(
    @PrimaryKey val id: String = newId(),
    val propertyId: String,
    val customerId: String? = null,
    val targetLabel: String = "",
    val mediaCount: Int = 0,
    val message: String = "",
    val sharedAt: Long = now(),
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)

@Entity(tableName = "activity_log")
data class ActivityLogEntity(
    @PrimaryKey val id: String = newId(),
    val type: String,
    val description: String,
    val refId: String? = null,
    val createdAt: Long = now(),
    val updatedAt: Long = now(),
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val isDeleted: Boolean = false,
)
