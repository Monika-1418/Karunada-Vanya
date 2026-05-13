package com.karunada.vanya.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_history")
data class UserHistory(
    @PrimaryKey val id: String,
    val type: String,       // "wiki", "alert", "quiz", "guide"
    val itemId: String,
    val itemName: String,
    val score: Int? = null, // for quiz only
    val totalQuestions: Int? = null,
    val timestamp: Long
)

data class WikiHistory(
    val animalId: String = "",
    val animalName: String = "",
    val viewedAt: Long = System.currentTimeMillis(),
    val viewCount: Int = 1
)

data class QuizHistory(
    val quizId: String = "",
    val score: Int = 0,
    val totalQuestions: Int = 0,
    val completedAt: Long = System.currentTimeMillis()
)

data class GuideHistory(
    val guideId: String = "",
    val guideName: String = "",
    val readAt: Long = System.currentTimeMillis()
)
