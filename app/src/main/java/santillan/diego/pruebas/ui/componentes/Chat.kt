package santillan.diego.pruebas.ui.componentes

import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import santillan.diego.pruebas.GeminiApi.ChatInput
import santillan.diego.pruebas.GeminiApi.ChatList
import santillan.diego.pruebas.GeminiApi.ChatStateEvent
import santillan.diego.pruebas.GeminiApi.ChatViewModel
import santillan.diego.pruebas.GeminiApi.DeleteDialog

class ChatScreen : Screen {
    @Composable
    override fun Content() {
        ChatScreenContent()
    }
}


private val ChatBackground = Color(0xFF0F1A0F)
private val BubbleSender = Color(0xFF2E7D32)
private val BubbleReceiver = Color(0xFF243349)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreenContent(viewModel: ChatViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
                      onBackClick: () -> Unit = {}) {
    val state = viewModel.state.collectAsState()
    val lazyState = rememberLazyListState()
    val activity = LocalActivity.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {

            Row(
                Modifier
                    .fillMaxWidth()
                    .background(ChatBackground)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                ProfileIcon()
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("Mich IA", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Online", color = Color.Green, fontSize = 12.sp)
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.MoreVert, contentDescription = null, tint = Color.White)
            }
        },
        containerColor = ChatBackground
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(ChatBackground)
        ) {


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                val messages = state.value.list ?: emptyList()
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    state = lazyState,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    items(messages) { chat ->
                        ChatList(chat = chat)
                    }
                }

                if (messages.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = viewModel.emojiList, fontSize = 46.sp, color = Color.Gray)
                    }
                }
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChatInput(
                    text = state.value.prompt,
                    onTextChange = { viewModel.onEvent(ChatStateEvent.EnteredPrompt(it)) },
                    sendCLick = {
                        viewModel.onEvent(ChatStateEvent.ButtonClicked)
                    },
                    progress = state.value.isLoading
                )
            }
        }


        DeleteDialog(
            isDialog = viewModel.dialogHistory,
            cancel = { viewModel.dismissDialogHistory() },
            delete = {
                viewModel.onEvent(ChatStateEvent.ClearChatClicked)
                viewModel.dismissDialogHistory()
            }
        )
    }


    if (!state.value.list.isNullOrEmpty()) {
        LaunchedEffect(state.value.list!!.size) {
            lazyState.animateScrollToItem(state.value.list!!.lastIndex)
        }
    }
}


@Composable
fun ProfileIcon(
    size: androidx.compose.ui.unit.Dp = 42.dp,
    iconTint: Color = Color.White,
    background: Color = Color(0xFF243349)
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(size * 0.55f)
        )
    }
}
