package com.karunada.vanya.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.karunada.vanya.data.local.dao.WildlifeDao
import com.karunada.vanya.data.local.dao.GuideDao
import com.karunada.vanya.data.local.dao.HistoryDao
import com.karunada.vanya.data.model.WildlifeData
import com.karunada.vanya.data.model.SafetyGuide
import com.karunada.vanya.data.model.UserHistory

@Database(entities = [WildlifeData::class, SafetyGuide::class, UserHistory::class], version = 2)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wildlifeDao(): WildlifeDao
    abstract fun guideDao(): GuideDao
    abstract fun historyDao(): HistoryDao
}
