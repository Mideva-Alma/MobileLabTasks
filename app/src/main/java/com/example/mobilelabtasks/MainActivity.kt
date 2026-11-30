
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
import androidx.compose.foundation.clickable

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
                ConnectApp()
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

data class SocialPost(
    val id: Int,
    val username: String,
    val initials: String,
    val time: String,
    val content: String,
    val likes: Int,
    val liked: Boolean = false
)

@Composable
fun ConnectApp() {

    var selectedTab by remember { mutableStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {

        Box(modifier = Modifier.weight(1f)) {

            when (selectedTab) {
                0 -> FeedScreen()
                1 -> ChatScreen()
                2 -> ProfileScreen()
            }
        }

        NavigationBar(
            containerColor = Color.White
        ) {

            NavigationBarItem(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                icon = { Text("⌂", fontSize = 22.sp) },
                label = { Text("Home") }
            )

            NavigationBarItem(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                icon = { Text("✉", fontSize = 20.sp) },
                label = { Text("Chats") }
            )

            NavigationBarItem(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                icon = { Text("●", fontSize = 20.sp) },
                label = { Text("Profile") }
            )
        }
    }
}

@Composable
fun FeedScreen() {

    val purple = Color(0xFF7357D9)

    val posts = remember {
        mutableStateListOf(
            SocialPost(
                1, "Maya Johnson", "M", "10 min ago",
                "Starting my morning with positive energy! What's everyone working on today?",
                24
            ),
            SocialPost(
                2, "Daniel Kim", "D", "35 min ago",
                "Finally finished my latest coding project. Hard work really pays off!",
                18
            ),
            SocialPost(
                3, "Sarah Williams", "S", "1 hour ago",
                "Reminder: Small progress is still progress. Keep showing up for yourself!",
                42
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6FC))
    ) {

        // Application header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Connect",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = purple,
                modifier = Modifier.weight(1f)
            )

            Text("♡", fontSize = 27.sp, color = purple)
            Spacer(modifier = Modifier.width(16.dp))
            Text("⌕", fontSize = 27.sp, color = purple)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // Stories heading
            item {
                Text(
                    "Your circle",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Stories
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    StoryItem("You", "A", purple)
                    StoryItem("Maya", "M", Color(0xFFE58AA8))
                    StoryItem("Daniel", "D", Color(0xFF5B9BD5))
                    StoryItem("Sarah", "S", Color(0xFF54A88B))
                    StoryItem("James", "J", Color(0xFFE0A34D))
                }
            }

            item {
                Text(
                    "Latest posts",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Social media posts
            items(posts.size) { index ->

                val post = posts[index]

                PostCard(
                    post = post,
                    onLike = {
                        val current = posts[index]

                        posts[index] = current.copy(
                            liked = !current.liked,
                            likes = if (current.liked)
                                current.likes - 1
                            else current.likes + 1
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun StoryItem(
    name: String,
    initial: String,
    color: Color
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Surface(
            modifier = Modifier.size(55.dp),
            shape = CircleShape,
            color = color
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    initial,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 21.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(name, fontSize = 12.sp)
    }
}

@Composable
fun PostCard(
    post: SocialPost,
    onLike: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(modifier = Modifier.padding(14.dp)) {

            // User information
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Avatar(
                    post.initials,
                    Color(0xFF7357D9)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        post.username,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )

                    Text(
                        post.time,
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                }

                Text("⋮", fontSize = 23.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Post content
            Text(
                post.content,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = Color(0xFF333333)
            )

            Spacer(modifier = Modifier.height(14.dp))

            HorizontalDivider(color = Color(0xFFEEEEEE))

            // Post actions
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = if (post.liked) "♥ Liked" else "♡ Like",
                    color = if (post.liked)
                        Color(0xFFE45B79)
                    else Color.DarkGray,
                    modifier = Modifier
                        .clickable { onLike() }
                        .padding(6.dp),
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.width(20.dp))

                Text(
                    "○ Comment",
                    color = Color.DarkGray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    "↗ Share",
                    color = Color.DarkGray,
                    fontSize = 13.sp
                )
            }

            Text(
                "${post.likes} likes",
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F6FC))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Avatar("A", Color(0xFF7357D9))

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Alma Itsura",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "@alma",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Informatics student | Developer | Lifelong learner",
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "12 Posts     250 Followers     180 Following",
            fontWeight = FontWeight.Medium
        )
    }
}
