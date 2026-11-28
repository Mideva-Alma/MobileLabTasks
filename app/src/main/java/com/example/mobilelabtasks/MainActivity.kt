
package com.example.mobilelabtasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(
    val sender: String,
    val message: String,
    val time: String,
    val isMine: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                ChatScreen()
            }
        }
    }
}

@Composable
fun ChatScreen() {

    val messages = remember {
        mutableStateListOf(
            ChatMessage("Maya", "Hey! How are you doing?", "10:30", false),
            ChatMessage("You", "I'm doing great! How about you?", "10:31", true),
            ChatMessage("Maya", "I'm good too. Have you started the project?", "10:32", false),
            ChatMessage("You", "Yes! Working on the chat interface right now.", "10:33", true),
            ChatMessage("Maya", "That's awesome! Keep going.", "10:34", false)
        )
    }

    var messageText by remember { mutableStateOf("") }

    val purple = Color(0xFF7357D9)
    val backgroundColor = Color(0xFFF7F6FC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        // Chat header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Avatar("M", purple)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Maya Johnson",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Text(
                    text = "Online",
                    color = Color(0xFF36A56A),
                    fontSize = 13.sp
                )
            }

            Text(
                text = "⋮",
                fontSize = 28.sp,
                color = Color.DarkGray
            )
        }

        // Conversation
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                Text(
                    text = "TODAY",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            items(messages) { message ->
                MessageBubble(message, purple)
            }
        }

        // Message input area
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .navigationBarsPadding()
                .imePadding()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Type a message...") },
                shape = RoundedCornerShape(24.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (messageText.isNotBlank()) {
                        messages.add(
                            ChatMessage(
                                sender = "You",
                                message = messageText.trim(),
                                time = java.text.SimpleDateFormat(
                                    "HH:mm",
                                    java.util.Locale.getDefault()
                                ).format(java.util.Date()),
                                isMine = true
                            )
                        )
                        messageText = ""
                    }
                },
                enabled = messageText.isNotBlank(),
                shape = CircleShape,
                contentPadding = PaddingValues(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purple
                )
            ) {
                Text("➤", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun Avatar(initial: String, color: Color) {
    Surface(
        modifier = Modifier.size(44.dp),
        shape = CircleShape,
        color = color
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = initial,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun MessageBubble(message: ChatMessage, purple: Color) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isMine)
            Arrangement.End else Arrangement.Start
    ) {

        Column(
            horizontalAlignment = if (message.isMine)
                Alignment.End else Alignment.Start
        ) {

            Text(
                text = message.sender,
                fontSize = 11.sp,
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 6.dp)
            )

            Spacer(modifier = Modifier.height(3.dp))

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (message.isMine)
                    purple else Color.White,
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(12.dp)) {

                    Text(
                        text = message.message,
                        color = if (message.isMine)
                            Color.White else Color.DarkGray,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = message.time,
                        color = if (message.isMine)
                            Color.White.copy(alpha = 0.7f)
                        else Color.Gray,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}
