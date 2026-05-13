package com.karunada.vanya.data.repository

import com.karunada.vanya.data.local.dao.WildlifeDao
import com.karunada.vanya.data.model.WildlifeData
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class WikiRepository(private val wildlifeDao: WildlifeDao) {
    private val database = FirebaseDatabase.getInstance().getReference(Constants.WILDLIFE_DATA_COLLECTION)

    fun getAllWildlife(): Flow<List<WildlifeData>> = wildlifeDao.getAllWildlife()

    suspend fun refreshWildlife() {
        val snapshot = database.get().await()
        val wildlifeList = snapshot.children.mapNotNull { it.getValue(WildlifeData::class.java) }
        wildlifeDao.insertWildlife(wildlifeList)
    }

    suspend fun getWildlifeById(id: String): WildlifeData? = wildlifeDao.getWildlifeById(id)
}
