package santillan.diego.pruebas.APIGemini

data class GeminiResponse(
    val id: String,
    val message: String
)

data class GeminiRequest(
    val prompt: String
)
