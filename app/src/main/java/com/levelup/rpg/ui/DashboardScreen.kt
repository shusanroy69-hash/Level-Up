
package com.levelup.rpg.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.levelup.rpg.game.PlayerProgressManager

private val BackgroundDark = Color(0xFF090B14)
private val CardDark = Color(0xFF171A2A)
private val PurpleAccent = Color(0xFF9B72FF)
private val BlueAccent = Color(0xFF579BFF)
private val GoldAccent = Color(0xFFFFC857)
private val TextPrimary = Color(0xFFF4F2FF)
private val TextSecondary = Color(0xFFA5A8BD)

@Composable
fun DashboardScreen(
    onOpenMissions: () -> Unit = {},
    onOpenQuiz: () -> Unit = {},
    onOpenFitness: () -> Unit = {},
    onOpenAchievements: () -> Unit = {},
    onOpenRanking: () -> Unit = {},
    onOpenProfile: () -> Unit = {}
) {
    val context = LocalContext.current

    val manager = remember {
        PlayerProgressManager(context)
    }

    var player by remember {
        mutableStateOf(manager.getPlayer())
    }

    val snapshot = player.levelSnapshot

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundDark
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF17142B),
                            BackgroundDark,
                            Color(0xFF090B14)
                        )
                    )
                )
                .padding(horizontal = 18.dp)
                .padding(top = 18.dp, bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "LEVEL UP",
                        color = GoldAccent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )

                    Text(
                        text = "Your Journey",
                        color = TextPrimary,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                OutlinedButton(onClick = {
                    player = manager.getPlayer()
                }) {
                    Text("Refresh")
                }
            }

            Spacer(Modifier.height(20.dp))

            PlayerOverviewCard(
                username = player.username,
                level = snapshot.level,
                totalExp = player.totalExp,
                currentExp = snapshot.currentLevelExp,
                requiredExp = snapshot.requiredExp,
                remainingExp = snapshot.remainingExp,
                progress = snapshot.progressPercent
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "YOUR PROGRESS",
                color = TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    title = "LEVEL",
                    value = snapshot.level.toString(),
                    subtitle = "Current level",
                    modifier = Modifier.weight(1f),
                    accent = PurpleAccent
                )

                StatCard(
                    title = "TOTAL EXP",
                    value = player.totalExp.toString(),
                    subtitle = "Lifetime EXP",
                    modifier = Modifier.weight(1f),
                    accent = GoldAccent
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    title = "RANK POINTS",
                    value = player.totalRankPoints.toString(),
                    subtitle = "Total RP",
                    modifier = Modifier.weight(1f),
                    accent = BlueAccent
                )

                StatCard(
                    title = "NEXT LEVEL",
                    value = snapshot.remainingExp.toString(),
                    subtitle = "EXP remaining",
                    modifier = Modifier.weight(1f),
                    accent = PurpleAccent
                )
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "YOUR ACTIVITIES",
                color = TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(10.dp))

            DashboardActionCard(
                title = "MISSIONS",
                description = "Complete challenges and earn rewards",
                icon = {
                    androidx.compose.material3.Icon(
                        Icons.Default.MilitaryTech,
                        contentDescription = null,
                        tint = GoldAccent
                    )
                },
                onClick = onOpenMissions
            )

            DashboardActionCard(
                title = "KNOWLEDGE & QUIZ",
                description = "Train your mind and improve your skills",
                icon = {
                    androidx.compose.material3.Icon(
                        Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = BlueAccent
                    )
                },
                onClick = onOpenQuiz
            )

            DashboardActionCard(
                title = "FITNESS",
                description = "Build strength and improve fitness safely",
                icon = {
                    androidx.compose.material3.Icon(
                        Icons.Default.FitnessCenter,
                        contentDescription = null,
                        tint = PurpleAccent
                    )
                },
                onClick = onOpenFitness
            )

            DashboardActionCard(
                title = "ACHIEVEMENTS",
                description = "View your unlocked achievements",
                icon = {
                    androidx.compose.material3.Icon(
                        Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = GoldAccent
                    )
                },
                onClick = onOpenAchievements
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = onOpenRanking
                ) {
                    Text("Ranking")
                }

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = onOpenProfile
                ) {
                    Text("Profile")
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Keep learning. Keep progressing.",
                color = TextSecondary,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun PlayerOverviewCard(
    username: String,
    level: Int,
    totalExp: Long,
    currentExp: Long,
    requiredExp: Long,
    remainingExp: Long,
    progress: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardDark
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "PLAYER",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )

                    Text(
                        text = username,
                        color = TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    PurpleAccent,
                                    BlueAccent
                                )
                            ),
                            RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = level.toString(),
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "LEVEL $level",
                    color = GoldAccent,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "$progress%",
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(9.dp))

            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp),
                color = PurpleAccent,
                trackColor = Color(0xFF303247)
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "$currentExp / $requiredExp EXP",
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "$remainingExp EXP remaining for next level",
                color = TextSecondary,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Lifetime EXP: $totalExp",
                color = GoldAccent,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    accent: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardDark
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Text(
                text = title,
                color = accent,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = value,
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = subtitle,
                color = TextSecondary,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
private fun DashboardActionCard(
    title: String,
    description: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardDark
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.size(30.dp),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }

            Column {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = description,
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
        }
    }
}
