package com.karunada.vanya.data.local.dao

import androidx.room.*
import com.karunada.vanya.data.model.WildlifeData
import kotlinx.coroutines.flow.Flow

@Dao
interface WildlifeDao {
    @Query("SELECT * FROM wildlife_data")
    fun getAllWildlife(): Flow<List<WildlifeData>>

    @Query("SELECT * FROM wildlife_data WHERE id = :id")
    suspend fun getWildlifeById(id: String): WildlifeData?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWildlife(wildlife: List<WildlifeData>)
}
