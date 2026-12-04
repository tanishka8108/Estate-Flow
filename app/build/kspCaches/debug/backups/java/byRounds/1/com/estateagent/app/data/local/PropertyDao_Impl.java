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
import androidx.room.SharedSQLiteStatement;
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
public final class PropertyDao_Impl implements PropertyDao {
  private final RoomDatabase __db;

  private final SharedSQLiteStatement __preparedStmtOfArchive;

  private final EntityUpsertionAdapter<PropertyEntity> __upsertionAdapterOfPropertyEntity;

  private final Converters __converters = new Converters();

  public PropertyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__preparedStmtOfArchive = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE properties SET status='ARCHIVED', updatedAt=?, syncStatus='PENDING' WHERE id=?";
        return _query;
      }
    };
    this.__upsertionAdapterOfPropertyEntity = new EntityUpsertionAdapter<PropertyEntity>(new EntityInsertionAdapter<PropertyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `properties` (`id`,`title`,`description`,`category`,`listingType`,`price`,`deposit`,`location`,`landmarks`,`mapLink`,`carpetArea`,`builtUpArea`,`plotArea`,`bedrooms`,`bathrooms`,`balconies`,`floorNumber`,`totalFloors`,`furnishing`,`parking`,`facing`,`amenities`,`waterSupply`,`electricity`,`status`,`createdAt`,`updatedAt`,`syncStatus`,`isDeleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PropertyEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, __PropertyCategory_enumToString(entity.getCategory()));
        statement.bindString(5, __ListingType_enumToString(entity.getListingType()));
        statement.bindDouble(6, entity.getPrice());
        statement.bindDouble(7, entity.getDeposit());
        statement.bindString(8, entity.getLocation());
        statement.bindString(9, entity.getLandmarks());
        statement.bindString(10, entity.getMapLink());
        if (entity.getCarpetArea() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getCarpetArea());
        }
        if (entity.getBuiltUpArea() == null) {
          statement.bindNull(12);
        } else {
          statement.bindDouble(12, entity.getBuiltUpArea());
        }
        if (entity.getPlotArea() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getPlotArea());
        }
        if (entity.getBedrooms() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getBedrooms());
        }
        if (entity.getBathrooms() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getBathrooms());
        }
        if (entity.getBalconies() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getBalconies());
        }
        if (entity.getFloorNumber() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getFloorNumber());
        }
        if (entity.getTotalFloors() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getTotalFloors());
        }
        statement.bindString(19, entity.getFurnishing());
        statement.bindString(20, entity.getParking());
        statement.bindString(21, entity.getFacing());
        final String _tmp = __converters.fromList(entity.getAmenities());
        statement.bindString(22, _tmp);
        statement.bindString(23, entity.getWaterSupply());
        statement.bindString(24, entity.getElectricity());
        statement.bindString(25, __PropertyStatus_enumToString(entity.getStatus()));
        statement.bindLong(26, entity.getCreatedAt());
        statement.bindLong(27, entity.getUpdatedAt());
        statement.bindString(28, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(29, _tmp_1);
      }
    }, new EntityDeletionOrUpdateAdapter<PropertyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `properties` SET `id` = ?,`title` = ?,`description` = ?,`category` = ?,`listingType` = ?,`price` = ?,`deposit` = ?,`location` = ?,`landmarks` = ?,`mapLink` = ?,`carpetArea` = ?,`builtUpArea` = ?,`plotArea` = ?,`bedrooms` = ?,`bathrooms` = ?,`balconies` = ?,`floorNumber` = ?,`totalFloors` = ?,`furnishing` = ?,`parking` = ?,`facing` = ?,`amenities` = ?,`waterSupply` = ?,`electricity` = ?,`status` = ?,`createdAt` = ?,`updatedAt` = ?,`syncStatus` = ?,`isDeleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PropertyEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindString(4, __PropertyCategory_enumToString(entity.getCategory()));
        statement.bindString(5, __ListingType_enumToString(entity.getListingType()));
        statement.bindDouble(6, entity.getPrice());
        statement.bindDouble(7, entity.getDeposit());
        statement.bindString(8, entity.getLocation());
        statement.bindString(9, entity.getLandmarks());
        statement.bindString(10, entity.getMapLink());
        if (entity.getCarpetArea() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getCarpetArea());
        }
        if (entity.getBuiltUpArea() == null) {
          statement.bindNull(12);
        } else {
          statement.bindDouble(12, entity.getBuiltUpArea());
        }
        if (entity.getPlotArea() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getPlotArea());
        }
        if (entity.getBedrooms() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getBedrooms());
        }
        if (entity.getBathrooms() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getBathrooms());
        }
        if (entity.getBalconies() == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, entity.getBalconies());
        }
        if (entity.getFloorNumber() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getFloorNumber());
        }
        if (entity.getTotalFloors() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getTotalFloors());
        }
        statement.bindString(19, entity.getFurnishing());
        statement.bindString(20, entity.getParking());
        statement.bindString(21, entity.getFacing());
        final String _tmp = __converters.fromList(entity.getAmenities());
        statement.bindString(22, _tmp);
        statement.bindString(23, entity.getWaterSupply());
        statement.bindString(24, entity.getElectricity());
        statement.bindString(25, __PropertyStatus_enumToString(entity.getStatus()));
        statement.bindLong(26, entity.getCreatedAt());
        statement.bindLong(27, entity.getUpdatedAt());
        statement.bindString(28, __SyncStatus_enumToString(entity.getSyncStatus()));
        final int _tmp_1 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(29, _tmp_1);
        statement.bindString(30, entity.getId());
      }
    });
  }

  @Override
  public Object archive(final String id, final long t,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfArchive.acquire();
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
          __preparedStmtOfArchive.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final PropertyEntity p, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfPropertyEntity.upsert(p);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PropertyEntity>> observe(final String q) {
    final String _sql = "SELECT * FROM properties WHERE isDeleted = 0 AND status != 'ARCHIVED'\n"
            + "        AND (? = '' OR title LIKE '%' || ? || '%' OR location LIKE '%' || ? || '%' OR landmarks LIKE '%' || ? || '%')\n"
            + "        ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 4);
    int _argIndex = 1;
    _statement.bindString(_argIndex, q);
    _argIndex = 2;
    _statement.bindString(_argIndex, q);
    _argIndex = 3;
    _statement.bindString(_argIndex, q);
    _argIndex = 4;
    _statement.bindString(_argIndex, q);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"properties"}, new Callable<List<PropertyEntity>>() {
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<PropertyEntity> observeById(final String id) {
    final String _sql = "SELECT * FROM properties WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"properties"}, new Callable<PropertyEntity>() {
      @Override
      @Nullable
      public PropertyEntity call() throws Exception {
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
          final PropertyEntity _result;
          if (_cursor.moveToFirst()) {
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
            _result = new PropertyEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpListingType,_tmpPrice,_tmpDeposit,_tmpLocation,_tmpLandmarks,_tmpMapLink,_tmpCarpetArea,_tmpBuiltUpArea,_tmpPlotArea,_tmpBedrooms,_tmpBathrooms,_tmpBalconies,_tmpFloorNumber,_tmpTotalFloors,_tmpFurnishing,_tmpParking,_tmpFacing,_tmpAmenities,_tmpWaterSupply,_tmpElectricity,_tmpStatus,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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
  public Object getById(final String id, final Continuation<? super PropertyEntity> $completion) {
    final String _sql = "SELECT * FROM properties WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PropertyEntity>() {
      @Override
      @Nullable
      public PropertyEntity call() throws Exception {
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
          final PropertyEntity _result;
          if (_cursor.moveToFirst()) {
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
            _result = new PropertyEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpListingType,_tmpPrice,_tmpDeposit,_tmpLocation,_tmpLandmarks,_tmpMapLink,_tmpCarpetArea,_tmpBuiltUpArea,_tmpPlotArea,_tmpBedrooms,_tmpBathrooms,_tmpBalconies,_tmpFloorNumber,_tmpTotalFloors,_tmpFurnishing,_tmpParking,_tmpFacing,_tmpAmenities,_tmpWaterSupply,_tmpElectricity,_tmpStatus,_tmpCreatedAt,_tmpUpdatedAt,_tmpSyncStatus,_tmpIsDeleted);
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

  private String __PropertyStatus_enumToString(@NonNull final PropertyStatus _value) {
    switch (_value) {
      case AVAILABLE: return "AVAILABLE";
      case RENTED: return "RENTED";
      case SOLD: return "SOLD";
      case ARCHIVED: return "ARCHIVED";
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
}
