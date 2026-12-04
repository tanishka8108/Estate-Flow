package com.estateagent.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile PropertyDao _propertyDao;

  private volatile MediaDao _mediaDao;

  private volatile CustomerDao _customerDao;

  private volatile LeadDao _leadDao;

  private volatile FollowUpDao _followUpDao;

  private volatile SiteVisitDao _siteVisitDao;

  private volatile TransactionDao _transactionDao;

  private volatile DashboardDao _dashboardDao;

  private volatile ShareHistoryDao _shareHistoryDao;

  private volatile CustomerInterestDao _customerInterestDao;

  private volatile ActivityLogDao _activityLogDao;

  private volatile ReportDao _reportDao;

  private volatile SyncDao _syncDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `properties` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `category` TEXT NOT NULL, `listingType` TEXT NOT NULL, `price` REAL NOT NULL, `deposit` REAL NOT NULL, `location` TEXT NOT NULL, `landmarks` TEXT NOT NULL, `mapLink` TEXT NOT NULL, `carpetArea` REAL, `builtUpArea` REAL, `plotArea` REAL, `bedrooms` INTEGER, `bathrooms` INTEGER, `balconies` INTEGER, `floorNumber` INTEGER, `totalFloors` INTEGER, `furnishing` TEXT NOT NULL, `parking` TEXT NOT NULL, `facing` TEXT NOT NULL, `amenities` TEXT NOT NULL, `waterSupply` TEXT NOT NULL, `electricity` TEXT NOT NULL, `status` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `property_media` (`id` TEXT NOT NULL, `propertyId` TEXT NOT NULL, `type` TEXT NOT NULL, `localUri` TEXT NOT NULL, `remoteUrl` TEXT, `sortOrder` INTEGER NOT NULL, `isCover` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `customers` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `phone` TEXT NOT NULL, `email` TEXT NOT NULL, `preferredType` TEXT, `preferredLocation` TEXT NOT NULL, `budgetMin` REAL, `budgetMax` REAL, `listingPreference` TEXT, `bedroomsRequired` INTEGER, `areaRequired` REAL, `notes` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `customer_interests` (`id` TEXT NOT NULL, `customerId` TEXT NOT NULL, `propertyId` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `leads` (`id` TEXT NOT NULL, `customerId` TEXT NOT NULL, `propertyId` TEXT, `source` TEXT NOT NULL, `status` TEXT NOT NULL, `priority` TEXT NOT NULL, `followUpDate` INTEGER, `notes` TEXT NOT NULL, `lostReason` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `follow_ups` (`id` TEXT NOT NULL, `customerId` TEXT NOT NULL, `leadId` TEXT, `dueAt` INTEGER NOT NULL, `notes` TEXT NOT NULL, `status` TEXT NOT NULL, `completedAt` INTEGER, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `site_visits` (`id` TEXT NOT NULL, `customerId` TEXT NOT NULL, `propertyId` TEXT NOT NULL, `scheduledAt` INTEGER NOT NULL, `meetingLocation` TEXT NOT NULL, `status` TEXT NOT NULL, `feedback` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `transactions` (`id` TEXT NOT NULL, `propertyId` TEXT NOT NULL, `customerId` TEXT NOT NULL, `dealType` TEXT NOT NULL, `dealAmount` REAL NOT NULL, `totalCommission` REAL NOT NULL, `transactionDate` INTEGER NOT NULL, `status` TEXT NOT NULL, `isCollaborative` INTEGER NOT NULL, `notes` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `collaborating_agents` (`id` TEXT NOT NULL, `transactionId` TEXT NOT NULL, `name` TEXT NOT NULL, `phone` TEXT NOT NULL, `role` TEXT NOT NULL, `isOwner` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `commission_allocations` (`id` TEXT NOT NULL, `transactionId` TEXT NOT NULL, `agentId` TEXT NOT NULL, `mode` TEXT NOT NULL, `value` REAL NOT NULL, `amount` REAL NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `commission_payments` (`id` TEXT NOT NULL, `allocationId` TEXT NOT NULL, `amount` REAL NOT NULL, `paidAt` INTEGER NOT NULL, `reference` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `share_history` (`id` TEXT NOT NULL, `propertyId` TEXT NOT NULL, `customerId` TEXT, `targetLabel` TEXT NOT NULL, `mediaCount` INTEGER NOT NULL, `message` TEXT NOT NULL, `sharedAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `activity_log` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `description` TEXT NOT NULL, `refId` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `syncStatus` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '77bbb3f22334e89612efe49d9a483d9c')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `properties`");
        db.execSQL("DROP TABLE IF EXISTS `property_media`");
        db.execSQL("DROP TABLE IF EXISTS `customers`");
        db.execSQL("DROP TABLE IF EXISTS `customer_interests`");
        db.execSQL("DROP TABLE IF EXISTS `leads`");
        db.execSQL("DROP TABLE IF EXISTS `follow_ups`");
        db.execSQL("DROP TABLE IF EXISTS `site_visits`");
        db.execSQL("DROP TABLE IF EXISTS `transactions`");
        db.execSQL("DROP TABLE IF EXISTS `collaborating_agents`");
        db.execSQL("DROP TABLE IF EXISTS `commission_allocations`");
        db.execSQL("DROP TABLE IF EXISTS `commission_payments`");
        db.execSQL("DROP TABLE IF EXISTS `share_history`");
        db.execSQL("DROP TABLE IF EXISTS `activity_log`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsProperties = new HashMap<String, TableInfo.Column>(29);
        _columnsProperties.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("listingType", new TableInfo.Column("listingType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("deposit", new TableInfo.Column("deposit", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("location", new TableInfo.Column("location", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("landmarks", new TableInfo.Column("landmarks", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("mapLink", new TableInfo.Column("mapLink", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("carpetArea", new TableInfo.Column("carpetArea", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("builtUpArea", new TableInfo.Column("builtUpArea", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("plotArea", new TableInfo.Column("plotArea", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("bedrooms", new TableInfo.Column("bedrooms", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("bathrooms", new TableInfo.Column("bathrooms", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("balconies", new TableInfo.Column("balconies", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("floorNumber", new TableInfo.Column("floorNumber", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("totalFloors", new TableInfo.Column("totalFloors", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("furnishing", new TableInfo.Column("furnishing", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("parking", new TableInfo.Column("parking", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("facing", new TableInfo.Column("facing", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("amenities", new TableInfo.Column("amenities", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("waterSupply", new TableInfo.Column("waterSupply", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("electricity", new TableInfo.Column("electricity", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProperties.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysProperties = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesProperties = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoProperties = new TableInfo("properties", _columnsProperties, _foreignKeysProperties, _indicesProperties);
        final TableInfo _existingProperties = TableInfo.read(db, "properties");
        if (!_infoProperties.equals(_existingProperties)) {
          return new RoomOpenHelper.ValidationResult(false, "properties(com.estateagent.app.data.local.PropertyEntity).\n"
                  + " Expected:\n" + _infoProperties + "\n"
                  + " Found:\n" + _existingProperties);
        }
        final HashMap<String, TableInfo.Column> _columnsPropertyMedia = new HashMap<String, TableInfo.Column>(10);
        _columnsPropertyMedia.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("propertyId", new TableInfo.Column("propertyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("localUri", new TableInfo.Column("localUri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("remoteUrl", new TableInfo.Column("remoteUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("sortOrder", new TableInfo.Column("sortOrder", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("isCover", new TableInfo.Column("isCover", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPropertyMedia.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPropertyMedia = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPropertyMedia = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPropertyMedia = new TableInfo("property_media", _columnsPropertyMedia, _foreignKeysPropertyMedia, _indicesPropertyMedia);
        final TableInfo _existingPropertyMedia = TableInfo.read(db, "property_media");
        if (!_infoPropertyMedia.equals(_existingPropertyMedia)) {
          return new RoomOpenHelper.ValidationResult(false, "property_media(com.estateagent.app.data.local.PropertyMediaEntity).\n"
                  + " Expected:\n" + _infoPropertyMedia + "\n"
                  + " Found:\n" + _existingPropertyMedia);
        }
        final HashMap<String, TableInfo.Column> _columnsCustomers = new HashMap<String, TableInfo.Column>(16);
        _columnsCustomers.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("preferredType", new TableInfo.Column("preferredType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("preferredLocation", new TableInfo.Column("preferredLocation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("budgetMin", new TableInfo.Column("budgetMin", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("budgetMax", new TableInfo.Column("budgetMax", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("listingPreference", new TableInfo.Column("listingPreference", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("bedroomsRequired", new TableInfo.Column("bedroomsRequired", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("areaRequired", new TableInfo.Column("areaRequired", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomers.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCustomers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCustomers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomers = new TableInfo("customers", _columnsCustomers, _foreignKeysCustomers, _indicesCustomers);
        final TableInfo _existingCustomers = TableInfo.read(db, "customers");
        if (!_infoCustomers.equals(_existingCustomers)) {
          return new RoomOpenHelper.ValidationResult(false, "customers(com.estateagent.app.data.local.CustomerEntity).\n"
                  + " Expected:\n" + _infoCustomers + "\n"
                  + " Found:\n" + _existingCustomers);
        }
        final HashMap<String, TableInfo.Column> _columnsCustomerInterests = new HashMap<String, TableInfo.Column>(6);
        _columnsCustomerInterests.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomerInterests.put("customerId", new TableInfo.Column("customerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomerInterests.put("propertyId", new TableInfo.Column("propertyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomerInterests.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomerInterests.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomerInterests.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCustomerInterests = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCustomerInterests = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomerInterests = new TableInfo("customer_interests", _columnsCustomerInterests, _foreignKeysCustomerInterests, _indicesCustomerInterests);
        final TableInfo _existingCustomerInterests = TableInfo.read(db, "customer_interests");
        if (!_infoCustomerInterests.equals(_existingCustomerInterests)) {
          return new RoomOpenHelper.ValidationResult(false, "customer_interests(com.estateagent.app.data.local.CustomerInterestEntity).\n"
                  + " Expected:\n" + _infoCustomerInterests + "\n"
                  + " Found:\n" + _existingCustomerInterests);
        }
        final HashMap<String, TableInfo.Column> _columnsLeads = new HashMap<String, TableInfo.Column>(13);
        _columnsLeads.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("customerId", new TableInfo.Column("customerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("propertyId", new TableInfo.Column("propertyId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("source", new TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("followUpDate", new TableInfo.Column("followUpDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("lostReason", new TableInfo.Column("lostReason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLeads.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLeads = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLeads = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLeads = new TableInfo("leads", _columnsLeads, _foreignKeysLeads, _indicesLeads);
        final TableInfo _existingLeads = TableInfo.read(db, "leads");
        if (!_infoLeads.equals(_existingLeads)) {
          return new RoomOpenHelper.ValidationResult(false, "leads(com.estateagent.app.data.local.LeadEntity).\n"
                  + " Expected:\n" + _infoLeads + "\n"
                  + " Found:\n" + _existingLeads);
        }
        final HashMap<String, TableInfo.Column> _columnsFollowUps = new HashMap<String, TableInfo.Column>(10);
        _columnsFollowUps.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("customerId", new TableInfo.Column("customerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("leadId", new TableInfo.Column("leadId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("dueAt", new TableInfo.Column("dueAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("completedAt", new TableInfo.Column("completedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFollowUps.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFollowUps = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFollowUps = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFollowUps = new TableInfo("follow_ups", _columnsFollowUps, _foreignKeysFollowUps, _indicesFollowUps);
        final TableInfo _existingFollowUps = TableInfo.read(db, "follow_ups");
        if (!_infoFollowUps.equals(_existingFollowUps)) {
          return new RoomOpenHelper.ValidationResult(false, "follow_ups(com.estateagent.app.data.local.FollowUpEntity).\n"
                  + " Expected:\n" + _infoFollowUps + "\n"
                  + " Found:\n" + _existingFollowUps);
        }
        final HashMap<String, TableInfo.Column> _columnsSiteVisits = new HashMap<String, TableInfo.Column>(10);
        _columnsSiteVisits.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("customerId", new TableInfo.Column("customerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("propertyId", new TableInfo.Column("propertyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("scheduledAt", new TableInfo.Column("scheduledAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("meetingLocation", new TableInfo.Column("meetingLocation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("feedback", new TableInfo.Column("feedback", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSiteVisits.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSiteVisits = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSiteVisits = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSiteVisits = new TableInfo("site_visits", _columnsSiteVisits, _foreignKeysSiteVisits, _indicesSiteVisits);
        final TableInfo _existingSiteVisits = TableInfo.read(db, "site_visits");
        if (!_infoSiteVisits.equals(_existingSiteVisits)) {
          return new RoomOpenHelper.ValidationResult(false, "site_visits(com.estateagent.app.data.local.SiteVisitEntity).\n"
                  + " Expected:\n" + _infoSiteVisits + "\n"
                  + " Found:\n" + _existingSiteVisits);
        }
        final HashMap<String, TableInfo.Column> _columnsTransactions = new HashMap<String, TableInfo.Column>(13);
        _columnsTransactions.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("propertyId", new TableInfo.Column("propertyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("customerId", new TableInfo.Column("customerId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("dealType", new TableInfo.Column("dealType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("dealAmount", new TableInfo.Column("dealAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("totalCommission", new TableInfo.Column("totalCommission", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("transactionDate", new TableInfo.Column("transactionDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isCollaborative", new TableInfo.Column("isCollaborative", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTransactions = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTransactions = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTransactions = new TableInfo("transactions", _columnsTransactions, _foreignKeysTransactions, _indicesTransactions);
        final TableInfo _existingTransactions = TableInfo.read(db, "transactions");
        if (!_infoTransactions.equals(_existingTransactions)) {
          return new RoomOpenHelper.ValidationResult(false, "transactions(com.estateagent.app.data.local.TransactionEntity).\n"
                  + " Expected:\n" + _infoTransactions + "\n"
                  + " Found:\n" + _existingTransactions);
        }
        final HashMap<String, TableInfo.Column> _columnsCollaboratingAgents = new HashMap<String, TableInfo.Column>(9);
        _columnsCollaboratingAgents.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("transactionId", new TableInfo.Column("transactionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("isOwner", new TableInfo.Column("isOwner", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCollaboratingAgents.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCollaboratingAgents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCollaboratingAgents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCollaboratingAgents = new TableInfo("collaborating_agents", _columnsCollaboratingAgents, _foreignKeysCollaboratingAgents, _indicesCollaboratingAgents);
        final TableInfo _existingCollaboratingAgents = TableInfo.read(db, "collaborating_agents");
        if (!_infoCollaboratingAgents.equals(_existingCollaboratingAgents)) {
          return new RoomOpenHelper.ValidationResult(false, "collaborating_agents(com.estateagent.app.data.local.CollaboratingAgentEntity).\n"
                  + " Expected:\n" + _infoCollaboratingAgents + "\n"
                  + " Found:\n" + _existingCollaboratingAgents);
        }
        final HashMap<String, TableInfo.Column> _columnsCommissionAllocations = new HashMap<String, TableInfo.Column>(9);
        _columnsCommissionAllocations.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("transactionId", new TableInfo.Column("transactionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("agentId", new TableInfo.Column("agentId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("mode", new TableInfo.Column("mode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("value", new TableInfo.Column("value", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionAllocations.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCommissionAllocations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCommissionAllocations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCommissionAllocations = new TableInfo("commission_allocations", _columnsCommissionAllocations, _foreignKeysCommissionAllocations, _indicesCommissionAllocations);
        final TableInfo _existingCommissionAllocations = TableInfo.read(db, "commission_allocations");
        if (!_infoCommissionAllocations.equals(_existingCommissionAllocations)) {
          return new RoomOpenHelper.ValidationResult(false, "commission_allocations(com.estateagent.app.data.local.CommissionAllocationEntity).\n"
                  + " Expected:\n" + _infoCommissionAllocations + "\n"
                  + " Found:\n" + _existingCommissionAllocations);
        }
        final HashMap<String, TableInfo.Column> _columnsCommissionPayments = new HashMap<String, TableInfo.Column>(8);
        _columnsCommissionPayments.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("allocationId", new TableInfo.Column("allocationId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("paidAt", new TableInfo.Column("paidAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("reference", new TableInfo.Column("reference", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCommissionPayments.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCommissionPayments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCommissionPayments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCommissionPayments = new TableInfo("commission_payments", _columnsCommissionPayments, _foreignKeysCommissionPayments, _indicesCommissionPayments);
        final TableInfo _existingCommissionPayments = TableInfo.read(db, "commission_payments");
        if (!_infoCommissionPayments.equals(_existingCommissionPayments)) {
          return new RoomOpenHelper.ValidationResult(false, "commission_payments(com.estateagent.app.data.local.CommissionPaymentEntity).\n"
                  + " Expected:\n" + _infoCommissionPayments + "\n"
                  + " Found:\n" + _existingCommissionPayments);
        }
        final HashMap<String, TableInfo.Column> _columnsShareHistory = new HashMap<String, TableInfo.Column>(10);
        _columnsShareHistory.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("propertyId", new TableInfo.Column("propertyId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("customerId", new TableInfo.Column("customerId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("targetLabel", new TableInfo.Column("targetLabel", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("mediaCount", new TableInfo.Column("mediaCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("sharedAt", new TableInfo.Column("sharedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShareHistory.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysShareHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesShareHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoShareHistory = new TableInfo("share_history", _columnsShareHistory, _foreignKeysShareHistory, _indicesShareHistory);
        final TableInfo _existingShareHistory = TableInfo.read(db, "share_history");
        if (!_infoShareHistory.equals(_existingShareHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "share_history(com.estateagent.app.data.local.ShareHistoryEntity).\n"
                  + " Expected:\n" + _infoShareHistory + "\n"
                  + " Found:\n" + _existingShareHistory);
        }
        final HashMap<String, TableInfo.Column> _columnsActivityLog = new HashMap<String, TableInfo.Column>(8);
        _columnsActivityLog.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("refId", new TableInfo.Column("refId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("syncStatus", new TableInfo.Column("syncStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsActivityLog.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysActivityLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesActivityLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoActivityLog = new TableInfo("activity_log", _columnsActivityLog, _foreignKeysActivityLog, _indicesActivityLog);
        final TableInfo _existingActivityLog = TableInfo.read(db, "activity_log");
        if (!_infoActivityLog.equals(_existingActivityLog)) {
          return new RoomOpenHelper.ValidationResult(false, "activity_log(com.estateagent.app.data.local.ActivityLogEntity).\n"
                  + " Expected:\n" + _infoActivityLog + "\n"
                  + " Found:\n" + _existingActivityLog);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "77bbb3f22334e89612efe49d9a483d9c", "a3c1549ba221856b2099fe2e1194d9e3");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "properties","property_media","customers","customer_interests","leads","follow_ups","site_visits","transactions","collaborating_agents","commission_allocations","commission_payments","share_history","activity_log");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `properties`");
      _db.execSQL("DELETE FROM `property_media`");
      _db.execSQL("DELETE FROM `customers`");
      _db.execSQL("DELETE FROM `customer_interests`");
      _db.execSQL("DELETE FROM `leads`");
      _db.execSQL("DELETE FROM `follow_ups`");
      _db.execSQL("DELETE FROM `site_visits`");
      _db.execSQL("DELETE FROM `transactions`");
      _db.execSQL("DELETE FROM `collaborating_agents`");
      _db.execSQL("DELETE FROM `commission_allocations`");
      _db.execSQL("DELETE FROM `commission_payments`");
      _db.execSQL("DELETE FROM `share_history`");
      _db.execSQL("DELETE FROM `activity_log`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PropertyDao.class, PropertyDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MediaDao.class, MediaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomerDao.class, CustomerDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LeadDao.class, LeadDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FollowUpDao.class, FollowUpDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SiteVisitDao.class, SiteVisitDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TransactionDao.class, TransactionDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DashboardDao.class, DashboardDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ShareHistoryDao.class, ShareHistoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomerInterestDao.class, CustomerInterestDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ActivityLogDao.class, ActivityLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReportDao.class, ReportDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SyncDao.class, SyncDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public PropertyDao propertyDao() {
    if (_propertyDao != null) {
      return _propertyDao;
    } else {
      synchronized(this) {
        if(_propertyDao == null) {
          _propertyDao = new PropertyDao_Impl(this);
        }
        return _propertyDao;
      }
    }
  }

  @Override
  public MediaDao mediaDao() {
    if (_mediaDao != null) {
      return _mediaDao;
    } else {
      synchronized(this) {
        if(_mediaDao == null) {
          _mediaDao = new MediaDao_Impl(this);
        }
        return _mediaDao;
      }
    }
  }

  @Override
  public CustomerDao customerDao() {
    if (_customerDao != null) {
      return _customerDao;
    } else {
      synchronized(this) {
        if(_customerDao == null) {
          _customerDao = new CustomerDao_Impl(this);
        }
        return _customerDao;
      }
    }
  }

  @Override
  public LeadDao leadDao() {
    if (_leadDao != null) {
      return _leadDao;
    } else {
      synchronized(this) {
        if(_leadDao == null) {
          _leadDao = new LeadDao_Impl(this);
        }
        return _leadDao;
      }
    }
  }

  @Override
  public FollowUpDao followUpDao() {
    if (_followUpDao != null) {
      return _followUpDao;
    } else {
      synchronized(this) {
        if(_followUpDao == null) {
          _followUpDao = new FollowUpDao_Impl(this);
        }
        return _followUpDao;
      }
    }
  }

  @Override
  public SiteVisitDao siteVisitDao() {
    if (_siteVisitDao != null) {
      return _siteVisitDao;
    } else {
      synchronized(this) {
        if(_siteVisitDao == null) {
          _siteVisitDao = new SiteVisitDao_Impl(this);
        }
        return _siteVisitDao;
      }
    }
  }

  @Override
  public TransactionDao transactionDao() {
    if (_transactionDao != null) {
      return _transactionDao;
    } else {
      synchronized(this) {
        if(_transactionDao == null) {
          _transactionDao = new TransactionDao_Impl(this);
        }
        return _transactionDao;
      }
    }
  }

  @Override
  public DashboardDao dashboardDao() {
    if (_dashboardDao != null) {
      return _dashboardDao;
    } else {
      synchronized(this) {
        if(_dashboardDao == null) {
          _dashboardDao = new DashboardDao_Impl(this);
        }
        return _dashboardDao;
      }
    }
  }

  @Override
  public ShareHistoryDao shareHistoryDao() {
    if (_shareHistoryDao != null) {
      return _shareHistoryDao;
    } else {
      synchronized(this) {
        if(_shareHistoryDao == null) {
          _shareHistoryDao = new ShareHistoryDao_Impl(this);
        }
        return _shareHistoryDao;
      }
    }
  }

  @Override
  public CustomerInterestDao customerInterestDao() {
    if (_customerInterestDao != null) {
      return _customerInterestDao;
    } else {
      synchronized(this) {
        if(_customerInterestDao == null) {
          _customerInterestDao = new CustomerInterestDao_Impl(this);
        }
        return _customerInterestDao;
      }
    }
  }

  @Override
  public ActivityLogDao activityLogDao() {
    if (_activityLogDao != null) {
      return _activityLogDao;
    } else {
      synchronized(this) {
        if(_activityLogDao == null) {
          _activityLogDao = new ActivityLogDao_Impl(this);
        }
        return _activityLogDao;
      }
    }
  }

  @Override
  public ReportDao reportDao() {
    if (_reportDao != null) {
      return _reportDao;
    } else {
      synchronized(this) {
        if(_reportDao == null) {
          _reportDao = new ReportDao_Impl(this);
        }
        return _reportDao;
      }
    }
  }

  @Override
  public SyncDao syncDao() {
    if (_syncDao != null) {
      return _syncDao;
    } else {
      synchronized(this) {
        if(_syncDao == null) {
          _syncDao = new SyncDao_Impl(this);
        }
        return _syncDao;
      }
    }
  }
}
