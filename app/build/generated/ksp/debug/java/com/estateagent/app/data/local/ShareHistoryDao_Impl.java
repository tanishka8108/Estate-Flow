package com.estateagent.app.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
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
public final class ShareHistoryDao_Impl implements ShareHistoryDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<ShareHistoryEntity> __upsertionAdapterOfShareHistoryEntity;

  public ShareHistoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfShareHistoryEntity = new EntityUpsertionAdapter<ShareHistoryEntity>(new EntityInsertionAdapter<ShareHistoryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `share_history` (`id`,`propertyId`,`customerId`,`targetLabel`,`mediaCount`,`message`,`sharedAt`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ShareHistoryEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        if (entity.getCustomerId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCustomerId());
        }
        statement.bindString(4, entity.getTargetLabel());
        statement.bindLong(5, entity.getMediaCount());
        statement.bindString(6, entity.getMessage());
        statement.bindLong(7, entity.getSharedAt());
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<ShareHistoryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `share_history` SET `id` = ?,`propertyId` = ?,`customerId` = ?,`targetLabel` = ?,`mediaCount` = ?,`message` = ?,`sharedAt` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ShareHistoryEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        if (entity.getCustomerId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCustomerId());
        }
        statement.bindString(4, entity.getTargetLabel());
        statement.bindLong(5, entity.getMediaCount());
        statement.bindString(6, entity.getMessage());
        statement.bindLong(7, entity.getSharedAt());
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindString(11, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final ShareHistoryEntity s, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfShareHistoryEntity.upsert(s);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ShareHistoryEntity>> observe(final String pid) {
    final String _sql = "SELECT * FROM share_history WHERE propertyId=? AND isDeleted=0 ORDER BY sharedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, pid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"share_history"}, new Callable<List<ShareHistoryEntity>>() {
      @Override
      @NonNull
      public List<ShareHistoryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfTargetLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "targetLabel");
          final int _cursorIndexOfMediaCount = CursorUtil.getColumnIndexOrThrow(_cursor, "mediaCount");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfSharedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sharedAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<ShareHistoryEntity> _result = new ArrayList<ShareHistoryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ShareHistoryEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final String _tmpCustomerId;
            if (_cursor.isNull(_cursorIndexOfCustomerId)) {
              _tmpCustomerId = null;
            } else {
              _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            }
            final String _tmpTargetLabel;
            _tmpTargetLabel = _cursor.getString(_cursorIndexOfTargetLabel);
            final int _tmpMediaCount;
            _tmpMediaCount = _cursor.getInt(_cursorIndexOfMediaCount);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final long _tmpSharedAt;
            _tmpSharedAt = _cursor.getLong(_cursorIndexOfSharedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new ShareHistoryEntity(_tmpId,_tmpPropertyId,_tmpCustomerId,_tmpTargetLabel,_tmpMediaCount,_tmpMessage,_tmpSharedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __SyncStatus_enumToString(@NonNull final SyncStatus _value) {
    switch (_value) {
      case SYNCED: return "SYNCED";
      case PENDING: return "PENDING";
      case FAILED: return "FAILED";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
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
