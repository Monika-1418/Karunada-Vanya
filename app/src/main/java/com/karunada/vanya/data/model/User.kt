package com.karunada.vanya.data.model

data class User(
    val userId: String = "",
    val fullName: String = "",
    val age: Int = 0,
    val email: String = "",
    val userType: String = "Adult",
    val language: String = "English",
    val fcmToken: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis()
)
