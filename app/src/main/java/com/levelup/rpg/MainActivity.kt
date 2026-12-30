package com.levelup.rpg

import android.os.Bundle
import com.levelup.rpg.ui.DashboardScreen
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090B13)
private val SurfaceDark = Color(0xFF151927)
private val Purple = Color(0xFF9865FF)
private val Blue = Color(0xFF4B9CFF)
private val Gold = Color(0xFFFFC857)
private val Muted = Color(0xFF9BA4B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LevelUpApp()
        }
    }
}

@Composable
fun LevelUpApp() {
    var selectedTab by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Background,
            surface = SurfaceDark,
            primary = Purple,
            secondary = Blue
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF101421),
                    contentColor = Color.White
                ) {
                    val tabs = listOf(
                        Triple("Home", Icons.Default.Home, "Home"),
                        Triple("Missions", Icons.Default.Flag, "Missions"),
                        Triple("Quiz", Icons.Default.School, "Quiz"),
                        Triple("Ranking", Icons.Default.EmojiEvents, "Ranking"),
                        Triple("Profile", Icons.Default.Person, "Profile")
                    )

                    tabs.forEach { (label, icon, route) ->
                        NavigationBarItem(
                            selected = selectedTab == route,
                            onClick = { selectedTab = route },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Purple,
                                selectedTextColor = Color.White,
                                indicatorColor = Purple.copy(alpha = 0.18f),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                "Home" -> HomeScreen(Modifier.padding(padding))
                "Missions" -> SimpleScreen("MISSIONS", "Your missions will appear here.")
                "Quiz" -> SimpleScreen("QUIZ", "Knowledge and practice challenges.")
                "Ranking" -> SimpleScreen("RANKING", "Leaderboard will appear here.")
                "Profile" -> SimpleScreen("PROFILE", "Your player profile and evolution.")
            }
        }
    }
}

@Composable
private fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Background),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "LEVEL UP",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp
                    )
                    Text(
                        "YOUR REAL LIFE. YOUR RPG.",
                        color = Muted,
                        fontSize = 10.sp,
                        letterSpacing = 1.5.sp
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Muted
                    )
                }
            }
        }

        item {
            PlayerCard()
        }

        item {
            Text(
                "YOUR PROGRESS",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                letterSpacing = 1.sp
            )
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ProgressTile(
                    title = "MIND",
                    subtitle = "Quiz & Knowledge",
                    value = "0 EXP",
                    accent = Blue,
                    modifier = Modifier.weight(1f)
                )
                ProgressTile(
                    title = "BODY",
                    subtitle = "Fitness & Training",
                    value = "0 EXP",
                    accent = Purple,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Text(
                "ADVENTURE MENU",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                letterSpacing = 1.sp
            )
        }

        item {
            FeatureCard(
                title = "MISSIONS",
                subtitle = "Complete real-life objectives",
                icon = Icons.Default.Flag,
                accent = Purple
            )
        }

        item {
            FeatureCard(
                title = "KNOWLEDGE & QUIZ",
                subtitle = "Train your mind and expand your knowledge",
                icon = Icons.Default.School,
                accent = Blue
            )
        }

        item {
            FeatureCard(
                title = "FITNESS",
                subtitle = "Home training • Muscle groups • Progress",
                icon = Icons.Default.FitnessCenter,
                accent = Color(0xFF39C6A5)
            )
        }

        item {
            FeatureCard(
                title = "ACHIEVEMENTS",
                subtitle = "Collect trophies through verified progress",
                icon = Icons.Default.EmojiEvents,
                accent = Gold
            )
        }

        item {
            Text(
                "Build your mind. Strengthen your skills. Level up.",
                color = Muted,
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            )
        }
    }
}

@Composable
private fun PlayerCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    listOf(
                        Color(0xFF282047),
                        Color(0xFF171D35),
                        Color(0xFF111827)
                    )
                ),
                shape = RoundedCornerShape(22.dp)
            )
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        Purple.copy(alpha = 0.2f),
                        RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Shield,
                    contentDescription = "Player avatar",
                    tint = Purple,
                    modifier = Modifier.size(38.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "PLAYER",
                    color = Muted,
                    fontSize = 10.sp,
                    letterSpacing = 2.sp
                )
                Text(
                    "New Adventurer",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp
                )
                Text(
                    "BRONZE I  •  LEVEL 0",
                    color = Gold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        HorizontalDivider(color = Color.White.copy(alpha = 0.12f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("TOTAL EXP", color = Muted, fontSize = 10.sp)
                Text("0", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("NEXT LEVEL", color = Muted, fontSize = 10.sp)
                Text("100 EXP", color = Gold, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }

        LinearProgressIndicator(
            progress = { 0f },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp),
            color = Purple,
            trackColor = Color.White.copy(alpha = 0.12f)
        )

        Text(
            "0 / 100 EXP  •  100 EXP remaining",
            color = Muted,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun ProgressTile(
    title: String,
    subtitle: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(SurfaceDark, RoundedCornerShape(18.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Text(title, color = accent, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Muted, fontSize = 10.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
    }
}

@Composable
private fun FeatureCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceDark, RoundedCornerShape(18.dp))
            .clickable { }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(accent.copy(alpha = 0.14f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = accent)
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }

        Icon(
            Icons.Default.ChevronRight,
            contentDescription = "Open",
            tint = Muted
        )
    }
}

@Composable
private fun SimpleScreen(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted)
    }
}