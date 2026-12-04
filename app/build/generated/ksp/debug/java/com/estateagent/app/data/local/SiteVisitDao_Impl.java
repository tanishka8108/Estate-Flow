package com.estateagent.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SiteVisitDao_Impl implements SiteVisitDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<SiteVisitEntity> __upsertionAdapterOfSiteVisitEntity;

  public SiteVisitDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfSiteVisitEntity = new EntityUpsertionAdapter<SiteVisitEntity>(new EntityInsertionAdapter<SiteVisitEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `site_visits` (`id`,`customerId`,`propertyId`,`scheduledAt`,`meetingLocation`,`status`,`feedback`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SiteVisitEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        statement.bindString(3, entity.getPropertyId());
        statement.bindLong(4, entity.getScheduledAt());
        statement.bindString(5, entity.getMeetingLocation());
        statement.bindString(6, __VisitStatus_enumToString(entity.getStatus()));
        statement.bindString(7, entity.getFeedback());
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<SiteVisitEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `site_visits` SET `id` = ?,`customerId` = ?,`propertyId` = ?,`scheduledAt` = ?,`meetingLocation` = ?,`status` = ?,`feedback` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SiteVisitEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        statement.bindString(3, entity.getPropertyId());
        statement.bindLong(4, entity.getScheduledAt());
        statement.bindString(5, entity.getMeetingLocation());
        statement.bindString(6, __VisitStatus_enumToString(entity.getStatus()));
        statement.bindString(7, entity.getFeedback());
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindString(11, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final SiteVisitEntity v, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfSiteVisitEntity.upsert(v);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VisitRow>> observeRows(final long now) {
    final String _sql = "SELECT v.*, c.name AS customerName, c.phone AS customerPhone, p.title AS propertyTitle FROM site_visits v\n"
            + "        LEFT JOIN customers c ON c.id=v.customerId LEFT JOIN properties p ON p.id=v.propertyId\n"
            + "        WHERE v.isDeleted=0\n"
            + "        ORDER BY (v.scheduledAt < ?), CASE WHEN v.scheduledAt >= ? THEN v.scheduledAt ELSE -v.scheduledAt END";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    _argIndex = 2;
    _statement.bindLong(_argIndex, now);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"site_visits", "customers",
        "properties"}, new Callable<List<VisitRow>>() {
      @Override
      @NonNull
      public List<VisitRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfScheduledAt = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledAt");
          final int _cursorIndexOfMeetingLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "meetingLocation");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfCustomerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "customerPhone");
          final int _cursorIndexOfPropertyTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyTitle");
          final List<VisitRow> _result = new ArrayList<VisitRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitRow _item;
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final String _tmpCustomerPhone;
            if (_cursor.isNull(_cursorIndexOfCustomerPhone)) {
              _tmpCustomerPhone = null;
            } else {
              _tmpCustomerPhone = _cursor.getString(_cursorIndexOfCustomerPhone);
            }
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final SiteVisitEntity _tmpVisit;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final long _tmpScheduledAt;
            _tmpScheduledAt = _cursor.getLong(_cursorIndexOfScheduledAt);
            final String _tmpMeetingLocation;
            _tmpMeetingLocation = _cursor.getString(_cursorIndexOfMeetingLocation);
            final VisitStatus _tmpStatus;
            _tmpStatus = __VisitStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _tmpVisit = new SiteVisitEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpScheduledAt,_tmpMeetingLocation,_tmpStatus,_tmpFeedback,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new VisitRow(_tmpVisit,_tmpCustomerName,_tmpCustomerPhone,_tmpPropertyTitle);
            _result.add(_item);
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

  @Override
  public Object upcomingRows(final long now,
      final Continuation<? super List<VisitRow>> $completion) {
    final String _sql = "SELECT v.*, c.name AS customerName, c.phone AS customerPhone, p.title AS propertyTitle FROM site_visits v\n"
            + "        LEFT JOIN customers c ON c.id=v.customerId LEFT JOIN properties p ON p.id=v.propertyId\n"
            + "        WHERE v.isDeleted=0 AND v.scheduledAt >= ? AND v.status IN ('SCHEDULED','RESCHEDULED')";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<VisitRow>>() {
      @Override
      @NonNull
      public List<VisitRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfScheduledAt = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledAt");
          final int _cursorIndexOfMeetingLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "meetingLocation");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfCustomerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "customerPhone");
          final int _cursorIndexOfPropertyTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyTitle");
          final List<VisitRow> _result = new ArrayList<VisitRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitRow _item;
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final String _tmpCustomerPhone;
            if (_cursor.isNull(_cursorIndexOfCustomerPhone)) {
              _tmpCustomerPhone = null;
            } else {
              _tmpCustomerPhone = _cursor.getString(_cursorIndexOfCustomerPhone);
            }
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final SiteVisitEntity _tmpVisit;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final long _tmpScheduledAt;
            _tmpScheduledAt = _cursor.getLong(_cursorIndexOfScheduledAt);
            final String _tmpMeetingLocation;
            _tmpMeetingLocation = _cursor.getString(_cursorIndexOfMeetingLocation);
            final VisitStatus _tmpStatus;
            _tmpStatus = __VisitStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _tmpVisit = new SiteVisitEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpScheduledAt,_tmpMeetingLocation,_tmpStatus,_tmpFeedback,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new VisitRow(_tmpVisit,_tmpCustomerName,_tmpCustomerPhone,_tmpPropertyTitle);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SiteVisitEntity>> observeByCustomer(final String cid) {
    final String _sql = "SELECT * FROM site_visits WHERE customerId=? AND isDeleted=0 ORDER BY scheduledAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, cid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"site_visits"}, new Callable<List<SiteVisitEntity>>() {
      @Override
      @NonNull
      public List<SiteVisitEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfScheduledAt = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledAt");
          final int _cursorIndexOfMeetingLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "meetingLocation");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<SiteVisitEntity> _result = new ArrayList<SiteVisitEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SiteVisitEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final long _tmpScheduledAt;
            _tmpScheduledAt = _cursor.getLong(_cursorIndexOfScheduledAt);
            final String _tmpMeetingLocation;
            _tmpMeetingLocation = _cursor.getString(_cursorIndexOfMeetingLocation);
            final VisitStatus _tmpStatus;
            _tmpStatus = __VisitStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new SiteVisitEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpScheduledAt,_tmpMeetingLocation,_tmpStatus,_tmpFeedback,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _result.add(_item);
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

  @Override
  public Object getById(final String id, final Continuation<? super SiteVisitEntity> $completion) {
    final String _sql = "SELECT * FROM site_visits WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SiteVisitEntity>() {
      @Override
      @Nullable
      public SiteVisitEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfScheduledAt = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduledAt");
          final int _cursorIndexOfMeetingLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "meetingLocation");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFeedback = CursorUtil.getColumnIndexOrThrow(_cursor, "feedback");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final SiteVisitEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final long _tmpScheduledAt;
            _tmpScheduledAt = _cursor.getLong(_cursorIndexOfScheduledAt);
            final String _tmpMeetingLocation;
            _tmpMeetingLocation = _cursor.getString(_cursorIndexOfMeetingLocation);
            final VisitStatus _tmpStatus;
            _tmpStatus = __VisitStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final String _tmpFeedback;
            _tmpFeedback = _cursor.getString(_cursorIndexOfFeedback);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _result = new SiteVisitEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpScheduledAt,_tmpMeetingLocation,_tmpStatus,_tmpFeedback,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __VisitStatus_enumToString(@NonNull final VisitStatus _value) {
    switch (_value) {
      case SCHEDULED: return "SCHEDULED";
      case COMPLETED: return "COMPLETED";
      case CANCELLED: return "CANCELLED";
      case RESCHEDULED: return "RESCHEDULED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __SyncStatus_enumToString(@NonNull final SyncStatus _value) {
    switch (_value) {
      case SYNCED: return "SYNCED";
      case PENDING: return "PENDING";
      case FAILED: return "FAILED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private VisitStatus __VisitStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "SCHEDULED": return VisitStatus.SCHEDULED;
      case "COMPLETED": return VisitStatus.COMPLETED;
      case "CANCELLED": return VisitStatus.CANCELLED;
      case "RESCHEDULED": return VisitStatus.RESCHEDULED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private SyncStatus __SyncStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "SYNCED": return SyncStatus.SYNCED;
      case "PENDING": return SyncStatus.PENDING;
      case "FAILED": return SyncStatus.FAILED;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
