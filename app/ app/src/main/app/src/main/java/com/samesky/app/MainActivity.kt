
package com.samesky.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SkyBlue = Color(0xFF87CEFA)
private val Navy = Color(0xFF17253D)
private val SoftBlue = Color(0xFFEAF6FF)
private val GrayText = Color(0xFF8290A3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SameSkyApp()
            }
        }
    }
}

data class ChatItem(
    val name: String,
    val message: String,
    val time: String,
    val unread: Int,
    val symbol: String,
    val group: Boolean = false
)

@Composable
fun SameSkyApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var selectedChat by remember { mutableStateOf<String?>(null) }

    val chats = listOf(
        ChatItem("시온", "今日もお疲れさま！", "오후 6:30", 0, "S"),
        ChatItem("리쿠", "ねえ、何してる？", "오후 5:42", 2, "R"),
        ChatItem("유우시", "今日は楽しかったね", "오후 4:15", 0, "Y"),
        ChatItem("재희", "ご飯食べた？", "오후 2:20", 1, "J"),
        ChatItem("료", "これ見て！", "오전 11:30", 0, "R"),
        ChatItem("사쿠야", "おはよう！！", "오전 9:10", 0, "S"),
        ChatItem("WISH 단체방", "みんなで話そう！", "어제", 3, "W", true)
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        if (selectedChat != null) {
            SimpleChatRoom(
                name = selectedChat!!,
                onBack = { selectedChat = null }
            )
        } else {
            Scaffold(
                containerColor = Color.White,
                bottomBar = {
                    NavigationBar(
                        containerColor = Color.White
                    ) {
                        val tabs = listOf(
                            Triple("채팅", Icons.Default.Chat, 0),
                            Triple("멤버", Icons.Default.People, 1),
                            Triple("학습", Icons.Default.MenuBook, 2),
                            Triple("마이", Icons.Default.Person, 3)
                        )

                        tabs.forEach { (label, icon, index) ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = {
                                    Icon(icon, contentDescription = label)
                                },
                                label = { Text(label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Navy,
                                    selectedTextColor = Navy,
                                    indicatorColor = SoftBlue,
                                    unselectedIconColor = GrayText
                                )
                            )
                        }
                    }
                }
            ) { padding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 22.dp, vertical = 18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "Same Sky",
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold,
                                color = Navy
                            )
                            Text(
                                "同じ空の下で。",
                                fontSize = 12.sp,
                                color = GrayText
                            )
                        }

                        IconButton(onClick = {}) {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "검색",
                                tint = Navy
                            )
                        }
                    }

                    when (selectedTab) {
                        0 -> {
                            Text(
                                "채팅",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = Navy,
                                modifier = Modifier.padding(
                                    start = 22.dp,
                                    top = 8.dp,
                                    bottom = 12.dp
                                )
                            )

                            LazyColumn {
                                items(chats) { chat ->
                                    ChatRow(
                                        chat = chat,
                                        onClick = {
                                            selectedChat = chat.name
                                        }
                                    )
                                }
                            }
                        }

                        1 -> SimplePage(
                            title = "멤버",
                            description = "여섯 명의 멤버와 만나 보세요.",
                            items = listOf(
                                "시온 · 초급",
                                "재희 · 초급",
                                "료 · 중급",
                                "사쿠야 · 중급",
                                "유우시 · 중고급",
                                "리쿠 · 중고급"
                            ),
                            onItemClick = { selectedChat = it.substringBefore(" ·") }
                        )

                        2 -> SimplePage(
                            title = "학습",
                            description = "대화 속에서 배운 일본어를 모아 봐요.",
                            items = listOf(
                                "저장한 문장",
                                "단어장",
                                "문법과 표현",
                                "문장 응용 연습",
                                "복습하기"
                            )
                        )

                        3 -> SimplePage(
                            title = "마이",
                            description = "Same Sky 설정",
                            items = listOf(
                                "내 프로필",
                                "후리가나 설정",
                                "음성 설정",
                                "알림 설정",
                                "대화 기억 설정"
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChatRow(
    chat: ChatItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(SoftBlue),
            contentAlignment = Alignment.Center
        ) {
            Text(
                chat.symbol,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = Navy
            )
        }

        Spacer(Modifier.width(13.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                chat.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Navy
            )

            Spacer(Modifier.height(5.dp))

            Text(
                chat.message,
                fontSize = 13.sp,
                color = GrayText,
                maxLines = 1
            )
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                chat.time,
                fontSize = 11.sp,
                color = GrayText
            )

            Spacer(Modifier.height(7.dp))

            if (chat.unread > 0) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(SkyBlue)
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        chat.unread.toString(),
                        fontSize = 10.sp,
                        color = Navy,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    HorizontalDivider(
        modifier = Modifier.padding(start = 87.dp),
        color = Color(0xFFF0F3F7)
    )
}

@Composable
fun SimplePage(
    title: String,
    description: String,
    items: List<String>,
    onItemClick: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp)
    ) {
        Text(
            title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(Modifier.height(8.dp))

        Text(
            description,
            fontSize = 13.sp,
            color = GrayText
        )

        Spacer(Modifier.height(20.dp))

        items.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 7.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SoftBlue)
                    .clickable { onItemClick(item) }
                    .padding(17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    item,
                    modifier = Modifier.weight(1f),
                    color = Navy,
                    fontSize = 15.sp
                )

                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = GrayText
                )
            }
        }
    }
}

@Composable
fun SimpleChatRoom(
    name: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "뒤로",
                    tint = Navy
                )
            }

            Text(
                name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Navy
            )
        }

        HorizontalDivider(color = SoftBlue)

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "이제 $name 와의 대화를 준비할게요 ☁️",
                color = GrayText,
                fontSize = 14.sp
            )
        }

        HorizontalDivider(color = SoftBlue)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "추가",
                    tint = SkyBlue
                )
            }

            Text(
                "메시지를 입력하세요",
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(22.dp))
                    .background(SoftBlue)
                    .padding(13.dp),
                color = GrayText,
                fontSize = 13.sp
            )

            IconButton(onClick = {}) {
                Icon(
                    Icons.Default.Send,
                    contentDescription = "보내기",
                    tint = SkyBlue
                )
            }
        }
    }
}
