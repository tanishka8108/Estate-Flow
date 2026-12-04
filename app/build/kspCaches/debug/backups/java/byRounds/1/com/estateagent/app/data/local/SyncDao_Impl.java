package com.estateagent.app.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class SyncDao_Impl implements SyncDao {
  private final RoomDatabase __db;

  public SyncDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
  }

  @Override
  public Flow<Integer> observePending() {
    final String _sql = "SELECT\n"
            + "      (SELECT COUNT(*) FROM properties WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM property_media WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM customers WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM customer_interests WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM leads WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM follow_ups WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM site_visits WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM transactions WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM collaborating_agents WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM commission_allocations WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM commission_payments WHERE syncStatus!='SYNCED') + (SELECT COUNT(*) FROM share_history WHERE syncStatus!='SYNCED') +\n"
            + "      (SELECT COUNT(*) FROM activity_log WHERE syncStatus!='SYNCED') AS n";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"properties", "property_media",
        "customers", "customer_interests", "leads", "follow_ups", "site_visits", "transactions",
        "collaborating_agents", "commission_allocations", "commission_payments", "share_history",
        "activity_log"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
