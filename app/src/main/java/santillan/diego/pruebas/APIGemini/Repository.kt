package santillan.diego.pruebas.APIGemini

import android.util.Log
import com.google.genai.Client
import com.google.genai.types.GenerateContentResponse

class GeminiRepositoryaa {

    private val client: Client = Client.builder()
        .apiKey("")
        .build()


    suspend fun generateResponse(prompt: String): String {
        return try {
            val response: GenerateContentResponse =
                client.models.generateContent("gemini-3-pro", prompt, null)
            response.text()
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}

class GeminiRepository {

    private val client: Client = Client.builder()
        .apiKey("")
        .build()

    suspend fun generateResponse(prompt: String): String {
        return try {
            val response = client.models.generateContent(
                "gemini-3-pro",
                prompt,
                null
            )

            Log.d("GeminiRepo", "Response: ${response?.text()}")

            response?.text() ?: "No se recibió respuesta"
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}

