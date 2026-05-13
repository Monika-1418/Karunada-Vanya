package com.karunada.vanya.data.repository

import com.karunada.vanya.data.local.dao.GuideDao
import com.karunada.vanya.data.model.SafetyGuide
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class GuideRepository(private val guideDao: GuideDao) {
    private val database = FirebaseDatabase.getInstance().getReference(Constants.SAFETY_GUIDES_COLLECTION)

    fun getAllGuides(): Flow<List<SafetyGuide>> = guideDao.getAllGuides()

    suspend fun refreshGuides() {
        val snapshot = database.get().await()
        val guides = snapshot.children.mapNotNull { it.getValue(SafetyGuide::class.java) }
        guideDao.insertGuides(guides)
    }
}
