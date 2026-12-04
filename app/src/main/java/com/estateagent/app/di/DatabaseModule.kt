package com.estateagent.app.di

import android.content.Context
import androidx.room.Room
import com.estateagent.app.data.local.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun db(@ApplicationContext c: Context): AppDatabase =
        Room.databaseBuilder(c, AppDatabase::class.java, "estate.db").build()

    @Provides fun property(db: AppDatabase) = db.propertyDao()
    @Provides fun media(db: AppDatabase) = db.mediaDao()
    @Provides fun customer(db: AppDatabase) = db.customerDao()
    @Provides fun lead(db: AppDatabase) = db.leadDao()
    @Provides fun followUp(db: AppDatabase) = db.followUpDao()
    @Provides fun visit(db: AppDatabase) = db.siteVisitDao()
    @Provides fun transaction(db: AppDatabase) = db.transactionDao()
    @Provides fun dashboard(db: AppDatabase) = db.dashboardDao()
    @Provides fun shareHistory(db: AppDatabase) = db.shareHistoryDao()
    @Provides fun customerInterest(db: AppDatabase) = db.customerInterestDao()
    @Provides fun activityLog(db: AppDatabase) = db.activityLogDao()
    @Provides fun report(db: AppDatabase) = db.reportDao()
    @Provides fun sync(db: AppDatabase) = db.syncDao()
}
