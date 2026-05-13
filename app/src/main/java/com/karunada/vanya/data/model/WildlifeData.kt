package com.karunada.vanya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wildlife_data")
data class WildlifeData(
    @PrimaryKey val id: String = "",
    val nameEn: String = "",
    val nameKn: String = "",
    val category: String = "", // Mammal, Bird, Reptile, Plant
    val habitat: String = "",
    val diet: String = "",
    val status: String = "",
    val funFact: String = "",
    val imageUrl: String = "",
    val soundUrl: String = "",
    val videoUrl: String = "",
    val description: String = ""
)
