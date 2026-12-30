package com.levelup.rpg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import com.levelup.rpg.game.PlayerProgressManager
import com.levelup.rpg.ui.DashboardScreen
import com.levelup.rpg.ui.MissionsScreen
import com.levelup.rpg.ui.ProfileScreen

private val BackgroundColor = Color(0xFF090B14)
private val PurpleAccent = Color(0xFF9B72FF)
private val GoldAccent = Color(0xFFFFC857)
private val SecondaryText = Color(0xFFA5A8BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LevelUpTheme { LevelUpApp() }
        }
    }
}

@Composable
fun LevelUpTheme(content: @Composable () -> Unit) {
    val colors = darkColorScheme(
        primary = PurpleAccent,
        secondary = GoldAccent,
        background = BackgroundColor,
        surface = Color(0xFF171A2A),
        onPrimary = Color.White,
        onSecondary = Color.Black,
        onBackground = Color.White,
        onSurface = Color.White
    )
    MaterialTheme(colorScheme = colors, content = content)
}

private data class NavigationItem(val title: String, val icon: ImageVector)

@Composable
fun LevelUpApp() {
    val navigationItems = listOf(
        NavigationItem("Home", Icons.Default.Home),
        NavigationItem("Missions", Icons.Default.MilitaryTech),
        NavigationItem("Quiz", Icons.Default.MenuBook),
        NavigationItem("Ranking", Icons.Default.EmojiEvents),
        NavigationItem("Profile", Icons.Default.Person)
    )
    var selectedTab by rememberSaveable { mutableStateOf("Home") }
    val context = LocalContext.current
    val manager = remember { PlayerProgressManager(context) }
    var player by remember { mutableStateOf(manager.getPlayer()) }

    Surface(modifier = Modifier.fillMaxSize(), color = BackgroundColor) {
        Scaffold(
            containerColor = BackgroundColor,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF111322), contentColor = Color.White) {
                    navigationItems.forEach { item ->
                        NavigationBarItem(
                            selected = selectedTab == item.title,
                            onClick = { selectedTab = item.title },
                            icon = {
                                androidx.compose.material3.Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title
                                )
                            },
                            label = { Text(item.title, fontSize = 10.sp) },
                            alwaysShowLabel = true
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding)
                    .background(BackgroundColor)
            ) {
                when (selectedTab) {
                    "Home" -> DashboardScreen(
                        onOpenMissions = { selectedTab = "Missions" },
                        onOpenQuiz = { selectedTab = "Quiz" },
                        onOpenFitness = { selectedTab = "Missions" },
                        onOpenAchievements = { selectedTab = "Profile" },
                        onOpenRanking = { selectedTab = "Ranking" },
                        onOpenProfile = { selectedTab = "Profile" }
                    )
                    "Missions" -> MissionsScreen()
                    "Quiz" -> PlaceholderScreen(
                        "KNOWLEDGE & QUIZ",
                        "Train your mind through quizzes and learning."
                    )
                    "Ranking" -> PlaceholderScreen(
                        "RANKING",
                        "Your competitive ranking will appear here."
                    )
                    "Profile" -> {
                        ProfileScreen(
                            player = player,
                            onUsernameChange = manager::updateUsername,
                            onGenderChange = manager::updateGender,
                            onAvatarChange = manager::updateAvatar,
                            onBioChange = manager::updateBio,
                            onRefresh = { player = manager.getPlayer() }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize().background(BackgroundColor).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, color = GoldAccent, fontSize = 13.sp,
            fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Text("Coming Soon", color = Color.White, fontSize = 27.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(top = 14.dp))
        Text(description, color = SecondaryText, fontSize = 13.sp,
            modifier = Modifier.padding(top = 10.dp))
    }
}