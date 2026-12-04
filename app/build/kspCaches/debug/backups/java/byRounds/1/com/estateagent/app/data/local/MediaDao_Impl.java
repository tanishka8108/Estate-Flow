package com.estateagent.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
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
public final class MediaDao_Impl implements MediaDao {
  private final RoomDatabase __db;

  private final SharedSQLiteStatement __preparedStmtOfSoftDelete;

  private final SharedSQLiteStatement __preparedStmtOfSetCover;

  private final EntityUpsertionAdapter<PropertyMediaEntity> __upsertionAdapterOfPropertyMediaEntity;

  public MediaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__preparedStmtOfSoftDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE property_media SET isDeleted=1, syncStatus='PENDING', updatedAt=? WHERE id=?";
        return _query;
      }
    };
    this.__preparedStmtOfSetCover = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE property_media SET isCover = (id = ?), syncStatus='PENDING', updatedAt=? WHERE propertyId=? AND type='PHOTO'";
        return _query;
      }
    };
    this.__upsertionAdapterOfPropertyMediaEntity = new EntityUpsertionAdapter<PropertyMediaEntity>(new EntityInsertionAdapter<PropertyMediaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `property_media` (`id`,`propertyId`,`type`,`localUri`,`remoteUrl`,`sortOrder`,`isCover`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PropertyMediaEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        statement.bindString(3, __MediaType_enumToString(entity.getType()));
        statement.bindString(4, entity.getLocalUri());
        if (entity.getRemoteUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getRemoteUrl());
        }
        statement.bindLong(6, entity.getSortOrder());
        final int _tmp = entity.isCover() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
      }
    }, new EntityDeletionOrUpdateAdapter<PropertyMediaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `property_media` SET `id` = ?,`propertyId` = ?,`type` = ?,`localUri` = ?,`remoteUrl` = ?,`sortOrder` = ?,`isCover` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PropertyMediaEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        statement.bindString(3, __MediaType_enumToString(entity.getType()));
        statement.bindString(4, entity.getLocalUri());
        if (entity.getRemoteUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getRemoteUrl());
        }
        statement.bindLong(6, entity.getSortOrder());
        final int _tmp = entity.isCover() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindString(9, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindString(11, entity.getId());
      }
    });
  }

  @Override
  public Object softDelete(final String id, final long t,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSoftDelete.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, t);
        _argIndex = 2;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSoftDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setCover(final String pid, final String id, final long t,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetCover.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, t);
        _argIndex = 3;
        _stmt.bindString(_argIndex, pid);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSetCover.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final PropertyMediaEntity m, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfPropertyMediaEntity.upsert(m);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PropertyMediaEntity>> observe(final String pid) {
    final String _sql = "SELECT * FROM property_media WHERE propertyId=? AND isDeleted=0 ORDER BY sortOrder";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, pid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"property_media"}, new Callable<List<PropertyMediaEntity>>() {
      @Override
      @NonNull
      public List<PropertyMediaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfLocalUri = CursorUtil.getColumnIndexOrThrow(_cursor, "localUri");
          final int _cursorIndexOfRemoteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "remoteUrl");
          final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
          final int _cursorIndexOfIsCover = CursorUtil.getColumnIndexOrThrow(_cursor, "isCover");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<PropertyMediaEntity> _result = new ArrayList<PropertyMediaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PropertyMediaEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final MediaType _tmpType;
            _tmpType = __MediaType_stringToEnum(_cursor.getString(_cursorIndexOfType));
            final String _tmpLocalUri;
            _tmpLocalUri = _cursor.getString(_cursorIndexOfLocalUri);
            final String _tmpRemoteUrl;
            if (_cursor.isNull(_cursorIndexOfRemoteUrl)) {
              _tmpRemoteUrl = null;
            } else {
              _tmpRemoteUrl = _cursor.getString(_cursorIndexOfRemoteUrl);
            }
            final int _tmpSortOrder;
            _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
            final boolean _tmpIsCover;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCover);
            _tmpIsCover = _tmp != 0;
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _item = new PropertyMediaEntity(_tmpId,_tmpPropertyId,_tmpType,_tmpLocalUri,_tmpRemoteUrl,_tmpSortOrder,_tmpIsCover,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object count(final String pid, final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM property_media WHERE propertyId=? AND isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, pid);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __MediaType_enumToString(@NonNull final MediaType _value) {
    switch (_value) {
      case PHOTO: return "PHOTO";
      case VIDEO: return "VIDEO";
      case FLOOR_PLAN: return "FLOOR_PLAN";
      case DOCUMENT: return "DOCUMENT";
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

  private MediaType __MediaType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PHOTO": return MediaType.PHOTO;
      case "VIDEO": return MediaType.VIDEO;
      case "FLOOR_PLAN": return MediaType.FLOOR_PLAN;
      case "DOCUMENT": return MediaType.DOCUMENT;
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
