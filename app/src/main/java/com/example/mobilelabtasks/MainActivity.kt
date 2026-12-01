package com.example.mobilelabtasks

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF7357D9)
private val Pink = Color(0xFFFF4F9A)
private val Orange = Color(0xFFFF9A44)
private val Teal = Color(0xFF1FB5A3)
private val Blue = Color(0xFF4C8DFF)
private val AppBackground = Color(0xFFF7F6FC)

private val HeaderBrush = Brush.horizontalGradient(listOf(Purple, Pink))
private val StoryBrush = Brush.sweepGradient(listOf(Orange, Pink, Purple, Orange))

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

// ---------------- REUSABLE COMPONENTS ----------------

@Composable
fun HeaderIcon(
    icon: ImageVector,
    description: String,
    tint: Color = Color.White,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.2f))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = tint
        )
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
                initial,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}

// ---------------- CHAT DATA ----------------

data class ChatMessage(
    val sender: String,
    val message: String,
    val time: String,
    val isMine: Boolean
)

// ---------------- CHAT SCREEN ----------------

@Composable
fun ChatScreen() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Maya", "Hey! How are you doing?", "10:30", false),
            ChatMessage("You", "I'm doing great!", "10:31", true),
            ChatMessage("Maya", "Have you started the project?", "10:32", false),
            ChatMessage("You", "Yes! Working on the chat interface.", "10:33", true),
            ChatMessage("Maya", "That's awesome! Keep going.", "10:34", false)
        )
    }

    var messageText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderBrush)
                .statusBarsPadding()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Avatar("M", Pink)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Maya Johnson",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.White
                )
                Text("Online", color = Color(0xFFB9FFD6), fontSize = 13.sp)
            }

            Icon(
                imageVector = Icons.Filled.MoreVert,
                contentDescription = "More options",
                tint = Color.White
            )
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "TODAY",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }

            items(messages) { message ->
                MessageBubble(message, Purple)
            }
        }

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
                        val time = java.text.SimpleDateFormat(
                            "HH:mm",
                            java.util.Locale.getDefault()
                        ).format(java.util.Date())

                        messages.add(
                            ChatMessage("You", messageText.trim(), time, true)
                        )
                        messageText = ""
                    }
                },
                enabled = messageText.isNotBlank(),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Pink)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send"
                )
            }
        }
    }
}

// ---------------- MESSAGE BUBBLE ----------------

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
            Text(message.sender, fontSize = 11.sp, color = Color.Gray)

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (message.isMine) purple else Color.White,
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        message.message,
                        color = if (message.isMine) Color.White else Color.DarkGray
                    )
                    Text(
                        message.time,
                        fontSize = 10.sp,
                        color = if (message.isMine)
                            Color.White.copy(alpha = 0.7f) else Color.Gray
                    )
                }
            }
        }
    }
}

// ---------------- SOCIAL MEDIA DATA ----------------

data class SocialPost(
    val id: Int,
    val username: String,
    val initials: String,
    val time: String,
    val content: String,
    val likes: Int,
    val comments: Int,
    val tag: String,
    val avatarColor: Color,
    val bannerStart: Color,
    val bannerEnd: Color,
    val liked: Boolean = false
)

// ---------------- MAIN NAVIGATION ----------------

@Composable
fun ConnectApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    val navColors = NavigationBarItemDefaults.colors(
        selectedIconColor = Purple,
        selectedTextColor = Purple,
        indicatorColor = Color(0xFFEDE7FF)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            when (selectedTab) {
                0 -> FeedScreen()
                1 -> ChatScreen()
                2 -> ProfileScreen()
            }
        }

        NavigationBar(containerColor = Color.White) {
            NavigationBarItem(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                label = { Text("Home") },
                colors = navColors
            )

            NavigationBarItem(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                icon = { Icon(Icons.Filled.Email, contentDescription = "Chats") },
                label = { Text("Chats") },
                colors = navColors
            )

            NavigationBarItem(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
                label = { Text("Profile") },
                colors = navColors
            )
        }
    }
}

// ---------------- SOCIAL MEDIA FEED ----------------

@Composable
fun FeedScreen() {
    val context = LocalContext.current

    val posts = remember {
        mutableStateListOf(
            SocialPost(
                id = 1, username = "Maya Johnson", initials = "M", time = "10 min ago",
                content = "Starting my morning with positive energy! What's everyone working on today?",
                likes = 24, comments = 6, tag = "#GoodVibes",
                avatarColor = Pink, bannerStart = Orange, bannerEnd = Pink
            ),
            SocialPost(
                id = 2, username = "Daniel Kim", initials = "D", time = "35 min ago",
                content = "Finally finished my latest coding project. Hard work really pays off!",
                likes = 18, comments = 4, tag = "#CodeLife",
                avatarColor = Blue, bannerStart = Blue, bannerEnd = Purple
            ),
            SocialPost(
                id = 3, username = "Sarah Williams", initials = "S", time = "1 hour ago",
                content = "Reminder: Small progress is still progress. Keep showing up for yourself!",
                likes = 42, comments = 11, tag = "#Motivation",
                avatarColor = Teal, bannerStart = Teal, bannerEnd = Blue
            ),
            SocialPost(
                id = 4, username = "James Otieno", initials = "J", time = "2 hours ago",
                content = "Sunset walk after a long day of lectures. Highly recommend it!",
                likes = 31, comments = 8, tag = "#Sunset",
                avatarColor = Orange, bannerStart = Orange, bannerEnd = Purple
            )
        )
    }

    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var headerLiked by remember { mutableStateOf(false) }
    var menuOpen by remember { mutableStateOf(false) }

    val visiblePosts = if (searchQuery.isBlank()) {
        posts.toList()
    } else {
        posts.filter {
            it.username.contains(searchQuery, ignoreCase = true) ||
                    it.content.contains(searchQuery, ignoreCase = true) ||
                    it.tag.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        // ----- HEADER -----
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderBrush)
                .statusBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Connect",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )

                HeaderIcon(
                    icon = if (headerLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    description = "Like",
                    tint = if (headerLiked) Color(0xFFFFD6E5) else Color.White
                ) {
                    headerLiked = !headerLiked
                }

                Spacer(modifier = Modifier.width(8.dp))

                HeaderIcon(
                    icon = Icons.Filled.Search,
                    description = "Search"
                ) {
                    showSearch = !showSearch
                    if (!showSearch) searchQuery = ""
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box {
                    HeaderIcon(
                        icon = Icons.Filled.MoreVert,
                        description = "Menu"
                    ) {
                        menuOpen = true
                    }

                    DropdownMenu(
                        expanded = menuOpen,
                        onDismissRequest = { menuOpen = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Menu Samples") },
                            onClick = {
                                menuOpen = false
                                context.startActivity(
                                    Intent(context, MenuActivity::class.java)
                                )
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Settings") },
                            onClick = {
                                menuOpen = false
                                Toast.makeText(context, "Settings selected", Toast.LENGTH_SHORT).show()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Help") },
                            onClick = {
                                menuOpen = false
                                Toast.makeText(context, "Help selected", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }

            if (showSearch) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 12.dp),
                    placeholder = { Text("Search posts or people...") },
                    leadingIcon = {
                        Icon(Icons.Filled.Search, contentDescription = null, tint = Purple)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White
                    )
                )
            }
        }

        // ----- FEED -----
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (searchQuery.isBlank()) {
                item {
                    Text("Your circle", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                }

                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        item { StoryItem("You", "A", Purple) }
                        item { StoryItem("Maya", "M", Pink) }
                        item { StoryItem("Daniel", "D", Blue) }
                        item { StoryItem("Sarah", "S", Teal) }
                        item { StoryItem("James", "J", Orange) }
                    }
                }

                item {
                    Text("Latest posts", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                item {
                    Text(
                        "${visiblePosts.size} result(s) for \"$searchQuery\"",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Purple
                    )
                }
            }

            if (visiblePosts.isEmpty()) {
                item {
                    Text("No matching posts found.", color = Color.Gray)
                }
            }

            items(visiblePosts, key = { it.id }) { post ->
                PostCard(
                    post = post,
                    onLike = {
                        val index = posts.indexOfFirst { it.id == post.id }

                        if (index != -1) {
                            val current = posts[index]
                            posts[index] = current.copy(
                                liked = !current.liked,
                                likes = if (current.liked)
                                    current.likes - 1 else current.likes + 1
                            )
                        }
                    }
                )
            }
        }
    }
}

// ---------------- STORIES ----------------

@Composable
fun StoryItem(name: String, initial: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(66.dp)
                .border(3.dp, StoryBrush, CircleShape)
                .padding(5.dp)
                .clip(CircleShape)
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                initial,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        Spacer(modifier = Modifier.height(5.dp))
        Text(name, fontSize = 12.sp)
    }
}

// ---------------- POST CARD ----------------

@Composable
fun PostCard(post: SocialPost, onLike: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(post.initials, post.avatarColor)

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(post.username, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(post.time, color = Color.Gray, fontSize = 11.sp)
                }

                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    contentDescription = "Post options",
                    tint = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                post.content,
                fontSize = 14.sp,
                color = Color(0xFF333333)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(listOf(post.bannerStart, post.bannerEnd))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    post.tag,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onLike() }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (post.liked)
                            Icons.Filled.Favorite
                        else
                            Icons.Filled.FavoriteBorder,
                        contentDescription = "Like",
                        tint = if (post.liked) Pink else Color.DarkGray,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "${post.likes}",
                        color = if (post.liked) Pink else Color.DarkGray,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Icon(
                    imageVector = Icons.Outlined.ChatBubbleOutline,
                    contentDescription = "Comment",
                    tint = Color.DarkGray,
                    modifier = Modifier.size(21.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "${post.comments}",
                    color = Color.DarkGray,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                Icon(
                    imageVector = Icons.Filled.Share,
                    contentDescription = "Share",
                    tint = Purple,
                    modifier = Modifier.size(21.dp)
                )
            }
        }
    }
}

// ---------------- PROFILE SCREEN ----------------

@Composable
fun ProfileStat(number: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(number, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = Purple)
            Text(label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ProfileScreen() {
    val context = LocalContext.current

    val tiles = listOf(
        listOf(Purple, Pink), listOf(Orange, Pink), listOf(Blue, Teal),
        listOf(Teal, Purple), listOf(Pink, Orange), listOf(Purple, Blue),
        listOf(Orange, Purple), listOf(Blue, Pink), listOf(Teal, Orange)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(Brush.linearGradient(listOf(Purple, Pink, Orange)))
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = 52.dp)
                    .size(104.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .padding(5.dp)
                    .clip(CircleShape)
                    .background(Purple),
                contentAlignment = Alignment.Center
            ) {
                Text("A", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(60.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Alma Itsura", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            Text("@alma", color = Purple, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "Informatics student | Developer | Lifelong learner",
                textAlign = TextAlign.Center,
                color = Color.DarkGray,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProfileStat("12", "Posts", Modifier.weight(1f))
            ProfileStat("250", "Followers", Modifier.weight(1f))
            ProfileStat("180", "Following", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    Toast.makeText(context, "Edit profile clicked", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Purple)
            ) {
                Text("Edit Profile")
            }

            OutlinedButton(
                onClick = {
                    Toast.makeText(context, "Profile shared", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Share Profile", color = Purple)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            "My moments",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(tiles.size) { index ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Brush.linearGradient(tiles[index]))
                )
            }
        }
    }
}