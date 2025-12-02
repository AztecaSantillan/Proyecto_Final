package santillan.diego.pruebas.APIGemini

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import santillan.diego.pruebas.APIGemini.GeminiRepository

// Modelo de mensaje
data class ChatMessage(val text: String, val isUser: Boolean)

class ChatViewModel : ViewModel() {

    private val repository = GeminiRepository()

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    fun sendMessage(message: String) {

        _messages.value = _messages.value + ChatMessage(message, true)


        viewModelScope.launch {
            val responseText = repository.generateResponse(message)
            _messages.value = _messages.value + ChatMessage(responseText, false)
        }
    }
}
