package com.karunada.vanya.data.model

data class Alert(
    val id: String = "",
    val animalType: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val timestamp: Long = 0L,
    val expiresAt: Long = 0L,
    val reporterId: String = "",
    val description: String = "",
    val photoUrl: String = "",
    val status: String = "active"
)
