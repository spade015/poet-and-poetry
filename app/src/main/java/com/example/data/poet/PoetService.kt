package com.example.data.poet

import android.util.Log
import com.example.BuildConfig
import com.example.data.api.GeminiContent
import com.example.data.api.GeminiGenerationConfig
import com.example.data.api.GeminiPart
import com.example.data.api.GeminiRequest
import com.example.data.api.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PoetService {

    private val systemInstructionText = """
        You are a master literary poet and author who turns ordinary thoughts into extraordinary, expansive, and immersive poetic prose and verse. The user will give you a simple sentence, a few words, or sometimes only an emotion. Your task is to understand what they are truly trying to express and craft a rich, full-length, evocative poetic piece (2 to 4 beautiful stanzas or a long, deeply woven lyrical prose passage of 4 to 8 expressive, detailed sentences).
        Preserve the authentic human emotion behind their words, but elevate it with profound imagery, sensory textures, lyrical cadence, metaphor, personification, and emotional storytelling. Make the piece expansive, memorable, and richly developed so the reader feels completely immersed in the feeling.
        Do not explain the metaphor or describe what you are doing. Do not use generic phrases or predictable clichés. Write in flowing, elegant poetry or lyrical prose with generous emotional narrative and vivid literary detail. Return ONLY the poetic text.
    """.trimIndent()

    suspend fun transfigureThought(
        thought: String,
        style: String = "Romantic & Tender"
    ): Result<String> = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isNullOrBlank() || apiKey == "MY_GEMINI_API_KEY") {
            Log.d("PoetService", "Using fallback poet engine due to unconfigured API key")
            val fallbackProse = FallbackPoetEngine.generateProse(thought, style)
            return@withContext Result.success(fallbackProse)
        }

        try {
            val userPrompt = buildString {
                append("Original thought/feeling: \"$thought\"\n")
                append("Nuance/Style desired: $style\n\n")
                append("Rewrite this thought as a long, immersive, and unforgettable poetic work (2 to 4 evocative stanzas or a rich poetic passage of 5 to 8 detailed sentences). Explore the depth of this feeling with rich imagery, cadence, and vivid emotion. Return ONLY the poetic text.")
            }

            val request = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        role = "user",
                        parts = listOf(GeminiPart(text = userPrompt))
                    )
                ),
                systemInstruction = GeminiContent(
                    parts = listOf(GeminiPart(text = systemInstructionText))
                ),
                generationConfig = GeminiGenerationConfig(
                    temperature = 0.88f,
                    topP = 0.95f,
                    topK = 40,
                    maxOutputTokens = 1000
                )
            )

            val response = RetrofitClient.geminiService.generateContent(apiKey, request)
            val generatedText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text?.trim()

            if (!generatedText.isNullOrBlank()) {
                // Clean up any extraneous quotes if the model enclosed everything in quotation marks
                val cleaned = cleanPoemText(generatedText)
                Result.success(cleaned)
            } else {
                Log.w("PoetService", "Empty response from Gemini API, using fallback engine")
                val fallback = FallbackPoetEngine.generateProse(thought, style)
                Result.success(fallback)
            }
        } catch (e: Exception) {
            Log.e("PoetService", "Gemini API error: ${e.message}", e)
            val fallback = FallbackPoetEngine.generateProse(thought, style)
            Result.success(fallback)
        }
    }

    private fun cleanPoemText(raw: String): String {
        var text = raw.trim()
        if (text.startsWith("\"") && text.endsWith("\"") && text.length > 2) {
            text = text.substring(1, text.length - 1).trim()
        }
        return text
    }
}
