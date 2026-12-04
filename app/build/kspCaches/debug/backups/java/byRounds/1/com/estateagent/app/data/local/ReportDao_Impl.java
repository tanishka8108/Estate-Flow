package com.estateagent.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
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
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ReportDao_Impl implements ReportDao {
  private final RoomDatabase __db;

  private final Converters __converters = new Converters();

  public ReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
  }

  @Override
  public Object properties(final Continuation<? super List<PropertyEntity>> $completion) {
    final String _sql = "SELECT * FROM properties WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<PropertyEntity>>() {
      @Override
      @NonNull
      public List<PropertyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfListingType = CursorUtil.getColumnIndexOrThrow(_cursor, "listingType");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfDeposit = CursorUtil.getColumnIndexOrThrow(_cursor, "deposit");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfLandmarks = CursorUtil.getColumnIndexOrThrow(_cursor, "landmarks");
          final int _cursorIndexOfMapLink = CursorUtil.getColumnIndexOrThrow(_cursor, "mapLink");
          final int _cursorIndexOfCarpetArea = CursorUtil.getColumnIndexOrThrow(_cursor, "carpetArea");
          final int _cursorIndexOfBuiltUpArea = CursorUtil.getColumnIndexOrThrow(_cursor, "builtUpArea");
          final int _cursorIndexOfPlotArea = CursorUtil.getColumnIndexOrThrow(_cursor, "plotArea");
          final int _cursorIndexOfBedrooms = CursorUtil.getColumnIndexOrThrow(_cursor, "bedrooms");
          final int _cursorIndexOfBathrooms = CursorUtil.getColumnIndexOrThrow(_cursor, "bathrooms");
          final int _cursorIndexOfBalconies = CursorUtil.getColumnIndexOrThrow(_cursor, "balconies");
          final int _cursorIndexOfFloorNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "floorNumber");
          final int _cursorIndexOfTotalFloors = CursorUtil.getColumnIndexOrThrow(_cursor, "totalFloors");
          final int _cursorIndexOfFurnishing = CursorUtil.getColumnIndexOrThrow(_cursor, "furnishing");
          final int _cursorIndexOfParking = CursorUtil.getColumnIndexOrThrow(_cursor, "parking");
          final int _cursorIndexOfFacing = CursorUtil.getColumnIndexOrThrow(_cursor, "facing");
          final int _cursorIndexOfAmenities = CursorUtil.getColumnIndexOrThrow(_cursor, "amenities");
          final int _cursorIndexOfWaterSupply = CursorUtil.getColumnIndexOrThrow(_cursor, "waterSupply");
          final int _cursorIndexOfElectricity = CursorUtil.getColumnIndexOrThrow(_cursor, "electricity");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfSyncStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "syncStatus");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final List<PropertyEntity> _result = new ArrayList<PropertyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PropertyEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final PropertyCategory _tmpCategory;
            _tmpCategory = __PropertyCategory_stringToEnum(_cursor.getString(_cursorIndexOfCategory));
            final ListingType _tmpListingType;
            _tmpListingType = __ListingType_stringToEnum(_cursor.getString(_cursorIndexOfListingType));
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final double _tmpDeposit;
            _tmpDeposit = _cursor.getDouble(_cursorIndexOfDeposit);
            final String _tmpLocation;
            _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            final String _tmpLandmarks;
            _tmpLandmarks = _cursor.getString(_cursorIndexOfLandmarks);
            final String _tmpMapLink;
            _tmpMapLink = _cursor.getString(_cursorIndexOfMapLink);
            final Double _tmpCarpetArea;
            if (_cursor.isNull(_cursorIndexOfCarpetArea)) {
              _tmpCarpetArea = null;
            } else {
              _tmpCarpetArea = _cursor.getDouble(_cursorIndexOfCarpetArea);
            }
            final Double _tmpBuiltUpArea;
            if (_cursor.isNull(_cursorIndexOfBuiltUpArea)) {
              _tmpBuiltUpArea = null;
            } else {
              _tmpBuiltUpArea = _cursor.getDouble(_cursorIndexOfBuiltUpArea);
            }
            final Double _tmpPlotArea;
            if (_cursor.isNull(_cursorIndexOfPlotArea)) {
              _tmpPlotArea = null;
            } else {
              _tmpPlotArea = _cursor.getDouble(_cursorIndexOfPlotArea);
            }
            final Integer _tmpBedrooms;
            if (_cursor.isNull(_cursorIndexOfBedrooms)) {
              _tmpBedrooms = null;
            } else {
              _tmpBedrooms = _cursor.getInt(_cursorIndexOfBedrooms);
            }
            final Integer _tmpBathrooms;
            if (_cursor.isNull(_cursorIndexOfBathrooms)) {
              _tmpBathrooms = null;
            } else {
              _tmpBathrooms = _cursor.getInt(_cursorIndexOfBathrooms);
            }
            final Integer _tmpBalconies;
            if (_cursor.isNull(_cursorIndexOfBalconies)) {
              _tmpBalconies = null;
            } else {
              _tmpBalconies = _cursor.getInt(_cursorIndexOfBalconies);
            }
            final Integer _tmpFloorNumber;
            if (_cursor.isNull(_cursorIndexOfFloorNumber)) {
              _tmpFloorNumber = null;
            } else {
              _tmpFloorNumber = _cursor.getInt(_cursorIndexOfFloorNumber);
            }
            final Integer _tmpTotalFloors;
            if (_cursor.isNull(_cursorIndexOfTotalFloors)) {
              _tmpTotalFloors = null;
            } else {
              _tmpTotalFloors = _cursor.getInt(_cursorIndexOfTotalFloors);
            }
            final String _tmpFurnishing;
            _tmpFurnishing = _cursor.getString(_cursorIndexOfFurnishing);
            final String _tmpParking;
            _tmpParking = _cursor.getString(_cursorIndexOfParking);
            final String _tmpFacing;
            _tmpFacing = _cursor.getString(_cursorIndexOfFacing);
            final List<String> _tmpAmenities;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfAmenities);
            _tmpAmenities = __converters.toList(_tmp);
            final String _tmpWaterSupply;
            _tmpWaterSupply = _cursor.getString(_cursorIndexOfWaterSupply);
            final String _tmpElectricity;
            _tmpElectricity = _cursor.getString(_cursorIndexOfElectricity);
            final PropertyStatus _tmpStatus;
            _tmpStatus = __PropertyStatus_stringToEnum(_cursor.getString(_cursorIndexOfStatus));
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final SyncStatus _tmpSyncStatus;
            _tmpSyncStatus = __SyncStatus_stringToEnum(_cursor.getString(_cursorIndexOfSyncStatus));
            final boolean _tmpIsDeleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_1 != 0;
            _item = new PropertyEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpListingType,_tmpPrice,_tmpDeposit,_tmpLocation,_tmpLandmarks,_tmpMapLink,_tmpCarpetArea,_tmpBuiltUpArea,_tmpPlotArea,_tmpBedrooms,_tmpBathrooms,_tmpBalconies,_tmpFloorNumber,_tmpTotalFloors,_tmpFurnishing,_tmpParking,_tmpFacing,_tmpAmenities,_tmpWaterSupply,_tmpElectricity,_tmpStatus,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object customers(final Continuation<? super List<CustomerEntity>> $completion) {
    final String _sql = "SELECT * FROM customers WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CustomerEntity>>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object leads(final Continuation<? super List<LeadEntity>> $completion) {
    final String _sql = "SELECT * FROM leads WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<LeadEntity>>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object visits(final Continuation<? super List<SiteVisitEntity>> $completion) {
    final String _sql = "SELECT * FROM site_visits WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SiteVisitEntity>>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object transactions(final Continuation<? super List<TransactionEntity>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TransactionEntity>>() {
      @Override
      @NonNull
      public List<TransactionEntity> call() throws Exception {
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
          final List<TransactionEntity> _result = new ArrayList<TransactionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransactionEntity _item;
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
            _item = new TransactionEntity(_tmpId,_tmpPropertyId,_tmpCustomerId,_tmpDealType,_tmpDealAmount,_tmpTotalCommission,_tmpTransactionDate,_tmpStatus,_tmpIsCollaborative,_tmpNotes,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object agents(final Continuation<? super List<CollaboratingAgentEntity>> $completion) {
    final String _sql = "SELECT * FROM collaborating_agents WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CollaboratingAgentEntity>>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object allocations(
      final Continuation<? super List<CommissionAllocationEntity>> $completion) {
    final String _sql = "SELECT * FROM commission_allocations WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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
  public Object payments(final Continuation<? super List<CommissionPaymentEntity>> $completion) {
    final String _sql = "SELECT * FROM commission_payments WHERE isDeleted=0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CommissionPaymentEntity>>() {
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PayoutRow>> observePayouts() {
    final String _sql = "SELECT ag.name AS agentName, p.title AS propertyTitle, t.id AS transactionId, ca.amount AS amount,\n"
            + "        COALESCE((SELECT SUM(cp.amount) FROM commission_payments cp WHERE cp.allocationId=ca.id AND cp.isDeleted=0),0) AS paid\n"
            + "        FROM commission_allocations ca JOIN collaborating_agents ag ON ag.id=ca.agentId\n"
            + "        JOIN transactions t ON t.id=ca.transactionId LEFT JOIN properties p ON p.id=t.propertyId\n"
            + "        WHERE ca.isDeleted=0 AND ag.isDeleted=0 AND ag.isOwner=0 AND t.isDeleted=0 AND t.isCollaborative=1 AND t.status!='CANCELLED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"commission_payments",
        "commission_allocations", "collaborating_agents", "transactions",
        "properties"}, new Callable<List<PayoutRow>>() {
      @Override
      @NonNull
      public List<PayoutRow> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfAgentName = 0;
          final int _cursorIndexOfPropertyTitle = 1;
          final int _cursorIndexOfTransactionId = 2;
          final int _cursorIndexOfAmount = 3;
          final int _cursorIndexOfPaid = 4;
          final List<PayoutRow> _result = new ArrayList<PayoutRow>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PayoutRow _item;
            final String _tmpAgentName;
            _tmpAgentName = _cursor.getString(_cursorIndexOfAgentName);
            final String _tmpPropertyTitle;
            if (_cursor.isNull(_cursorIndexOfPropertyTitle)) {
              _tmpPropertyTitle = null;
            } else {
              _tmpPropertyTitle = _cursor.getString(_cursorIndexOfPropertyTitle);
            }
            final String _tmpTransactionId;
            _tmpTransactionId = _cursor.getString(_cursorIndexOfTransactionId);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final double _tmpPaid;
            _tmpPaid = _cursor.getDouble(_cursorIndexOfPaid);
            _item = new PayoutRow(_tmpAgentName,_tmpPropertyTitle,_tmpTransactionId,_tmpAmount,_tmpPaid);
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

  private PropertyStatus __PropertyStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "AVAILABLE": return PropertyStatus.AVAILABLE;
      case "RENTED": return PropertyStatus.RENTED;
      case "SOLD": return PropertyStatus.SOLD;
      case "ARCHIVED": return PropertyStatus.ARCHIVED;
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

  private VisitStatus __VisitStatus_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "SCHEDULED": return VisitStatus.SCHEDULED;
      case "COMPLETED": return VisitStatus.COMPLETED;
      case "CANCELLED": return VisitStatus.CANCELLED;
      case "RESCHEDULED": return VisitStatus.RESCHEDULED;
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

  private AllocationMode __AllocationMode_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "FIXED": return AllocationMode.FIXED;
      case "PERCENT": return AllocationMode.PERCENT;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
