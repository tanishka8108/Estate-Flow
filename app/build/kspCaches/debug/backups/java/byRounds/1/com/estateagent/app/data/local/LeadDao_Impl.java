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
public final class LeadDao_Impl implements LeadDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<LeadEntity> __upsertionAdapterOfLeadEntity;

  public LeadDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfLeadEntity = new EntityUpsertionAdapter<LeadEntity>(new EntityInsertionAdapter<LeadEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `leads` (`id`,`customerId`,`propertyId`,`source`,`status`,`priority`,`followUpDate`,`notes`,`lostReason`,`createdAt`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LeadEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        if (entity.getPropertyId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getPropertyId());
        }
        statement.bindString(4, entity.getSource());
        statement.bindString(5, __LeadStatus_enumToString(entity.getStatus()));
        statement.bindString(6, __Priority_enumToString(entity.getPriority()));
        if (entity.getFollowUpDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getFollowUpDate());
        }
        statement.bindString(8, entity.getNotes());
        statement.bindString(9, entity.getLostReason());
        statement.bindLong(10, entity.getCreatedAt());
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindString(12, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<LeadEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `leads` SET `id` = ?,`customerId` = ?,`propertyId` = ?,`source` = ?,`status` = ?,`priority` = ?,`followUpDate` = ?,`notes` = ?,`lostReason` = ?,`createdAt` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LeadEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getCustomerId());
        if (entity.getPropertyId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getPropertyId());
        }
        statement.bindString(4, entity.getSource());
        statement.bindString(5, __LeadStatus_enumToString(entity.getStatus()));
        statement.bindString(6, __Priority_enumToString(entity.getPriority()));
        if (entity.getFollowUpDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getFollowUpDate());
        }
        statement.bindString(8, entity.getNotes());
        statement.bindString(9, entity.getLostReason());
        statement.bindLong(10, entity.getCreatedAt());
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindString(12, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindString(14, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final LeadEntity l, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfLeadEntity.upsert(l);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LeadRow>> observeRows() {
    final String _sql = "SELECT l.*, c.name AS customerName, p.title AS propertyTitle FROM leads l\n"
            + "        LEFT JOIN customers c ON c.id=l.customerId LEFT JOIN properties p ON p.id=l.propertyId\n"
            + "        WHERE l.isDeleted=0 ORDER BY l.updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"leads", "customers",
        "properties"}, new Callable<List<LeadRow>>() {
      @Override
      @NonNull
      public List<LeadRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfFollowUpDate = CursorUtil.getColumnIndexOrThrow(_cursor, "followUpDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfLostReason = CursorUtil.getColumnIndexOrThrow(_cursor, "lostReason");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final int _cursorIndexOfPropertyTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyTitle");
          final List<LeadRow> _result = new ArrayList<LeadRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LeadRow _item;
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final LeadEntity _tmpLead;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            if (_cursor.isNull(_cursorIndexOfPropertyId)) {
              _tmpPropertyId = null;
            } else {
              _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            }
            final String _tmpSource;
            _tmpSource = _cursor.getString(_cursorIndexOfSource);
            final LeadStatus _tmpStatus;
            _tmpStatus = __LeadStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Priority _tmpPriority;
            _tmpPriority = __Priority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final Long _tmpFollowUpDate;
            if (_cursor.isNull(_cursorIndexOfFollowUpDate)) {
              _tmpFollowUpDate = null;
            } else {
              _tmpFollowUpDate = _cursor.getLong(_cursorIndexOfFollowUpDate);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final String _tmpLostReason;
            _tmpLostReason = _cursor.getString(_cursorIndexOfLostReason);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _tmpLead = new LeadEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpSource,_tmpStatus,_tmpPriority,_tmpFollowUpDate,_tmpNotes,_tmpLostReason,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new LeadRow(_tmpLead,_tmpCustomerName,_tmpPropertyTitle);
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
  public Flow<List<LeadEntity>> observeByCustomer(final String cid) {
    final String _sql = "SELECT * FROM leads WHERE customerId=? AND isDeleted=0 ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, cid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"leads"}, new Callable<List<LeadEntity>>() {
      @Override
      @NonNull
      public List<LeadEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfFollowUpDate = CursorUtil.getColumnIndexOrThrow(_cursor, "followUpDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfLostReason = CursorUtil.getColumnIndexOrThrow(_cursor, "lostReason");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<LeadEntity> _result = new ArrayList<LeadEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LeadEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            if (_cursor.isNull(_cursorIndexOfPropertyId)) {
              _tmpPropertyId = null;
            } else {
              _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            }
            final String _tmpSource;
            _tmpSource = _cursor.getString(_cursorIndexOfSource);
            final LeadStatus _tmpStatus;
            _tmpStatus = __LeadStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Priority _tmpPriority;
            _tmpPriority = __Priority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final Long _tmpFollowUpDate;
            if (_cursor.isNull(_cursorIndexOfFollowUpDate)) {
              _tmpFollowUpDate = null;
            } else {
              _tmpFollowUpDate = _cursor.getLong(_cursorIndexOfFollowUpDate);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final String _tmpLostReason;
            _tmpLostReason = _cursor.getString(_cursorIndexOfLostReason);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new LeadEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpSource,_tmpStatus,_tmpPriority,_tmpFollowUpDate,_tmpNotes,_tmpLostReason,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object getById(final String id, final Continuation<? super LeadEntity> $completion) {
    final String _sql = "SELECT * FROM leads WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<LeadEntity>() {
      @Override
      @Nullable
      public LeadEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfSource = CursorUtil.getColumnIndexOrThrow(_cursor, "source");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfFollowUpDate = CursorUtil.getColumnIndexOrThrow(_cursor, "followUpDate");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfLostReason = CursorUtil.getColumnIndexOrThrow(_cursor, "lostReason");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final LeadEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final String _tmpPropertyId;
            if (_cursor.isNull(_cursorIndexOfPropertyId)) {
              _tmpPropertyId = null;
            } else {
              _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            }
            final String _tmpSource;
            _tmpSource = _cursor.getString(_cursorIndexOfSource);
            final LeadStatus _tmpStatus;
            _tmpStatus = __LeadStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final Priority _tmpPriority;
            _tmpPriority = __Priority_stringToEnum(_cursor.getString(_cursorIndexOfPriority));
            final Long _tmpFollowUpDate;
            if (_cursor.isNull(_cursorIndexOfFollowUpDate)) {
              _tmpFollowUpDate = null;
            } else {
              _tmpFollowUpDate = _cursor.getLong(_cursorIndexOfFollowUpDate);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final String _tmpLostReason;
            _tmpLostReason = _cursor.getString(_cursorIndexOfLostReason);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _result = new LeadEntity(_tmpId,_tmpCustomerId,_tmpPropertyId,_tmpSource,_tmpStatus,_tmpPriority,_tmpFollowUpDate,_tmpNotes,_tmpLostReason,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  private String __LeadStatus_enumToString(@NonNull final LeadStatus _value) {
    switch (_value) {
      case NEW: return "NEW";
      case CONTACTED: return "CONTACTED";
      case INTERESTED: return "INTERESTED";
      case NEGOTIATION: return "NEGOTIATION";
      case CONVERTED: return "CONVERTED";
      case LOST: return "LOST";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __Priority_enumToString(@NonNull final Priority _value) {
    switch (_value) {
      case LOW: return "LOW";
      case MEDIUM: return "MEDIUM";
      case HIGH: return "HIGH";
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

  private LeadStatus __LeadStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "NEW": return LeadStatus.NEW;
      case "CONTACTED": return LeadStatus.CONTACTED;
      case "INTERESTED": return LeadStatus.INTERESTED;
      case "NEGOTIATION": return LeadStatus.NEGOTIATION;
      case "CONVERTED": return LeadStatus.CONVERTED;
      case "LOST": return LeadStatus.LOST;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private Priority __Priority_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "LOW": return Priority.LOW;
      case "MEDIUM": return Priority.MEDIUM;
      case "HIGH": return Priority.HIGH;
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
