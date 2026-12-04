package com.estateagent.app.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DashboardDao_Impl implements DashboardDao {
  private final RoomDatabase __db;

  public DashboardDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
  }

  @Override
  public Flow<DashboardStats> observe(final long now) {
    final String _sql = "SELECT\n"
            + "      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status!='ARCHIVED') AS totalProperties,\n"
            + "      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='AVAILABLE') AS available,\n"
            + "      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='RENTED') AS rented,\n"
            + "      (SELECT COUNT(*) FROM properties WHERE isDeleted=0 AND status='SOLD') AS sold,\n"
            + "      (SELECT COUNT(*) FROM customers WHERE isDeleted=0) AS customers,\n"
            + "      (SELECT COUNT(*) FROM leads WHERE isDeleted=0 AND status NOT IN ('CONVERTED','LOST')) AS activeLeads,\n"
            + "      (SELECT COUNT(*) FROM site_visits WHERE isDeleted=0 AND scheduledAt>=? AND status IN ('SCHEDULED','RESCHEDULED')) AS upcomingVisits,\n"
            + "      (SELECT COUNT(*) FROM follow_ups WHERE isDeleted=0 AND status='PENDING' AND dueAt<=?) AS followUpsDue,\n"
            + "      (SELECT COUNT(*) FROM transactions WHERE isDeleted=0 AND status='COMPLETED') AS completedDeals,\n"
            + "      (SELECT COUNT(*) FROM transactions WHERE isDeleted=0 AND isCollaborative=1 AND status!='CANCELLED') AS collaborativeDeals,\n"
            + "      (SELECT COALESCE(SUM(totalCommission),0) FROM transactions WHERE isDeleted=0 AND status='COMPLETED') AS totalCommission,\n"
            + "      (SELECT COALESCE(SUM(CASE WHEN t.isCollaborative=0 THEN t.totalCommission ELSE\n"
            + "          COALESCE((SELECT SUM(ca.amount) FROM commission_allocations ca JOIN collaborating_agents ag ON ag.id=ca.agentId\n"
            + "                    WHERE ca.transactionId=t.id AND ag.isOwner=1 AND ca.isDeleted=0 AND ag.isDeleted=0),0) END),0)\n"
            + "        FROM transactions t WHERE t.isDeleted=0 AND t.status='COMPLETED') AS yourCommission,\n"
            + "      (SELECT COALESCE(SUM(cp.amount),0) FROM commission_payments cp\n"
            + "        JOIN commission_allocations ca ON ca.id=cp.allocationId JOIN collaborating_agents ag ON ag.id=ca.agentId\n"
            + "        JOIN transactions t ON t.id=ca.transactionId\n"
            + "        WHERE cp.isDeleted=0 AND ca.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED') AS payoutsPaid,\n"
            + "      (SELECT COALESCE(SUM(ca.amount),0) FROM commission_allocations ca\n"
            + "        JOIN collaborating_agents ag ON ag.id=ca.agentId JOIN transactions t ON t.id=ca.transactionId\n"
            + "        WHERE ca.isDeleted=0 AND ag.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED') AS payoutsDue";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    _argIndex = 2;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"properties", "customers", "leads",
        "site_visits", "follow_ups", "transactions", "commission_allocations",
        "collaborating_agents", "commission_payments"}, new Callable<DashboardStats>() {
      @Override
      @NonNull
      public DashboardStats call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfTotalProperties = 0;
          final int _cursorIndexOfAvailable = 1;
          final int _cursorIndexOfRented = 2;
          final int _cursorIndexOfSold = 3;
          final int _cursorIndexOfCustomers = 4;
          final int _cursorIndexOfActiveLeads = 5;
          final int _cursorIndexOfUpcomingVisits = 6;
          final int _cursorIndexOfFollowUpsDue = 7;
          final int _cursorIndexOfCompletedDeals = 8;
          final int _cursorIndexOfCollaborativeDeals = 9;
          final int _cursorIndexOfTotalCommission = 10;
          final int _cursorIndexOfYourCommission = 11;
          final int _cursorIndexOfPayoutsPaid = 12;
          final int _cursorIndexOfPayoutsDue = 13;
          final DashboardStats _result;
          if (_cursor.moveToFirst()) {
            final int _tmpTotalProperties;
            _tmpTotalProperties = _cursor.getInt(_cursorIndexOfTotalProperties);
            final int _tmpAvailable;
            _tmpAvailable = _cursor.getInt(_cursorIndexOfAvailable);
            final int _tmpRented;
            _tmpRented = _cursor.getInt(_cursorIndexOfRented);
            final int _tmpSold;
            _tmpSold = _cursor.getInt(_cursorIndexOfSold);
            final int _tmpCustomers;
            _tmpCustomers = _cursor.getInt(_cursorIndexOfCustomers);
            final int _tmpActiveLeads;
            _tmpActiveLeads = _cursor.getInt(_cursorIndexOfActiveLeads);
            final int _tmpUpcomingVisits;
            _tmpUpcomingVisits = _cursor.getInt(_cursorIndexOfUpcomingVisits);
            final int _tmpFollowUpsDue;
            _tmpFollowUpsDue = _cursor.getInt(_cursorIndexOfFollowUpsDue);
            final int _tmpCompletedDeals;
            _tmpCompletedDeals = _cursor.getInt(_cursorIndexOfCompletedDeals);
            final int _tmpCollaborativeDeals;
            _tmpCollaborativeDeals = _cursor.getInt(_cursorIndexOfCollaborativeDeals);
            final double _tmpTotalCommission;
            _tmpTotalCommission = _cursor.getDouble(_cursorIndexOfTotalCommission);
            final double _tmpYourCommission;
            _tmpYourCommission = _cursor.getDouble(_cursorIndexOfYourCommission);
            final double _tmpPayoutsPaid;
            _tmpPayoutsPaid = _cursor.getDouble(_cursorIndexOfPayoutsPaid);
            final double _tmpPayoutsDue;
            _tmpPayoutsDue = _cursor.getDouble(_cursorIndexOfPayoutsDue);
            _result = new DashboardStats(_tmpTotalProperties,_tmpAvailable,_tmpRented,_tmpSold,_tmpCustomers,_tmpActiveLeads,_tmpUpcomingVisits,_tmpFollowUpsDue,_tmpCompletedDeals,_tmpCollaborativeDeals,_tmpTotalCommission,_tmpYourCommission,_tmpPayoutsPaid,_tmpPayoutsDue);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
