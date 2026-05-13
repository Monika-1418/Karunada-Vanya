package com.karunada.vanya.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.karunada.vanya.data.local.Converters;
import com.karunada.vanya.data.model.SafetyGuide;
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
public final class GuideDao_Impl implements GuideDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SafetyGuide> __insertionAdapterOfSafetyGuide;

  private final Converters __converters = new Converters();

  public GuideDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSafetyGuide = new EntityInsertionAdapter<SafetyGuide>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `safety_guides` (`id`,`animalType`,`titleEn`,`titleKn`,`doList`,`dontList`,`emergencyNumber`,`illustrationUrl`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SafetyGuide entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getAnimalType() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getAnimalType());
        }
        if (entity.getTitleEn() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTitleEn());
        }
        if (entity.getTitleKn() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTitleKn());
        }
        final String _tmp = __converters.fromStringList(entity.getDoList());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        final String _tmp_1 = __converters.fromStringList(entity.getDontList());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp_1);
        }
        if (entity.getEmergencyNumber() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getEmergencyNumber());
        }
        if (entity.getIllustrationUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getIllustrationUrl());
        }
      }
    };
  }

  @Override
  public Object insertGuides(final List<SafetyGuide> guides,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSafetyGuide.insert(guides);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SafetyGuide>> getAllGuides() {
    final String _sql = "SELECT * FROM safety_guides";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"safety_guides"}, new Callable<List<SafetyGuide>>() {
      @Override
      @NonNull
      public List<SafetyGuide> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAnimalType = CursorUtil.getColumnIndexOrThrow(_cursor, "animalType");
          final int _cursorIndexOfTitleEn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleEn");
          final int _cursorIndexOfTitleKn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleKn");
          final int _cursorIndexOfDoList = CursorUtil.getColumnIndexOrThrow(_cursor, "doList");
          final int _cursorIndexOfDontList = CursorUtil.getColumnIndexOrThrow(_cursor, "dontList");
          final int _cursorIndexOfEmergencyNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "emergencyNumber");
          final int _cursorIndexOfIllustrationUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "illustrationUrl");
          final List<SafetyGuide> _result = new ArrayList<SafetyGuide>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SafetyGuide _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpAnimalType;
            if (_cursor.isNull(_cursorIndexOfAnimalType)) {
              _tmpAnimalType = null;
            } else {
              _tmpAnimalType = _cursor.getString(_cursorIndexOfAnimalType);
            }
            final String _tmpTitleEn;
            if (_cursor.isNull(_cursorIndexOfTitleEn)) {
              _tmpTitleEn = null;
            } else {
              _tmpTitleEn = _cursor.getString(_cursorIndexOfTitleEn);
            }
            final String _tmpTitleKn;
            if (_cursor.isNull(_cursorIndexOfTitleKn)) {
              _tmpTitleKn = null;
            } else {
              _tmpTitleKn = _cursor.getString(_cursorIndexOfTitleKn);
            }
            final List<String> _tmpDoList;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfDoList)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfDoList);
            }
            _tmpDoList = __converters.toStringList(_tmp);
            final List<String> _tmpDontList;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfDontList)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfDontList);
            }
            _tmpDontList = __converters.toStringList(_tmp_1);
            final String _tmpEmergencyNumber;
            if (_cursor.isNull(_cursorIndexOfEmergencyNumber)) {
              _tmpEmergencyNumber = null;
            } else {
              _tmpEmergencyNumber = _cursor.getString(_cursorIndexOfEmergencyNumber);
            }
            final String _tmpIllustrationUrl;
            if (_cursor.isNull(_cursorIndexOfIllustrationUrl)) {
              _tmpIllustrationUrl = null;
            } else {
              _tmpIllustrationUrl = _cursor.getString(_cursorIndexOfIllustrationUrl);
            }
            _item = new SafetyGuide(_tmpId,_tmpAnimalType,_tmpTitleEn,_tmpTitleKn,_tmpDoList,_tmpDontList,_tmpEmergencyNumber,_tmpIllustrationUrl);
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
}
