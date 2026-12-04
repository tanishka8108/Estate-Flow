package com.estateagent.app.data.local

import androidx.room.*

class Converters {
    @TypeConverter fun fromList(v: List<String>): String = v.joinToString("|")
    @TypeConverter fun toList(s: String): List<String> = if (s.isBlank()) emptyList() else s.split("|")
}

@Database(
    entities = [
        PropertyEntity::class, PropertyMediaEntity::class, CustomerEntity::class, CustomerInterestEntity::class,
        LeadEntity::class, FollowUpEntity::class, SiteVisitEntity::class, TransactionEntity::class,
        CollaboratingAgentEntity::class, CommissionAllocationEntity::class, CommissionPaymentEntity::class,
        ShareHistoryEntity::class, ActivityLogEntity::class,
    ],
    version = 2, exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun propertyDao(): PropertyDao
    abstract fun mediaDao(): MediaDao
    abstract fun customerDao(): CustomerDao
    abstract fun leadDao(): LeadDao
    abstract fun followUpDao(): FollowUpDao
    abstract fun siteVisitDao(): SiteVisitDao
    abstract fun transactionDao(): TransactionDao
    abstract fun dashboardDao(): DashboardDao
    abstract fun shareHistoryDao(): ShareHistoryDao
    abstract fun customerInterestDao(): CustomerInterestDao
    abstract fun activityLogDao(): ActivityLogDao
    abstract fun reportDao(): ReportDao
    abstract fun syncDao(): SyncDao
}
