package com.karunada.vanya.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.karunada.vanya.data.model.User
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().getReference("users")

    suspend fun saveUserType(userId: String, type: String) {
        database.child(userId).child("userType").setValue(type).await()
    }

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    suspend fun getUser(userId: String): User? {
        return database.child(userId).get().await().getValue(User::class.java)
    }
}
