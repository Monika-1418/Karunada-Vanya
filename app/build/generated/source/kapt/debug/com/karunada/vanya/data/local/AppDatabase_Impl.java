package com.karunada.vanya.data.local;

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
import com.karunada.vanya.data.local.dao.GuideDao;
import com.karunada.vanya.data.local.dao.GuideDao_Impl;
import com.karunada.vanya.data.local.dao.HistoryDao;
import com.karunada.vanya.data.local.dao.HistoryDao_Impl;
import com.karunada.vanya.data.local.dao.WildlifeDao;
import com.karunada.vanya.data.local.dao.WildlifeDao_Impl;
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

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile WildlifeDao _wildlifeDao;

  private volatile GuideDao _guideDao;

  private volatile HistoryDao _historyDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `wildlife_data` (`id` TEXT NOT NULL, `nameEn` TEXT NOT NULL, `nameKn` TEXT NOT NULL, `category` TEXT NOT NULL, `habitat` TEXT NOT NULL, `diet` TEXT NOT NULL, `status` TEXT NOT NULL, `funFact` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `soundUrl` TEXT NOT NULL, `description` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `safety_guides` (`id` TEXT NOT NULL, `animalType` TEXT NOT NULL, `titleEn` TEXT NOT NULL, `titleKn` TEXT NOT NULL, `doList` TEXT NOT NULL, `dontList` TEXT NOT NULL, `emergencyNumber` TEXT NOT NULL, `illustrationUrl` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_history` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `itemId` TEXT NOT NULL, `itemName` TEXT NOT NULL, `score` INTEGER, `totalQuestions` INTEGER, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a019d776f4d9808ff71e2110b7f166be')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `wildlife_data`");
        db.execSQL("DROP TABLE IF EXISTS `safety_guides`");
        db.execSQL("DROP TABLE IF EXISTS `user_history`");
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
        final HashMap<String, TableInfo.Column> _columnsWildlifeData = new HashMap<String, TableInfo.Column>(11);
        _columnsWildlifeData.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("nameEn", new TableInfo.Column("nameEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("nameKn", new TableInfo.Column("nameKn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("habitat", new TableInfo.Column("habitat", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("diet", new TableInfo.Column("diet", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("funFact", new TableInfo.Column("funFact", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("soundUrl", new TableInfo.Column("soundUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWildlifeData.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWildlifeData = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWildlifeData = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWildlifeData = new TableInfo("wildlife_data", _columnsWildlifeData, _foreignKeysWildlifeData, _indicesWildlifeData);
        final TableInfo _existingWildlifeData = TableInfo.read(db, "wildlife_data");
        if (!_infoWildlifeData.equals(_existingWildlifeData)) {
          return new RoomOpenHelper.ValidationResult(false, "wildlife_data(com.karunada.vanya.data.model.WildlifeData).\n"
                  + " Expected:\n" + _infoWildlifeData + "\n"
                  + " Found:\n" + _existingWildlifeData);
        }
        final HashMap<String, TableInfo.Column> _columnsSafetyGuides = new HashMap<String, TableInfo.Column>(8);
        _columnsSafetyGuides.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("animalType", new TableInfo.Column("animalType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("titleEn", new TableInfo.Column("titleEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("titleKn", new TableInfo.Column("titleKn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("doList", new TableInfo.Column("doList", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("dontList", new TableInfo.Column("dontList", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("emergencyNumber", new TableInfo.Column("emergencyNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSafetyGuides.put("illustrationUrl", new TableInfo.Column("illustrationUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSafetyGuides = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSafetyGuides = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSafetyGuides = new TableInfo("safety_guides", _columnsSafetyGuides, _foreignKeysSafetyGuides, _indicesSafetyGuides);
        final TableInfo _existingSafetyGuides = TableInfo.read(db, "safety_guides");
        if (!_infoSafetyGuides.equals(_existingSafetyGuides)) {
          return new RoomOpenHelper.ValidationResult(false, "safety_guides(com.karunada.vanya.data.model.SafetyGuide).\n"
                  + " Expected:\n" + _infoSafetyGuides + "\n"
                  + " Found:\n" + _existingSafetyGuides);
        }
        final HashMap<String, TableInfo.Column> _columnsUserHistory = new HashMap<String, TableInfo.Column>(7);
        _columnsUserHistory.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("itemId", new TableInfo.Column("itemId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("itemName", new TableInfo.Column("itemName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("score", new TableInfo.Column("score", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("totalQuestions", new TableInfo.Column("totalQuestions", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserHistory.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserHistory = new TableInfo("user_history", _columnsUserHistory, _foreignKeysUserHistory, _indicesUserHistory);
        final TableInfo _existingUserHistory = TableInfo.read(db, "user_history");
        if (!_infoUserHistory.equals(_existingUserHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "user_history(com.karunada.vanya.data.model.UserHistory).\n"
                  + " Expected:\n" + _infoUserHistory + "\n"
                  + " Found:\n" + _existingUserHistory);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a019d776f4d9808ff71e2110b7f166be", "11ae0d2f19ec03ebacd9d89d7880633d");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "wildlife_data","safety_guides","user_history");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `wildlife_data`");
      _db.execSQL("DELETE FROM `safety_guides`");
      _db.execSQL("DELETE FROM `user_history`");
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
    _typeConvertersMap.put(WildlifeDao.class, WildlifeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GuideDao.class, GuideDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(HistoryDao.class, HistoryDao_Impl.getRequiredConverters());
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
  public WildlifeDao wildlifeDao() {
    if (_wildlifeDao != null) {
      return _wildlifeDao;
    } else {
      synchronized(this) {
        if(_wildlifeDao == null) {
          _wildlifeDao = new WildlifeDao_Impl(this);
        }
        return _wildlifeDao;
      }
    }
  }

  @Override
  public GuideDao guideDao() {
    if (_guideDao != null) {
      return _guideDao;
    } else {
      synchronized(this) {
        if(_guideDao == null) {
          _guideDao = new GuideDao_Impl(this);
        }
        return _guideDao;
      }
    }
  }

  @Override
  public HistoryDao historyDao() {
    if (_historyDao != null) {
      return _historyDao;
    } else {
      synchronized(this) {
        if(_historyDao == null) {
          _historyDao = new HistoryDao_Impl(this);
        }
        return _historyDao;
      }
    }
  }
}
