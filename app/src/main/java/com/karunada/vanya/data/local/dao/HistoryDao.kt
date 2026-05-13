package com.karunada.vanya.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.karunada.vanya.data.model.UserHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {
    @Query("SELECT * FROM user_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<UserHistory>>

    @Query("SELECT * FROM user_history WHERE type = :type ORDER BY timestamp DESC")
    fun getHistoryByType(type: String): Flow<List<UserHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: UserHistory)

    @Query("DELETE FROM user_history")
    suspend fun clearHistory()
}
