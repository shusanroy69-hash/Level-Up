package com.levelup.rpg.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.levelup.rpg.game.Mission
import com.levelup.rpg.game.MissionCatalog
import com.levelup.rpg.game.MissionStore
import com.levelup.rpg.game.PlayerProgressManager
import androidx.compose.ui.platform.LocalContext

private val MissionBg = Color(0xFF090B14)
private val MissionCard = Color(0xFF171A2A)
private val MissionGold = Color(0xFFFFC857)
private val MissionText = Color(0xFFF4F2FF)
private val MissionMuted = Color(0xFFA5A8BD)

@Composable
fun MissionsScreen() {
    val context = LocalContext.current
    val progressManager = remember { PlayerProgressManager(context) }
    val missionStore = remember { MissionStore(context) }
    var claimed by remember { mutableStateOf(missionStore.claimedIds()) }
    var player by remember { mutableStateOf(progressManager.getPlayer()) }
    var status by remember { mutableStateOf("") }

    val remaining = MissionCatalog.all.count { it.id !in claimed }

    Surface(modifier = Modifier.fillMaxSize(), color = MissionBg) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                start = 16.dp, end = 16.dp, top = 18.dp, bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    Text("MISSION BOARD", color = MissionGold, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Small actions. Real progress.", color = MissionText,
                        fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                    Text("$remaining available · ${claimed.size} claimed",
                        color = MissionMuted, fontSize = 12.sp)
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    MissionSummary("LEVEL", player.level.toString(), Modifier.weight(1f))
                    MissionSummary("TOTAL EXP", player.totalExp.toString(), Modifier.weight(1f))
                }
            }
            item {
                Text(
                    "Complete an activity, then tap the claim button. This is a self-confirmation system; it does not independently verify real-world activity.",
                    color = MissionMuted, fontSize = 11.sp
                )
            }
            items(MissionCatalog.all, key = { it.id }) { mission ->
                MissionCard(
                    mission = mission,
                    isClaimed = mission.id in claimed,
                    onClaim = {
                        val saved = missionStore.claim(mission.id)
                        if (saved) {
                            player = progressManager.awardVerifiedExp(
                                amount = mission.rewardExp,
                                verified = true
                            )
                            claimed = missionStore.claimedIds()
                            status = "+${mission.rewardExp} EXP · ${mission.title}"
                        } else {
                            status = "This mission reward has already been claimed."
                            claimed = missionStore.claimedIds()
                        }
                    }
                )
            }
            item {
                if (status.isNotBlank()) {
                    Text(status, color = MissionGold, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(6.dp))
                Text("Rewards are stored locally on this device for now.",
                    color = MissionMuted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun MissionCard(mission: Mission, isClaimed: Boolean, onClaim: () -> Unit) {
    Card(
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = MissionCard)
    ) {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Row {
                Column(modifier = Modifier.weight(1f)) {
                    Text(mission.category.uppercase(), color = MissionGold,
                        fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text(mission.title, color = MissionText, fontSize = 16.sp,
                        fontWeight = FontWeight.Bold)
                }
                Text("+${mission.rewardExp} EXP", color = MissionGold,
                    fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(Modifier.height(7.dp))
            Text(mission.description, color = MissionMuted, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(mission.durationLabel, color = MissionMuted, fontSize = 10.sp)
                if (isClaimed) {
                    Text("REWARD CLAIMED", color = Color(0xFF83D9A5),
                        fontSize = 10.sp, fontWeight = FontWeight.Bold)
                } else {
                    Button(onClick = onClaim) { Text("Mark complete & claim") }
                }
            }
        }
    }
}

@Composable
private fun MissionSummary(label: String, value: String, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MissionCard)) {
        Column(Modifier.padding(12.dp)) {
            Text(label, color = MissionMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Text(value, color = MissionText, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}