package com.levelup.rpg.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.levelup.rpg.game.AvatarCatalog
import com.levelup.rpg.game.AvatarPreset
import com.levelup.rpg.game.PlayerProfile

private val ProfileBg = Color(0xFF090B14)
private val ProfileCard = Color(0xFF171A2A)
private val ProfileText = Color(0xFFF4F2FF)
private val ProfileMuted = Color(0xFFA5A8BD)
private val ProfileGold = Color(0xFFFFC857)

@Composable
fun ProfileScreen(
    player: PlayerProfile,
    onUsernameChange: (String) -> Boolean,
    onGenderChange: (String) -> Boolean,
    onAvatarChange: (String) -> Boolean,
    onBioChange: (String) -> Boolean,
    onRefresh: () -> Unit
) {
    var showEditName by remember { mutableStateOf(false) }
    var showEditBio by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val evolutionStage = AvatarCatalog.evolutionStage(player.level)
    val evolutionName = AvatarCatalog.evolutionName(player.level)
    val selectedAvatar = AvatarCatalog.find(player.avatarId)
        ?: AvatarCatalog.defaultFor(player.gender)

    Surface(modifier = Modifier.fillMaxSize(), color = ProfileBg) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                start = 16.dp, end = 16.dp, top = 18.dp, bottom = 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text("PLAYER PROFILE", color = ProfileGold, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("Your identity. Your progress.", color = ProfileText,
                        fontSize = 23.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = ProfileCard)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AvatarPortrait(selectedAvatar, evolutionStage, 112)
                        Spacer(Modifier.height(12.dp))
                        Text(player.username, color = ProfileText, fontSize = 23.sp,
                            fontWeight = FontWeight.ExtraBold)
                        Text("${player.gender} • Level ${player.level}",
                            color = ProfileMuted, fontSize = 12.sp)
                        Spacer(Modifier.height(10.dp))
                        Text("EVOLUTION STAGE $evolutionStage · $evolutionName",
                            color = ProfileGold, fontSize = 11.sp,
                            fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(14.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { showEditName = true }) {
                                Icon(Icons.Default.Edit, null, modifier = Modifier.size(15.dp))
                                Text(" Edit name")
                            }
                            OutlinedButton(onClick = { showEditBio = true }) {
                                Text("Edit bio")
                            }
                        }
                    }
                }
            }

            item {
                Text("PLAYER STATS", color = ProfileGold, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    ProfileStat("LEVEL", player.level.toString(), Modifier.weight(1f))
                    ProfileStat("TOTAL EXP", player.totalExp.toString(), Modifier.weight(1f))
                    ProfileStat("RP", player.totalRankPoints.toString(), Modifier.weight(1f))
                }
            }

            item {
                Text("AVATAR COLLECTION", color = ProfileGold, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("Choose an unlocked avatar for your selected player category.",
                    color = ProfileMuted, fontSize = 11.sp)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GenderChoice("Male", player.gender == "Male") {
                        if (onGenderChange("Male")) {
                            message = "Male avatar collection selected."
                            onRefresh()
                        }
                    }
                    GenderChoice("Female", player.gender == "Female") {
                        if (onGenderChange("Female")) {
                            message = "Female avatar collection selected."
                            onRefresh()
                        }
                    }
                }
            }

            items(AvatarCatalog.allForGender(player.gender), key = { it.id }) { avatar ->
                val unlocked = AvatarCatalog.isUnlocked(avatar, player.level)
                val selected = avatar.id == player.avatarId
                AvatarChoiceCard(
                    avatar = avatar,
                    unlocked = unlocked,
                    selected = selected,
                    onClick = {
                        if (unlocked && onAvatarChange(avatar.id)) {
                            message = "${avatar.name} selected."
                            onRefresh()
                        }
                    }
                )
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = ProfileCard),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(Modifier.padding(15.dp)) {
                        Text("BIO", color = ProfileGold, fontWeight = FontWeight.Bold,
                            fontSize = 11.sp)
                        Text(player.bio.ifBlank { "No bio added yet." },
                            color = ProfileText, fontSize = 13.sp)
                        Text("Maximum 200 characters.", color = ProfileMuted, fontSize = 10.sp)
                    }
                }
            }

            item {
                if (message.isNotBlank()) {
                    Text(message, color = ProfileGold, fontSize = 12.sp)
                }
            }
        }
    }

    if (showEditName) {
        EditProfileDialog(
            title = "Edit username",
            initialValue = player.username,
            maxLength = 24,
            onDismiss = { showEditName = false },
            onSave = { value ->
                val ok = onUsernameChange(value)
                message = if (ok) "Username updated." else "Enter 1–24 characters."
                if (ok) onRefresh()
                showEditName = false
            }
        )
    }

    if (showEditBio) {
        EditProfileDialog(
            title = "Edit bio",
            initialValue = player.bio,
            maxLength = 200,
            onDismiss = { showEditBio = false },
            onSave = { value ->
                val ok = onBioChange(value)
                message = if (ok) "Bio updated." else "Bio is too long."
                if (ok) onRefresh()
                showEditBio = false
            }
        )
    }
}

@Composable
private fun AvatarPortrait(avatar: AvatarPreset, stage: Int, size: Int) {
    val first = Color(avatar.accentHex)
    val second = Color(avatar.secondaryHex)
    Box(
        modifier = Modifier.size(size.dp)
            .border((2 + stage / 2).dp, ProfileGold.copy(alpha = 0.75f), CircleShape)
            .padding(5.dp)
            .background(Brush.linearGradient(listOf(first, second)), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Person, contentDescription = null,
                tint = Color.White, modifier = Modifier.size((size * 0.48f).dp))
            Text(avatar.symbol, color = Color.White, fontSize = 17.sp,
                fontWeight = FontWeight.Black)
        }
    }
}

@Composable
private fun AvatarChoiceCard(
    avatar: AvatarPreset,
    unlocked: Boolean,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(enabled = unlocked, onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFF292342) else ProfileCard
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AvatarPortrait(avatar, 1, 54)
            Column(modifier = Modifier.weight(1f)) {
                Text(avatar.name, color = ProfileText, fontWeight = FontWeight.Bold)
                Text(
                    if (unlocked) "Unlocked" else "Unlocks at Level ${avatar.minLevel}",
                    color = if (unlocked) Color(0xFF83D9A5) else ProfileMuted,
                    fontSize = 11.sp
                )
            }
            Text(
                text = when {
                    selected -> "SELECTED"
                    unlocked -> "SELECT"
                    else -> "LOCKED"
                },
                color = if (selected) ProfileGold else ProfileMuted,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ProfileStat(label: String, value: String, modifier: Modifier) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = ProfileCard),
        shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(11.dp)) {
            Text(label, color = ProfileMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Text(value, color = ProfileText, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun GenderChoice(label: String, selected: Boolean, onClick: () -> Unit) {
    val bg = if (selected) Color(0xFF352957) else ProfileCard
    Box(
        modifier = Modifier.background(bg, RoundedCornerShape(12.dp))
            .border(1.dp, if (selected) ProfileGold else Color(0xFF34364A),
                RoundedCornerShape(12.dp))
            .clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 10.dp)
    ) {
        Text(label, color = ProfileText, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditProfileDialog(
    title: String,
    initialValue: String,
    maxLength: Int,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit
) {
    var value by remember { mutableStateOf(initialValue) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value = value,
                onValueChange = { if (it.length <= maxLength) value = it },
                singleLine = title == "Edit username",
                label = { Text(if (title == "Edit bio") "Bio" else "Username") }
            )
        },
        confirmButton = { Button(onClick = { onSave(value.trim()) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}