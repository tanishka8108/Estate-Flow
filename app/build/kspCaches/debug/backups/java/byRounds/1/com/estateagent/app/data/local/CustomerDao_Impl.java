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
import java.lang.Double;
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
public final class CustomerDao_Impl implements CustomerDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<CustomerEntity> __upsertionAdapterOfCustomerEntity;

  public CustomerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfCustomerEntity = new EntityUpsertionAdapter<CustomerEntity>(new EntityInsertionAdapter<CustomerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `customers` (`id`,`name`,`phone`,`email`,`preferredType`,`preferredLocation`,`budgetMin`,`budgetMax`,`listingPreference`,`bedroomsRequired`,`areaRequired`,`notes`,`createdAt`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CustomerEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhone());
        statement.bindString(4, entity.getEmail());
        if (entity.getPreferredType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, __PropertyCategory_enumToString(entity.getPreferredType()));
        }
        statement.bindString(6, entity.getPreferredLocation());
        if (entity.getBudgetMin() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getBudgetMin());
        }
        if (entity.getBudgetMax() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getBudgetMax());
        }
        if (entity.getListingPreference() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, __ListingType_enumToString(entity.getListingPreference()));
        }
        if (entity.getBedroomsRequired() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getBedroomsRequired());
        }
        if (entity.getAreaRequired() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getAreaRequired());
        }
        statement.bindString(12, entity.getNotes());
        statement.bindLong(13, entity.getCreatedAt());
        statement.bindLong(14, entity.getUpdatedAt());
        statement.bindString(15, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(16, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<CustomerEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `customers` SET `id` = ?,`name` = ?,`phone` = ?,`email` = ?,`preferredType` = ?,`preferredLocation` = ?,`budgetMin` = ?,`budgetMax` = ?,`listingPreference` = ?,`bedroomsRequired` = ?,`areaRequired` = ?,`notes` = ?,`createdAt` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CustomerEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getPhone());
        statement.bindString(4, entity.getEmail());
        if (entity.getPreferredType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, __PropertyCategory_enumToString(entity.getPreferredType()));
        }
        statement.bindString(6, entity.getPreferredLocation());
        if (entity.getBudgetMin() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getBudgetMin());
        }
        if (entity.getBudgetMax() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getBudgetMax());
        }
        if (entity.getListingPreference() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, __ListingType_enumToString(entity.getListingPreference()));
        }
        if (entity.getBedroomsRequired() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getBedroomsRequired());
        }
        if (entity.getAreaRequired() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getAreaRequired());
        }
        statement.bindString(12, entity.getNotes());
        statement.bindLong(13, entity.getCreatedAt());
        statement.bindLong(14, entity.getUpdatedAt());
        statement.bindString(15, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(16, _tmp);
        statement.bindString(17, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final CustomerEntity c, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfCustomerEntity.upsert(c);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CustomerEntity>> observe(final String q) {
    final String _sql = "SELECT * FROM customers WHERE isDeleted=0 AND (?='' OR name LIKE '%'||?||'%'\n"
            + "        OR phone LIKE '%'||?||'%' OR preferredLocation LIKE '%'||?||'%') ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 4);
    int _argIndex = 1;
    _statement.bindString(_argIndex, q);
    _argIndex = 2;
    _statement.bindString(_argIndex, q);
    _argIndex = 3;
    _statement.bindString(_argIndex, q);
    _argIndex = 4;
    _statement.bindString(_argIndex, q);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"customers"}, new Callable<List<CustomerEntity>>() {
      @Override
      @NonNull
      public List<CustomerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPreferredType = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredType");
          final int _cursorIndexOfPreferredLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredLocation");
          final int _cursorIndexOfBudgetMin = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMin");
          final int _cursorIndexOfBudgetMax = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMax");
          final int _cursorIndexOfListingPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "listingPreference");
          final int _cursorIndexOfBedroomsRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bedroomsRequired");
          final int _cursorIndexOfAreaRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "areaRequired");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CustomerEntity> _result = new ArrayList<CustomerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CustomerEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final PropertyCategory _tmpPreferredType;
            if (_cursor.isNull(_cursorIndexOfPreferredType)) {
              _tmpPreferredType = null;
            } else {
              _tmpPreferredType = __PropertyCategory_stringToEnum(_cursor.getString(_cursorIndexOfPreferredType));
            }
            final String _tmpPreferredLocation;
            _tmpPreferredLocation = _cursor.getString(_cursorIndexOfPreferredLocation);
            final Double _tmpBudgetMin;
            if (_cursor.isNull(_cursorIndexOfBudgetMin)) {
              _tmpBudgetMin = null;
            } else {
              _tmpBudgetMin = _cursor.getDouble(_cursorIndexOfBudgetMin);
            }
            final Double _tmpBudgetMax;
            if (_cursor.isNull(_cursorIndexOfBudgetMax)) {
              _tmpBudgetMax = null;
            } else {
              _tmpBudgetMax = _cursor.getDouble(_cursorIndexOfBudgetMax);
            }
            final ListingType _tmpListingPreference;
            if (_cursor.isNull(_cursorIndexOfListingPreference)) {
              _tmpListingPreference = null;
            } else {
              _tmpListingPreference = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfListingPreference));
            }
            final Integer _tmpBedroomsRequired;
            if (_cursor.isNull(_cursorIndexOfBedroomsRequired)) {
              _tmpBedroomsRequired = null;
            } else {
              _tmpBedroomsRequired = _cursor.getInt(_cursorIndexOfBedroomsRequired);
            }
            final Double _tmpAreaRequired;
            if (_cursor.isNull(_cursorIndexOfAreaRequired)) {
              _tmpAreaRequired = null;
            } else {
              _tmpAreaRequired = _cursor.getDouble(_cursorIndexOfAreaRequired);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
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
            _item = new CustomerEntity(_tmpId,_tmpName,_tmpPhone,_tmpEmail,_tmpPreferredType,_tmpPreferredLocation,_tmpBudgetMin,_tmpBudgetMax,_tmpListingPreference,_tmpBedroomsRequired,_tmpAreaRequired,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Flow<List<CustomerEntity>> observeAll() {
    final String _sql = "SELECT * FROM customers WHERE isDeleted=0 ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"customers"}, new Callable<List<CustomerEntity>>() {
      @Override
      @NonNull
      public List<CustomerEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPreferredType = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredType");
          final int _cursorIndexOfPreferredLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredLocation");
          final int _cursorIndexOfBudgetMin = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMin");
          final int _cursorIndexOfBudgetMax = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMax");
          final int _cursorIndexOfListingPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "listingPreference");
          final int _cursorIndexOfBedroomsRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bedroomsRequired");
          final int _cursorIndexOfAreaRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "areaRequired");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CustomerEntity> _result = new ArrayList<CustomerEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CustomerEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final PropertyCategory _tmpPreferredType;
            if (_cursor.isNull(_cursorIndexOfPreferredType)) {
              _tmpPreferredType = null;
            } else {
              _tmpPreferredType = __PropertyCategory_stringToEnum(_cursor.getString(_cursorIndexOfPreferredType));
            }
            final String _tmpPreferredLocation;
            _tmpPreferredLocation = _cursor.getString(_cursorIndexOfPreferredLocation);
            final Double _tmpBudgetMin;
            if (_cursor.isNull(_cursorIndexOfBudgetMin)) {
              _tmpBudgetMin = null;
            } else {
              _tmpBudgetMin = _cursor.getDouble(_cursorIndexOfBudgetMin);
            }
            final Double _tmpBudgetMax;
            if (_cursor.isNull(_cursorIndexOfBudgetMax)) {
              _tmpBudgetMax = null;
            } else {
              _tmpBudgetMax = _cursor.getDouble(_cursorIndexOfBudgetMax);
            }
            final ListingType _tmpListingPreference;
            if (_cursor.isNull(_cursorIndexOfListingPreference)) {
              _tmpListingPreference = null;
            } else {
              _tmpListingPreference = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfListingPreference));
            }
            final Integer _tmpBedroomsRequired;
            if (_cursor.isNull(_cursorIndexOfBedroomsRequired)) {
              _tmpBedroomsRequired = null;
            } else {
              _tmpBedroomsRequired = _cursor.getInt(_cursorIndexOfBedroomsRequired);
            }
            final Double _tmpAreaRequired;
            if (_cursor.isNull(_cursorIndexOfAreaRequired)) {
              _tmpAreaRequired = null;
            } else {
              _tmpAreaRequired = _cursor.getDouble(_cursorIndexOfAreaRequired);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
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
            _item = new CustomerEntity(_tmpId,_tmpName,_tmpPhone,_tmpEmail,_tmpPreferredType,_tmpPreferredLocation,_tmpBudgetMin,_tmpBudgetMax,_tmpListingPreference,_tmpBedroomsRequired,_tmpAreaRequired,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Flow<CustomerEntity> observeById(final String id) {
    final String _sql = "SELECT * FROM customers WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"customers"}, new Callable<CustomerEntity>() {
      @Override
      @Nullable
      public CustomerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPreferredType = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredType");
          final int _cursorIndexOfPreferredLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredLocation");
          final int _cursorIndexOfBudgetMin = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMin");
          final int _cursorIndexOfBudgetMax = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMax");
          final int _cursorIndexOfListingPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "listingPreference");
          final int _cursorIndexOfBedroomsRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bedroomsRequired");
          final int _cursorIndexOfAreaRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "areaRequired");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final CustomerEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final PropertyCategory _tmpPreferredType;
            if (_cursor.isNull(_cursorIndexOfPreferredType)) {
              _tmpPreferredType = null;
            } else {
              _tmpPreferredType = __PropertyCategory_stringToEnum(_cursor.getString(_cursorIndexOfPreferredType));
            }
            final String _tmpPreferredLocation;
            _tmpPreferredLocation = _cursor.getString(_cursorIndexOfPreferredLocation);
            final Double _tmpBudgetMin;
            if (_cursor.isNull(_cursorIndexOfBudgetMin)) {
              _tmpBudgetMin = null;
            } else {
              _tmpBudgetMin = _cursor.getDouble(_cursorIndexOfBudgetMin);
            }
            final Double _tmpBudgetMax;
            if (_cursor.isNull(_cursorIndexOfBudgetMax)) {
              _tmpBudgetMax = null;
            } else {
              _tmpBudgetMax = _cursor.getDouble(_cursorIndexOfBudgetMax);
            }
            final ListingType _tmpListingPreference;
            if (_cursor.isNull(_cursorIndexOfListingPreference)) {
              _tmpListingPreference = null;
            } else {
              _tmpListingPreference = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfListingPreference));
            }
            final Integer _tmpBedroomsRequired;
            if (_cursor.isNull(_cursorIndexOfBedroomsRequired)) {
              _tmpBedroomsRequired = null;
            } else {
              _tmpBedroomsRequired = _cursor.getInt(_cursorIndexOfBedroomsRequired);
            }
            final Double _tmpAreaRequired;
            if (_cursor.isNull(_cursorIndexOfAreaRequired)) {
              _tmpAreaRequired = null;
            } else {
              _tmpAreaRequired = _cursor.getDouble(_cursorIndexOfAreaRequired);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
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
            _result = new CustomerEntity(_tmpId,_tmpName,_tmpPhone,_tmpEmail,_tmpPreferredType,_tmpPreferredLocation,_tmpBudgetMin,_tmpBudgetMax,_tmpListingPreference,_tmpBedroomsRequired,_tmpAreaRequired,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  @Override
  public Object getById(final String id, final Continuation<? super CustomerEntity> $completion) {
    final String _sql = "SELECT * FROM customers WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CustomerEntity>() {
      @Override
      @Nullable
      public CustomerEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPreferredType = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredType");
          final int _cursorIndexOfPreferredLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredLocation");
          final int _cursorIndexOfBudgetMin = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMin");
          final int _cursorIndexOfBudgetMax = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetMax");
          final int _cursorIndexOfListingPreference = CursorUtil.getColumnIndexOrThrow(_cursor, "listingPreference");
          final int _cursorIndexOfBedroomsRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bedroomsRequired");
          final int _cursorIndexOfAreaRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "areaRequired");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final CustomerEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final PropertyCategory _tmpPreferredType;
            if (_cursor.isNull(_cursorIndexOfPreferredType)) {
              _tmpPreferredType = null;
            } else {
              _tmpPreferredType = __PropertyCategory_stringToEnum(_cursor.getString(_cursorIndexOfPreferredType));
            }
            final String _tmpPreferredLocation;
            _tmpPreferredLocation = _cursor.getString(_cursorIndexOfPreferredLocation);
            final Double _tmpBudgetMin;
            if (_cursor.isNull(_cursorIndexOfBudgetMin)) {
              _tmpBudgetMin = null;
            } else {
              _tmpBudgetMin = _cursor.getDouble(_cursorIndexOfBudgetMin);
            }
            final Double _tmpBudgetMax;
            if (_cursor.isNull(_cursorIndexOfBudgetMax)) {
              _tmpBudgetMax = null;
            } else {
              _tmpBudgetMax = _cursor.getDouble(_cursorIndexOfBudgetMax);
            }
            final ListingType _tmpListingPreference;
            if (_cursor.isNull(_cursorIndexOfListingPreference)) {
              _tmpListingPreference = null;
            } else {
              _tmpListingPreference = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfListingPreference));
            }
            final Integer _tmpBedroomsRequired;
            if (_cursor.isNull(_cursorIndexOfBedroomsRequired)) {
              _tmpBedroomsRequired = null;
            } else {
              _tmpBedroomsRequired = _cursor.getInt(_cursorIndexOfBedroomsRequired);
            }
            final Double _tmpAreaRequired;
            if (_cursor.isNull(_cursorIndexOfAreaRequired)) {
              _tmpAreaRequired = null;
            } else {
              _tmpAreaRequired = _cursor.getDouble(_cursorIndexOfAreaRequired);
            }
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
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
            _result = new CustomerEntity(_tmpId,_tmpName,_tmpPhone,_tmpEmail,_tmpPreferredType,_tmpPreferredLocation,_tmpBudgetMin,_tmpBudgetMax,_tmpListingPreference,_tmpBedroomsRequired,_tmpAreaRequired,_tmpNotes,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  private String __PropertyCategory_enumToString(@NonNull final PropertyCategory _value) {
    switch (_value) {
      case RESIDENTIAL: return "RESIDENTIAL";
      case COMMERCIAL: return "COMMERCIAL";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __ListingType_enumToString(@NonNull final ListingType _value) {
    switch (_value) {
      case RENT: return "RENT";
      case SALE: return "SALE";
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

  private PropertyCategory __PropertyCategory_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "RESIDENTIAL": return PropertyCategory.RESIDENTIAL;
      case "COMMERCIAL": return PropertyCategory.COMMERCIAL;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private ListingType __ListingType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "RENT": return ListingType.RENT;
      case "SALE": return ListingType.SALE;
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
