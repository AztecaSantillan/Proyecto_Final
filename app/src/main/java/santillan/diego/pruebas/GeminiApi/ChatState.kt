package santillan.diego.pruebas.GeminiApi

data class ChatState(
    val prompt: String = "",
    var isLoading: Boolean = false,
    val list: MutableList<Chat>? = mutableListOf(),
)
