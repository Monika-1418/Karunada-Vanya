package com.karunada.vanya.data.local.dao

import androidx.room.*
import com.karunada.vanya.data.model.SafetyGuide
import kotlinx.coroutines.flow.Flow

@Dao
interface GuideDao {
    @Query("SELECT * FROM safety_guides")
    fun getAllGuides(): Flow<List<SafetyGuide>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGuides(guides: List<SafetyGuide>)
}
