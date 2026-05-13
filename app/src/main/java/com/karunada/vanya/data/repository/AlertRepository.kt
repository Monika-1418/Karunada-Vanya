package com.karunada.vanya.data.repository

import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.data.model.Alert
import com.karunada.vanya.util.Constants
import kotlinx.coroutines.tasks.await

class AlertRepository {
    private val database = FirebaseDatabase.getInstance().getReference(Constants.ALERTS_COLLECTION)

    suspend fun submitAlert(alert: Alert) {
        database.child(alert.id).setValue(alert).await()
    }

    suspend fun getActiveAlerts(): List<Alert> {
        val snapshot = database.get().await()
        val now = System.currentTimeMillis()
        return snapshot.children.mapNotNull { it.getValue(Alert::class.java) }
            .filter { it.expiresAt > now && it.status == "active" }
    }
}
