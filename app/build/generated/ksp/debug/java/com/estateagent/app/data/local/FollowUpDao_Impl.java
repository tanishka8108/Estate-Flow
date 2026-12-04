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
import java.lang.Long;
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
public final class FollowUpDao_Impl implements FollowUpDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<FollowUpEntity> __upsertionAdapterOfFollowUpEntity;

  public FollowUpDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfFollowUpEntity = new EntityUpsertionAdapter<FollowUpEntity>(new EntityInsertionAdapter<FollowUpEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `follow_ups` (`id`,`customerId`,`leadId`,`dueAt`,`notes`,`status`,`completedAt`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FollowUpEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        if (entity.getLeadId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLeadId());
        }
        statement.bindLong(4, entity.getDueAt());
        statement.bindString(5, entity.getNotes());
        statement.bindString(6, __FollowUpStatus_enumToString(entity.getStatus()));
        if (entity.getCompletedAt() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getCompletedAt());
        }
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<FollowUpEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `follow_ups` SET `id` = ?,`customerId` = ?,`leadId` = ?,`dueAt` = ?,`notes` = ?,`status` = ?,`completedAt` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FollowUpEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        if (entity.getLeadId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLeadId());
        }
        statement.bindLong(4, entity.getDueAt());
        statement.bindString(5, entity.getNotes());
        statement.bindString(6, __FollowUpStatus_enumToString(entity.getStatus()));
        if (entity.getCompletedAt() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getCompletedAt());
        }
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindString(11, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final FollowUpEntity f, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfFollowUpEntity.upsert(f);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<FollowUpRow>> observeRows() {
    final String _sql = "SELECT f.*, c.name AS customerName, c.phone AS customerPhone FROM follow_ups f\n"
            + "        LEFT JOIN customers c ON c.id=f.customerId WHERE f.isDeleted=0\n"
            + "        ORDER BY (f.status != 'PENDING'), CASE WHEN f.status='PENDING' THEN f.dueAt ELSE -f.dueAt END";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"follow_ups",
        "customers"}, new Callable<List<FollowUpRow>>() {
      @Override
      @NonNull
      public List<FollowUpRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfLeadId = CursorUtil.getColumnIndexOrThrow(_cursor, "leadId");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "dueAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfCustomerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "customerPhone");
          final List<FollowUpRow> _result = new ArrayList<FollowUpRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FollowUpRow _item;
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
            final FollowUpEntity _tmpFollowUp;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpLeadId;
            if (_cursor.isNull(_cursorIndexOfLeadId)) {
              _tmpLeadId = null;
            } else {
              _tmpLeadId = _cursor.getString(_cursorIndexOfLeadId);
            }
            final long _tmpDueAt;
            _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final FollowUpStatus _tmpStatus;
            _tmpStatus = __FollowUpStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _tmpFollowUp = new FollowUpEntity(_tmpId,_tmpCustomerId,_tmpLeadId,_tmpDueAt,_tmpNotes,_tmpStatus,_tmpCompletedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new FollowUpRow(_tmpFollowUp,_tmpCustomerName,_tmpCustomerPhone);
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
  public Object pendingRows(final Continuation<? super List<FollowUpRow>> $completion) {
    final String _sql = "SELECT f.*, c.name AS customerName, c.phone AS customerPhone FROM follow_ups f\n"
            + "        LEFT JOIN customers c ON c.id=f.customerId WHERE f.isDeleted=0 AND f.status='PENDING'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<FollowUpRow>>() {
      @Override
      @NonNull
      public List<FollowUpRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfLeadId = CursorUtil.getColumnIndexOrThrow(_cursor, "leadId");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "dueAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfCustomerPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "customerPhone");
          final List<FollowUpRow> _result = new ArrayList<FollowUpRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FollowUpRow _item;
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
            final FollowUpEntity _tmpFollowUp;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpLeadId;
            if (_cursor.isNull(_cursorIndexOfLeadId)) {
              _tmpLeadId = null;
            } else {
              _tmpLeadId = _cursor.getString(_cursorIndexOfLeadId);
            }
            final long _tmpDueAt;
            _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final FollowUpStatus _tmpStatus;
            _tmpStatus = __FollowUpStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _tmpFollowUp = new FollowUpEntity(_tmpId,_tmpCustomerId,_tmpLeadId,_tmpDueAt,_tmpNotes,_tmpStatus,_tmpCompletedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new FollowUpRow(_tmpFollowUp,_tmpCustomerName,_tmpCustomerPhone);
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
  public Flow<List<FollowUpEntity>> observeByCustomer(final String cid) {
    final String _sql = "SELECT * FROM follow_ups WHERE customerId=? AND isDeleted=0 ORDER BY dueAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, cid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"follow_ups"}, new Callable<List<FollowUpEntity>>() {
      @Override
      @NonNull
      public List<FollowUpEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfLeadId = CursorUtil.getColumnIndexOrThrow(_cursor, "leadId");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "dueAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<FollowUpEntity> _result = new ArrayList<FollowUpEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FollowUpEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpLeadId;
            if (_cursor.isNull(_cursorIndexOfLeadId)) {
              _tmpLeadId = null;
            } else {
              _tmpLeadId = _cursor.getString(_cursorIndexOfLeadId);
            }
            final long _tmpDueAt;
            _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final FollowUpStatus _tmpStatus;
            _tmpStatus = __FollowUpStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new FollowUpEntity(_tmpId,_tmpCustomerId,_tmpLeadId,_tmpDueAt,_tmpNotes,_tmpStatus,_tmpCompletedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object getById(final String id, final Continuation<? super FollowUpEntity> $completion) {
    final String _sql = "SELECT * FROM follow_ups WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<FollowUpEntity>() {
      @Override
      @Nullable
      public FollowUpEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfLeadId = CursorUtil.getColumnIndexOrThrow(_cursor, "leadId");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "dueAt");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completedAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final FollowUpEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpLeadId;
            if (_cursor.isNull(_cursorIndexOfLeadId)) {
              _tmpLeadId = null;
            } else {
              _tmpLeadId = _cursor.getString(_cursorIndexOfLeadId);
            }
            final long _tmpDueAt;
            _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final FollowUpStatus _tmpStatus;
            _tmpStatus = __FollowUpStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _result = new FollowUpEntity(_tmpId,_tmpCustomerId,_tmpLeadId,_tmpDueAt,_tmpNotes,_tmpStatus,_tmpCompletedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  private String __FollowUpStatus_enumToString(@NonNull final FollowUpStatus _value) {
    switch (_value) {
      case PENDING: return "PENDING";
      case DONE: return "DONE";
      case CANCELLED: return "CANCELLED";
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

  private FollowUpStatus __FollowUpStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PENDING": return FollowUpStatus.PENDING;
      case "DONE": return FollowUpStatus.DONE;
      case "CANCELLED": return FollowUpStatus.CANCELLED;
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
