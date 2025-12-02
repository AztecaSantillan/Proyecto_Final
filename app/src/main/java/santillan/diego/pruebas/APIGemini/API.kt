/*package santillan.diego.pruebas.APIGemini

import com.google.genai.Client
import com.google.genai.types.GenerateContentResponse

class GeminiRepository {
    private val client = Client()

    suspend fun generateResponse(prompt: String): String {
        return try {
            val response: GenerateContentResponse =
                client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
                )
            response.text()
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}*/
