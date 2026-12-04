package com.estateagent.app.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PropertyDao {
    @Query("""SELECT * FROM properties WHERE isDeleted = 0 AND status != 'ARCHIVED'
        AND (:q = '' OR title LIKE '%' || :q || '%' OR location LIKE '%' || :q || '%' OR landmarks LIKE '%' || :q || '%')
        ORDER BY updatedAt DESC""")
    fun observe(q: String): Flow<List<PropertyEntity>>

    @Query("SELECT * FROM properties WHERE id = :id") fun observeById(id: String): Flow<PropertyEntity?>
    @Query("SELECT * FROM properties WHERE id = :id") suspend fun getById(id: String): PropertyEntity?
    @Upsert suspend fun upsert(p: PropertyEntity)
    @Query("UPDATE properties SET status='ARCHIVED', updatedAt=:t, syncStatus='PENDING' WHERE id=:id")
    suspend fun archive(id: String, t: Long = System.currentTimeMillis())
}

@Dao
interface MediaDao {
    @Query("SELECT * FROM property_media WHERE propertyId=:pid AND isDeleted=0 ORDER BY sortOrder")
    fun observe(pid: String): Flow<List<PropertyMediaEntity>>
    @Upsert suspend fun upsert(m: PropertyMediaEntity)
    @Query("SELECT COUNT(*) FROM property_media WHERE propertyId=:pid AND isDeleted=0") suspend fun count(pid: String): Int
    @Query("UPDATE property_media SET isDeleted=1, syncStatus='PENDING', updatedAt=:t WHERE id=:id")
    suspend fun softDelete(id: String, t: Long = System.currentTimeMillis())
    @Query("UPDATE property_media SET isCover = (id = :id), syncStatus='PENDING', updatedAt=:t WHERE propertyId=:pid AND type='PHOTO'")
    suspend fun setCover(pid: String, id: String, t: Long = System.currentTimeMillis())
}








@Dao
interface ShareHistoryDao {
    @Upsert suspend fun upsert(s: ShareHistoryEntity)
    @Query("SELECT * FROM share_history WHERE propertyId=:pid AND isDeleted=0 ORDER BY sharedAt DESC")
    fun observe(pid: String): Flow<List<ShareHistoryEntity>>
}

data class LeadRow(@Embedded val lead: LeadEntity, val customerName: String?, val propertyTitle: String?)
data class FollowUpRow(@Embedded val followUp: FollowUpEntity, val customerName: String?, val customerPhone: String?)
data class VisitRow(@Embedded val visit: SiteVisitEntity, val customerName: String?, val customerPhone: String?, val propertyTitle: String?)

@Dao
interface CustomerDao {
    @Query("""SELECT * FROM customers WHERE isDeleted=0 AND (:q='' OR name LIKE '%'||:q||'%'
        OR phone LIKE '%'||:q||'%' OR preferredLocation LIKE '%'||:q||'%') ORDER BY name""")
    fun observe(q: String): Flow<List<CustomerEntity>>
    @Query("SELECT * FROM customers WHERE isDeleted=0 ORDER BY name") fun observeAll(): Flow<List<CustomerEntity>>
    @Query("SELECT * FROM customers WHERE id=:id") fun observeById(id: String): Flow<CustomerEntity?>
    @Query("SELECT * FROM customers WHERE id=:id") suspend fun getById(id: String): CustomerEntity?
    @Upsert suspend fun upsert(c: CustomerEntity)
}

@Dao
interface CustomerInterestDao {
    @Query("""SELECT p.* FROM properties p INNER JOIN customer_interests ci ON ci.propertyId=p.id
        WHERE ci.customerId=:cid AND ci.isDeleted=0 AND p.isDeleted=0""")
    fun observeProperties(cid: String): Flow<List<PropertyEntity>>
    @Query("SELECT * FROM customer_interests WHERE customerId=:cid AND propertyId=:pid LIMIT 1")
    suspend fun find(cid: String, pid: String): CustomerInterestEntity?
    @Upsert suspend fun upsert(i: CustomerInterestEntity)
}

@Dao
interface LeadDao {
    @Query("""SELECT l.*, c.name AS customerName, p.title AS propertyTitle FROM leads l
        LEFT JOIN customers c ON c.id=l.customerId LEFT JOIN properties p ON p.id=l.propertyId
        WHERE l.isDeleted=0 ORDER BY l.updatedAt DESC""")
    fun observeRows(): Flow<List<LeadRow>>
    @Query("SELECT * FROM leads WHERE customerId=:cid AND isDeleted=0 ORDER BY updatedAt DESC")
    fun observeByCustomer(cid: String): Flow<List<LeadEntity>>
    @Query("SELECT * FROM leads WHERE id=:id") suspend fun getById(id: String): LeadEntity?
    @Upsert suspend fun upsert(l: LeadEntity)
}

@Dao
interface FollowUpDao {
    @Query("""SELECT f.*, c.name AS customerName, c.phone AS customerPhone FROM follow_ups f
        LEFT JOIN customers c ON c.id=f.customerId WHERE f.isDeleted=0
        ORDER BY (f.status != 'PENDING'), CASE WHEN f.status='PENDING' THEN f.dueAt ELSE -f.dueAt END""")
    fun observeRows(): Flow<List<FollowUpRow>>
    @Query("""SELECT f.*, c.name AS customerName, c.phone AS customerPhone FROM follow_ups f
        LEFT JOIN customers c ON c.id=f.customerId WHERE f.isDeleted=0 AND f.status='PENDING'""")
    suspend fun pendingRows(): List<FollowUpRow>
    @Query("SELECT * FROM follow_ups WHERE customerId=:cid AND isDeleted=0 ORDER BY dueAt DESC")
    fun observeByCustomer(cid: String): Flow<List<FollowUpEntity>>
    @Query("SELECT * FROM follow_ups WHERE id=:id") suspend fun getById(id: String): FollowUpEntity?
    @Upsert suspend fun upsert(f: FollowUpEntity)
}

@Dao
interface SiteVisitDao {
    @Query("""SELECT v.*, c.name AS customerName, c.phone AS customerPhone, p.title AS propertyTitle FROM site_visits v
        LEFT JOIN customers c ON c.id=v.customerId LEFT JOIN properties p ON p.id=v.propertyId
        WHERE v.isDeleted=0
        ORDER BY (v.scheduledAt < :now), CASE WHEN v.scheduledAt >= :now THEN v.scheduledAt ELSE -v.scheduledAt END""")
    fun observeRows(now: Long): Flow<List<VisitRow>>
    @Query("""SELECT v.*, c.name AS customerName, c.phone AS customerPhone, p.title AS propertyTitle FROM site_visits v
        LEFT JOIN customers c ON c.id=v.customerId LEFT JOIN properties p ON p.id=v.propertyId
        WHERE v.isDeleted=0 AND v.scheduledAt >= :now AND v.status IN ('SCHEDULED','RESCHEDULED')""")
    suspend fun upcomingRows(now: Long): List<VisitRow>
    @Query("SELECT * FROM site_visits WHERE customerId=:cid AND isDeleted=0 ORDER BY scheduledAt DESC")
    fun observeByCustomer(cid: String): Flow<List<SiteVisitEntity>>
    @Query("SELECT * FROM site_visits WHERE id=:id") suspend fun getById(id: String): SiteVisitEntity?
    @Upsert suspend fun upsert(v: SiteVisitEntity)
}

data class TransactionRow(@Embedded val txn: TransactionEntity, val propertyTitle: String?, val customerName: String?)

@Dao
interface TransactionDao {
    @Query("""SELECT t.*, p.title AS propertyTitle, c.name AS customerName FROM transactions t
        LEFT JOIN properties p ON p.id=t.propertyId LEFT JOIN customers c ON c.id=t.customerId
        WHERE t.isDeleted=0 ORDER BY t.transactionDate DESC""")
    fun observeRows(): Flow<List<TransactionRow>>
    @Query("""SELECT t.*, p.title AS propertyTitle, c.name AS customerName FROM transactions t
        LEFT JOIN properties p ON p.id=t.propertyId LEFT JOIN customers c ON c.id=t.customerId
        WHERE t.id=:id""")
    fun observeRowById(id: String): Flow<TransactionRow?>
    @Query("SELECT * FROM transactions WHERE id=:id") suspend fun getById(id: String): TransactionEntity?
    @Upsert suspend fun upsert(t: TransactionEntity)

    @Query("SELECT * FROM collaborating_agents WHERE transactionId=:tid AND isDeleted=0 ORDER BY isOwner DESC, name")
    fun observeAgents(tid: String): Flow<List<CollaboratingAgentEntity>>
    @Upsert suspend fun upsertAgent(a: CollaboratingAgentEntity)

    @Query("SELECT * FROM commission_allocations WHERE transactionId=:tid AND isDeleted=0")
    fun observeAllocations(tid: String): Flow<List<CommissionAllocationEntity>>
    @Query("SELECT * FROM commission_allocations WHERE transactionId=:tid AND isDeleted=0")
    suspend fun allocationsOnce(tid: String): List<CommissionAllocationEntity>
    @Upsert suspend fun upsertAllocation(a: CommissionAllocationEntity)

    @Query("""SELECT cp.* FROM commission_payments cp INNER JOIN commission_allocations ca ON ca.id=cp.allocationId
        WHERE ca.transactionId=:tid AND cp.isDeleted=0 ORDER BY cp.paidAt DESC""")
    fun observePayments(tid: String): Flow<List<CommissionPaymentEntity>>
    @Upsert suspend fun upsertPayment(p: CommissionPaymentEntity)
}

@Dao
interface ActivityLogDao {
    @Upsert suspend fun upsert(a: ActivityLogEntity)
    @Query("SELECT * FROM activity_log WHERE refId=:ref AND isDeleted=0 ORDER BY createdAt DESC")
    fun observeByRef(ref: String): Flow<List<ActivityLogEntity>>
}

data class DashboardStats(
    val totalProperties: Int, val available: Int, val rented: Int, val sold: Int,
    val customers: Int, val activeLeads: Int, val upcomingVisits: Int, val followUpsDue: Int,
    val completedDeals: Int, val collaborativeDeals: Int,
    val totalCommission: Double, val yourCommission: Double, val payoutsPaid: Double, val payoutsDue: Double,
)

// "Your commission": whole commission on individual deals, your own share on collaborative deals.
// "Payouts": amounts owed to / paid to OTHER agents on collaborative deals.
@Dao
interface DashboardDao {
    @Query("""SELECT
      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status!='ARCHIVED') AS totalProperties,
      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='AVAILABLE') AS available,
      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='RENTED') AS rented,
      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='SOLD') AS sold,
      (SELECT COUNT(*) FROM customers WHERE isDeleted=0) AS customers,
      (SELECT COUNT(*) FROM leads WHERE isDeleted=0 AND status NOT IN ('CONVERTED','LOST')) AS activeLeads,
      (SELECT COUNT(*) FROM site_visits WHERE isDeleted=0 AND scheduledAt>=:now AND status IN ('SCHEDULED','RESCHEDULED')) AS upcomingVisits,
      (SELECT COUNT(*) FROM follow_ups WHERE isDeleted=0 AND status='PENDING' AND dueAt<=:now) AS followUpsDue,
      (SELECT COUNT(*) FROM transactions WHERE isDeleted=0 AND status='COMPLETED') AS completedDeals,
      (SELECT COUNT(*) FROM transactions WHERE isDeleted=0 AND isCollaborative=1 AND status!='CANCELLED') AS collaborativeDeals,
      (SELECT COALESCE(SUM(totalCommission),0) FROM transactions WHERE isDeleted=0 AND status='COMPLETED') AS totalCommission,
      (SELECT COALESCE(SUM(CASE WHEN t.isCollaborative=0 THEN t.totalCommission ELSE
          COALESCE((SELECT SUM(ca.amount) FROM commission_allocations ca JOIN collaborating_agents ag ON ag.id=ca.agentId
                    WHERE ca.transactionId=t.id AND ag.isOwner=1 AND ca.isDeleted=0 AND ag.isDeleted=0),0) END),0)
        FROM transactions t WHERE t.isDeleted=0 AND t.status='COMPLETED') AS yourCommission,
      (SELECT COALESCE(SUM(cp.amount),0) FROM commission_payments cp
        JOIN commission_allocations ca ON ca.id=cp.allocationId JOIN collaborating_agents ag ON ag.id=ca.agentId
        JOIN transactions t ON t.id=ca.transactionId
        WHERE cp.isDeleted=0 AND ca.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED') AS payoutsPaid,
      (SELECT COALESCE(SUM(ca.amount),0) FROM commission_allocations ca
        JOIN collaborating_agents ag ON ag.id=ca.agentId JOIN transactions t ON t.id=ca.transactionId
        WHERE ca.isDeleted=0 AND ag.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED') AS payoutsDue""")
    fun observe(now: Long): Flow<DashboardStats>
}

data class PayoutRow(val agentName: String, val propertyTitle: String?, val transactionId: String, val amount: Double, val paid: Double)

@Dao
interface ReportDao {
    @Query("SELECT * FROM properties WHERE isDeleted=0") suspend fun properties(): List<PropertyEntity>
    @Query("SELECT * FROM customers WHERE isDeleted=0") suspend fun customers(): List<CustomerEntity>
    @Query("SELECT * FROM leads WHERE isDeleted=0") suspend fun leads(): List<LeadEntity>
    @Query("SELECT * FROM site_visits WHERE isDeleted=0") suspend fun visits(): List<SiteVisitEntity>
    @Query("SELECT * FROM transactions WHERE isDeleted=0") suspend fun transactions(): List<TransactionEntity>
    @Query("SELECT * FROM collaborating_agents WHERE isDeleted=0") suspend fun agents(): List<CollaboratingAgentEntity>
    @Query("SELECT * FROM commission_allocations WHERE isDeleted=0") suspend fun allocations(): List<CommissionAllocationEntity>
    @Query("SELECT * FROM commission_payments WHERE isDeleted=0") suspend fun payments(): List<CommissionPaymentEntity>

    @Query("""SELECT ag.name AS agentName, p.title AS propertyTitle, t.id AS transactionId, ca.amount AS amount,
        COALESCE((SELECT SUM(cp.amount) FROM commission_payments cp WHERE cp.allocationId=ca.id AND cp.isDeleted=0),0) AS paid
        FROM commission_allocations ca JOIN collaborating_agents ag ON ag.id=ca.agentId
        JOIN transactions t ON t.id=ca.transactionId LEFT JOIN properties p ON p.id=t.propertyId
        WHERE ca.isDeleted=0 AND ag.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED'""")
    fun observePayouts(): Flow<List<PayoutRow>>
}

@Dao
interface SyncDao {
    @Query("""SELECT
      (SELECT COUNT(*) FROM properties WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM property_media WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM customers WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM customer_interests WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM leads WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM follow_ups WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM site_visits WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM transactions WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM collaborating_agents WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM commission_allocations WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM commission_payments WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM share_history WHERE syncStatus!='SYNCED') +
      (SELECT COUNT(*) FROM activity_log WHERE syncStatus!='SYNCED') AS n""")
    fun observePending(): Flow<Int>
}
