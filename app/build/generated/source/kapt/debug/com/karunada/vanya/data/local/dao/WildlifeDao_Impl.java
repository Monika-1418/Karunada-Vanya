package com.karunada.vanya.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.karunada.vanya.data.model.WildlifeData;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class WildlifeDao_Impl implements WildlifeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WildlifeData> __insertionAdapterOfWildlifeData;

  public WildlifeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWildlifeData = new EntityInsertionAdapter<WildlifeData>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `wildlife_data` (`id`,`nameEn`,`nameKn`,`category`,`habitat`,`diet`,`status`,`funFact`,`imageUrl`,`soundUrl`,`description`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WildlifeData entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getNameEn() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNameEn());
        }
        if (entity.getNameKn() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNameKn());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        if (entity.getHabitat() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getHabitat());
        }
        if (entity.getDiet() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDiet());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getStatus());
        }
        if (entity.getFunFact() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFunFact());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getImageUrl());
        }
        if (entity.getSoundUrl() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getSoundUrl());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getDescription());
        }
      }
    };
  }

  @Override
  public Object insertWildlife(final List<WildlifeData> wildlife,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWildlifeData.insert(wildlife);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<WildlifeData>> getAllWildlife() {
    final String _sql = "SELECT * FROM wildlife_data";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wildlife_data"}, new Callable<List<WildlifeData>>() {
      @Override
      @NonNull
      public List<WildlifeData> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameKn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKn");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfHabitat = CursorUtil.getColumnIndexOrThrow(_cursor, "habitat");
          final int _cursorIndexOfDiet = CursorUtil.getColumnIndexOrThrow(_cursor, "diet");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFunFact = CursorUtil.getColumnIndexOrThrow(_cursor, "funFact");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfSoundUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "soundUrl");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final List<WildlifeData> _result = new ArrayList<WildlifeData>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WildlifeData _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpNameEn;
            if (_cursor.isNull(_cursorIndexOfNameEn)) {
              _tmpNameEn = null;
            } else {
              _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            }
            final String _tmpNameKn;
            if (_cursor.isNull(_cursorIndexOfNameKn)) {
              _tmpNameKn = null;
            } else {
              _tmpNameKn = _cursor.getString(_cursorIndexOfNameKn);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpHabitat;
            if (_cursor.isNull(_cursorIndexOfHabitat)) {
              _tmpHabitat = null;
            } else {
              _tmpHabitat = _cursor.getString(_cursorIndexOfHabitat);
            }
            final String _tmpDiet;
            if (_cursor.isNull(_cursorIndexOfDiet)) {
              _tmpDiet = null;
            } else {
              _tmpDiet = _cursor.getString(_cursorIndexOfDiet);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpFunFact;
            if (_cursor.isNull(_cursorIndexOfFunFact)) {
              _tmpFunFact = null;
            } else {
              _tmpFunFact = _cursor.getString(_cursorIndexOfFunFact);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpSoundUrl;
            if (_cursor.isNull(_cursorIndexOfSoundUrl)) {
              _tmpSoundUrl = null;
            } else {
              _tmpSoundUrl = _cursor.getString(_cursorIndexOfSoundUrl);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item = new WildlifeData(_tmpId,_tmpNameEn,_tmpNameKn,_tmpCategory,_tmpHabitat,_tmpDiet,_tmpStatus,_tmpFunFact,_tmpImageUrl,_tmpSoundUrl,_tmpDescription);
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
  public Object getWildlifeById(final String id,
      final Continuation<? super WildlifeData> $completion) {
    final String _sql = "SELECT * FROM wildlife_data WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<WildlifeData>() {
      @Override
      @Nullable
      public WildlifeData call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameKn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameKn");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfHabitat = CursorUtil.getColumnIndexOrThrow(_cursor, "habitat");
          final int _cursorIndexOfDiet = CursorUtil.getColumnIndexOrThrow(_cursor, "diet");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfFunFact = CursorUtil.getColumnIndexOrThrow(_cursor, "funFact");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfSoundUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "soundUrl");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final WildlifeData _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpNameEn;
            if (_cursor.isNull(_cursorIndexOfNameEn)) {
              _tmpNameEn = null;
            } else {
              _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            }
            final String _tmpNameKn;
            if (_cursor.isNull(_cursorIndexOfNameKn)) {
              _tmpNameKn = null;
            } else {
              _tmpNameKn = _cursor.getString(_cursorIndexOfNameKn);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpHabitat;
            if (_cursor.isNull(_cursorIndexOfHabitat)) {
              _tmpHabitat = null;
            } else {
              _tmpHabitat = _cursor.getString(_cursorIndexOfHabitat);
            }
            final String _tmpDiet;
            if (_cursor.isNull(_cursorIndexOfDiet)) {
              _tmpDiet = null;
            } else {
              _tmpDiet = _cursor.getString(_cursorIndexOfDiet);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpFunFact;
            if (_cursor.isNull(_cursorIndexOfFunFact)) {
              _tmpFunFact = null;
            } else {
              _tmpFunFact = _cursor.getString(_cursorIndexOfFunFact);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpSoundUrl;
            if (_cursor.isNull(_cursorIndexOfSoundUrl)) {
              _tmpSoundUrl = null;
            } else {
              _tmpSoundUrl = _cursor.getString(_cursorIndexOfSoundUrl);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _result = new WildlifeData(_tmpId,_tmpNameEn,_tmpNameKn,_tmpCategory,_tmpHabitat,_tmpDiet,_tmpStatus,_tmpFunFact,_tmpImageUrl,_tmpSoundUrl,_tmpDescription);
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
}
