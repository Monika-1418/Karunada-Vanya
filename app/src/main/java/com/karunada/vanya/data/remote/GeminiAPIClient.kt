package com.karunada.vanya.data.remote

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

object GeminiAPIClient {
    private const val API_KEY = "YOUR_GEMINI_API_KEY"
    private val model = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = API_KEY
    )

    suspend fun generateAnimalFacts(animalName: String): String? {
        val prompt = """
            Generate a 3-sentence wildlife fact for children about $animalName
            found in Karnataka, India. Include habitat, diet, and one fun fact.
            Keep language simple for ages 8-12.
        """.trimIndent()

        return try {
            val response = model.generateContent(prompt)
            response.text
        } catch (e: Exception) {
            null
        }
    }
}
