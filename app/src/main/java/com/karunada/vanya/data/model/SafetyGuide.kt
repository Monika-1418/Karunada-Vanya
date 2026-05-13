package com.karunada.vanya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.karunada.vanya.data.local.Converters

@Entity(tableName = "safety_guides")
@TypeConverters(Converters::class)
data class SafetyGuide(
    @PrimaryKey val id: String = "",
    val animalType: String = "",
    val titleEn: String = "",
    val titleKn: String = "",
    val doList: List<String> = emptyList(),
    val dontList: List<String> = emptyList(),
    val emergencyNumber: String = "",
    val illustrationUrl: String = ""
)
