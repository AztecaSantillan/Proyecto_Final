package santillan.diego.pruebas.APIGemini

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface GeminiApi {
    @Headers("Content-Type: application/json")
    @POST("v1/messages")
    suspend fun sendMessage(@Body request: GeminiRequest): GeminiResponse
}

object RetrofitInstance {
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.gemini.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: GeminiApi by lazy {
        retrofit.create(GeminiApi::class.java)
    }
}

