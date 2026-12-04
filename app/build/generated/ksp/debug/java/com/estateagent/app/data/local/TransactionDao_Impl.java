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
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<TransactionEntity> __upsertionAdapterOfTransactionEntity;

  private final EntityUpsertionAdapter<CollaboratingAgentEntity> __upsertionAdapterOfCollaboratingAgentEntity;

  private final EntityUpsertionAdapter<CommissionAllocationEntity> __upsertionAdapterOfCommissionAllocationEntity;

  private final EntityUpsertionAdapter<CommissionPaymentEntity> __upsertionAdapterOfCommissionPaymentEntity;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfTransactionEntity = new EntityUpsertionAdapter<TransactionEntity>(new EntityInsertionAdapter<TransactionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `transactions` (`id`,`propertyId`,`customerId`,`dealType`,`dealAmount`,`totalCommission`,`transactionDate`,`status`,`isCollaborative`,`notes`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TransactionEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        statement.bindString(3, entity.getCustomerId());
        statement.bindString(4, __ListingType_enumToString(entity.getDealType()));
        statement.bindDouble(5, entity.getDealAmount());
        statement.bindDouble(6, entity.getTotalCommission());
        statement.bindLong(7, entity.getTransactionDate());
        statement.bindString(8, __DealStatus_enumToString(entity.getStatus()));
        final int _tmp = entity.isCollaborative() ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindString(10, entity.getNotes());
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindString(12, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp_1);
      }
    }, new EntityDeletionOrUpdateAdapter<TransactionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `transactions` SET `id` = ?,`propertyId` = ?,`customerId` = ?,`dealType` = ?,`dealAmount` = ?,`totalCommission` = ?,`transactionDate` = ?,`status` = ?,`isCollaborative` = ?,`notes` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TransactionEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getPropertyId());
        statement.bindString(3, entity.getCustomerId());
        statement.bindString(4, __ListingType_enumToString(entity.getDealType()));
        statement.bindDouble(5, entity.getDealAmount());
        statement.bindDouble(6, entity.getTotalCommission());
        statement.bindLong(7, entity.getTransactionDate());
        statement.bindString(8, __DealStatus_enumToString(entity.getStatus()));
        final int _tmp = entity.isCollaborative() ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindString(10, entity.getNotes());
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindString(12, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp_1);
        statement.bindString(14, entity.getId());
      }
    });
    this.__upsertionAdapterOfCollaboratingAgentEntity = new EntityUpsertionAdapter<CollaboratingAgentEntity>(new EntityInsertionAdapter<CollaboratingAgentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `collaborating_agents` (`id`,`transactionId`,`name`,`phone`,`role`,`isOwner`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CollaboratingAgentEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTransactionId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getPhone());
        statement.bindString(5, entity.getRole());
        final int _tmp = entity.isOwner() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindString(8, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
      }
    }, new EntityDeletionOrUpdateAdapter<CollaboratingAgentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `collaborating_agents` SET `id` = ?,`transactionId` = ?,`name` = ?,`phone` = ?,`role` = ?,`isOwner` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CollaboratingAgentEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTransactionId());
        statement.bindString(3, entity.getName());
        statement.bindString(4, entity.getPhone());
        statement.bindString(5, entity.getRole());
        final int _tmp = entity.isOwner() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindString(8, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        statement.bindString(10, entity.getId());
      }
    });
    this.__upsertionAdapterOfCommissionAllocationEntity = new EntityUpsertionAdapter<CommissionAllocationEntity>(new EntityInsertionAdapter<CommissionAllocationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `commission_allocations` (`id`,`transactionId`,`agentId`,`mode`,`value`,`amount`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommissionAllocationEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTransactionId());
        statement.bindString(3, entity.getAgentId());
        statement.bindString(4, __AllocationMode_enumToString(entity.getMode()));
        statement.bindDouble(5, entity.getValue());
        statement.bindDouble(6, entity.getAmount());
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindString(8, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(9, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<CommissionAllocationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `commission_allocations` SET `id` = ?,`transactionId` = ?,`agentId` = ?,`mode` = ?,`value` = ?,`amount` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommissionAllocationEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTransactionId());
        statement.bindString(3, entity.getAgentId());
        statement.bindString(4, __AllocationMode_enumToString(entity.getMode()));
        statement.bindDouble(5, entity.getValue());
        statement.bindDouble(6, entity.getAmount());
        statement.bindLong(7, entity.getUpdatedAt());
        statement.bindString(8, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindString(10, entity.getId());
      }
    });
    this.__upsertionAdapterOfCommissionPaymentEntity = new EntityUpsertionAdapter<CommissionPaymentEntity>(new EntityInsertionAdapter<CommissionPaymentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `commission_payments` (`id`,`allocationId`,`amount`,`paidAt`,`reference`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommissionPaymentEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getAllocationId());
        statement.bindDouble(3, entity.getAmount());
        statement.bindLong(4, entity.getPaidAt());
        statement.bindString(5, entity.getReference());
        statement.bindLong(6, entity.getUpdatedAt());
        statement.bindString(7, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    }, new EntityDeletionOrUpdateAdapter<CommissionPaymentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `commission_payments` SET `id` = ?,`allocationId` = ?,`amount` = ?,`paidAt` = ?,`reference` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CommissionPaymentEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getAllocationId());
        statement.bindDouble(3, entity.getAmount());
        statement.bindLong(4, entity.getPaidAt());
        statement.bindString(5, entity.getReference());
        statement.bindLong(6, entity.getUpdatedAt());
        statement.bindString(7, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp = entity.isDeleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindString(9, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final TransactionEntity t, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfTransactionEntity.upsert(t);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object upsertAgent(final CollaboratingAgentEntity a,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfCollaboratingAgentEntity.upsert(a);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object upsertAllocation(final CommissionAllocationEntity a,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfCommissionAllocationEntity.upsert(a);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object upsertPayment(final CommissionPaymentEntity p,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfCommissionPaymentEntity.upsert(p);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TransactionRow>> observeRows() {
    final String _sql = "SELECT t.*, p.title AS propertyTitle, c.name AS customerName FROM transactions t\n"
            + "        LEFT JOIN properties p ON p.id=t.propertyId LEFT JOIN customers c ON c.id=t.customerId\n"
            + "        WHERE t.isDeleted=0 ORDER BY t.transactionDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"transactions", "properties",
        "customers"}, new Callable<List<TransactionRow>>() {
      @Override
      @NonNull
      public List<TransactionRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfDealType = CursorUtil.getColumnIndexOrThrow(_cursor, "dealType");
          final int _cursorIndexOfDealAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "dealAmount");
          final int _cursorIndexOfTotalCommission = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCommission");
          final int _cursorIndexOfTransactionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsCollaborative = CursorUtil.getColumnIndexOrThrow(_cursor, "isCollaborative");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfPropertyTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyTitle");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final List<TransactionRow> _result = new ArrayList<TransactionRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransactionRow _item;
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final TransactionEntity _tmpTxn;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final ListingType _tmpDealType;
            _tmpDealType = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfDealType));
            final double _tmpDealAmount;
            _tmpDealAmount = _cursor.getDouble(_cursorIndexOfDealAmount);
            final double _tmpTotalCommission;
            _tmpTotalCommission = _cursor.getDouble(_cursorIndexOfTotalCommission);
            final long _tmpTransactionDate;
            _tmpTransactionDate = _cursor.getLong(_cursorIndexOfTransactionDate);
            final DealStatus _tmpStatus;
            _tmpStatus = __DealStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final boolean _tmpIsCollaborative;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCollaborative);
            _tmpIsCollaborative = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _tmpTxn = new TransactionEntity(_tmpId,_tmpPropertyId,_tmpCustomerId,_tmpDealType,_tmpDealAmount,_tmpTotalCommission,_tmpTransactionDate,_tmpStatus,_tmpIsCollaborative,_tmpNotes,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _item = new TransactionRow(_tmpTxn,_tmpPropertyTitle,_tmpCustomerName);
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
  public Flow<TransactionRow> observeRowById(final String id) {
    final String _sql = "SELECT t.*, p.title AS propertyTitle, c.name AS customerName FROM transactions t\n"
            + "        LEFT JOIN properties p ON p.id=t.propertyId LEFT JOIN customers c ON c.id=t.customerId\n"
            + "        WHERE t.id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"transactions", "properties",
        "customers"}, new Callable<TransactionRow>() {
      @Override
      @Nullable
      public TransactionRow call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfDealType = CursorUtil.getColumnIndexOrThrow(_cursor, "dealType");
          final int _cursorIndexOfDealAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "dealAmount");
          final int _cursorIndexOfTotalCommission = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCommission");
          final int _cursorIndexOfTransactionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsCollaborative = CursorUtil.getColumnIndexOrThrow(_cursor, "isCollaborative");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfPropertyTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyTitle");
          final int _cursorIndexOfCustomerName = CursorUtil.getColumnIndexOrThrow(_cursor, "customerName");
          final TransactionRow _result;
          if (_cursor.moveToFirst()) {
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final String _tmpCustomerName;
            if (_cursor.isNull(_cursorIndexOfCustomerName)) {
              _tmpCustomerName = null;
            } else {
              _tmpCustomerName = _cursor.getString(_cursorIndexOfCustomerName);
            }
            final TransactionEntity _tmpTxn;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final ListingType _tmpDealType;
            _tmpDealType = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfDealType));
            final double _tmpDealAmount;
            _tmpDealAmount = _cursor.getDouble(_cursorIndexOfDealAmount);
            final double _tmpTotalCommission;
            _tmpTotalCommission = _cursor.getDouble(_cursorIndexOfTotalCommission);
            final long _tmpTransactionDate;
            _tmpTransactionDate = _cursor.getLong(_cursorIndexOfTransactionDate);
            final DealStatus _tmpStatus;
            _tmpStatus = __DealStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final boolean _tmpIsCollaborative;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCollaborative);
            _tmpIsCollaborative = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _tmpTxn = new TransactionEntity(_tmpId,_tmpPropertyId,_tmpCustomerId,_tmpDealType,_tmpDealAmount,_tmpTotalCommission,_tmpTransactionDate,_tmpStatus,_tmpIsCollaborative,_tmpNotes,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
            _result = new TransactionRow(_tmpTxn,_tmpPropertyTitle,_tmpCustomerName);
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
  public Object getById(final String id,
      final Continuation<? super TransactionEntity> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE id=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TransactionEntity>() {
      @Override
      @Nullable
      public TransactionEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPropertyId = CursorUtil.getColumnIndexOrThrow(_cursor, "propertyId");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customerId");
          final int _cursorIndexOfDealType = CursorUtil.getColumnIndexOrThrow(_cursor, "dealType");
          final int _cursorIndexOfDealAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "dealAmount");
          final int _cursorIndexOfTotalCommission = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCommission");
          final int _cursorIndexOfTransactionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfIsCollaborative = CursorUtil.getColumnIndexOrThrow(_cursor, "isCollaborative");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final TransactionEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpPropertyId;
            _tmpPropertyId = _cursor.getString(_cursorIndexOfPropertyId);
            final String _tmpCustomerId;
            _tmpCustomerId = _cursor.getString(_cursorIndexOfCustomerId);
            final ListingType _tmpDealType;
            _tmpDealType = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfDealType));
            final double _tmpDealAmount;
            _tmpDealAmount = _cursor.getDouble(_cursorIndexOfDealAmount);
            final double _tmpTotalCommission;
            _tmpTotalCommission = _cursor.getDouble(_cursorIndexOfTotalCommission);
            final long _tmpTransactionDate;
            _tmpTransactionDate = _cursor.getLong(_cursorIndexOfTransactionDate);
            final DealStatus _tmpStatus;
            _tmpStatus = __DealStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final boolean _tmpIsCollaborative;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCollaborative);
            _tmpIsCollaborative = _tmp != 0;
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _result = new TransactionEntity(_tmpId,_tmpPropertyId,_tmpCustomerId,_tmpDealType,_tmpDealAmount,_tmpTotalCommission,_tmpTransactionDate,_tmpStatus,_tmpIsCollaborative,_tmpNotes,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  @Override
  public Flow<List<CollaboratingAgentEntity>> observeAgents(final String tid) {
    final String _sql = "SELECT * FROM collaborating_agents WHERE transactionId=? AND isDeleted=0 ORDER BY isOwner DESC, name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, tid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"collaborating_agents"}, new Callable<List<CollaboratingAgentEntity>>() {
      @Override
      @NonNull
      public List<CollaboratingAgentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfIsOwner = CursorUtil.getColumnIndexOrThrow(_cursor, "isOwner");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CollaboratingAgentEntity> _result = new ArrayList<CollaboratingAgentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CollaboratingAgentEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpPhone;
            _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final boolean _tmpIsOwner;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsOwner);
            _tmpIsOwner = _tmp != 0;
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _item = new CollaboratingAgentEntity(_tmpId,_tmpTransactionId,_tmpName,_tmpPhone,_tmpRole,_tmpIsOwner,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Flow<List<CommissionAllocationEntity>> observeAllocations(final String tid) {
    final String _sql = "SELECT * FROM commission_allocations WHERE transactionId=? AND isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, tid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"commission_allocations"}, new Callable<List<CommissionAllocationEntity>>() {
      @Override
      @NonNull
      public List<CommissionAllocationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfAgentId = CursorUtil.getColumnIndexOrThrow(_cursor, "agentId");
          final int _cursorIndexOfMode = CursorUtil.getColumnIndexOrThrow(_cursor, "mode");
          final int _cursorIndexOfValue = CursorUtil.getColumnIndexOrThrow(_cursor, "value");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CommissionAllocationEntity> _result = new ArrayList<CommissionAllocationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CommissionAllocationEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpAgentId;
            _tmpAgentId = _cursor.getString(_cursorIndexOfAgentId);
            final AllocationMode _tmpMode;
            _tmpMode = __AllocationMode_stringToEnum(_cursor.getString(_cursorIndexOfMode));
            final double _tmpValue;
            _tmpValue = _cursor.getDouble(_cursorIndexOfValue);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new CommissionAllocationEntity(_tmpId,_tmpTransactionId,_tmpAgentId,_tmpMode,_tmpValue,_tmpAmount,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object allocationsOnce(final String tid,
      final Continuation<? super List<CommissionAllocationEntity>> $completion) {
    final String _sql = "SELECT * FROM commission_allocations WHERE transactionId=? AND isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, tid);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CommissionAllocationEntity>>() {
      @Override
      @NonNull
      public List<CommissionAllocationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTransactionId = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionId");
          final int _cursorIndexOfAgentId = CursorUtil.getColumnIndexOrThrow(_cursor, "agentId");
          final int _cursorIndexOfMode = CursorUtil.getColumnIndexOrThrow(_cursor, "mode");
          final int _cursorIndexOfValue = CursorUtil.getColumnIndexOrThrow(_cursor, "value");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CommissionAllocationEntity> _result = new ArrayList<CommissionAllocationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CommissionAllocationEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final String _tmpAgentId;
            _tmpAgentId = _cursor.getString(_cursorIndexOfAgentId);
            final AllocationMode _tmpMode;
            _tmpMode = __AllocationMode_stringToEnum(_cursor.getString(_cursorIndexOfMode));
            final double _tmpValue;
            _tmpValue = _cursor.getDouble(_cursorIndexOfValue);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new CommissionAllocationEntity(_tmpId,_tmpTransactionId,_tmpAgentId,_tmpMode,_tmpValue,_tmpAmount,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Flow<List<CommissionPaymentEntity>> observePayments(final String tid) {
    final String _sql = "SELECT cp.* FROM commission_payments cp INNER JOIN commission_allocations ca ON ca.id=cp.allocationId\n"
            + "        WHERE ca.transactionId=? AND cp.isDeleted=0 ORDER BY cp.paidAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, tid);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"commission_payments",
        "commission_allocations"}, new Callable<List<CommissionPaymentEntity>>() {
      @Override
      @NonNull
      public List<CommissionPaymentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAllocationId = CursorUtil.getColumnIndexOrThrow(_cursor, "allocationId");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfPaidAt = CursorUtil.getColumnIndexOrThrow(_cursor, "paidAt");
          final int _cursorIndexOfReference = CursorUtil.getColumnIndexOrThrow(_cursor, "reference");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<CommissionPaymentEntity> _result = new ArrayList<CommissionPaymentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CommissionPaymentEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpAllocationId;
            _tmpAllocationId = _cursor.getString(_cursorIndexOfAllocationId);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final long _tmpPaidAt;
            _tmpPaidAt = _cursor.getLong(_cursorIndexOfPaidAt);
            final String _tmpReference;
            _tmpReference = _cursor.getString(_cursorIndexOfReference);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp != 0;
            _item = new CommissionPaymentEntity(_tmpId,_tmpAllocationId,_tmpAmount,_tmpPaidAt,_tmpReference,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  private String __ListingType_enumToString(@NonNull final ListingType _value) {
    switch (_value) {
      case RENT: return "RENT";
      case SALE: return "SALE";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __DealStatus_enumToString(@NonNull final DealStatus _value) {
    switch (_value) {
      case PENDING: return "PENDING";
      case COMPLETED: return "COMPLETED";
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

  private String __AllocationMode_enumToString(@NonNull final AllocationMode _value) {
    switch (_value) {
      case FIXED: return "FIXED";
      case PERCENT: return "PERCENT";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private ListingType __ListingType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "RENT": return ListingType.RENT;
      case "SALE": return ListingType.SALE;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private DealStatus __DealStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "PENDING": return DealStatus.PENDING;
      case "COMPLETED": return DealStatus.COMPLETED;
      case "CANCELLED": return DealStatus.CANCELLED;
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

  private AllocationMode __AllocationMode_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "FIXED": return AllocationMode.FIXED;
      case "PERCENT": return AllocationMode.PERCENT;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
