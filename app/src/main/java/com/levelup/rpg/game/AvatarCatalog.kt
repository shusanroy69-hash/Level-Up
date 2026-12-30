package com.levelup.rpg.game

data class AvatarPreset(
    val id: String,
    val name: String,
    val gender: String,
    val minLevel: Int,
    val symbol: String,
    val accentHex: Long,
    val secondaryHex: Long
)

object AvatarCatalog {
    private val presets = listOf(
        AvatarPreset("male_001", "Rookie", "Male", 0, "✦", 0xFF6C63FF, 0xFF3A8DFF),
        AvatarPreset("male_002", "Shadow", "Male", 5, "◆", 0xFF5A67D8, 0xFF202B55),
        AvatarPreset("male_003", "Phantom", "Male", 10, "✧", 0xFF8B5CF6, 0xFF3B1E75),
        AvatarPreset("male_004", "Vanguard", "Male", 20, "⬟", 0xFF299DCE, 0xFF153C69),
        AvatarPreset("male_005", "Warden", "Male", 30, "✹", 0xFFD39A36, 0xFF70431C),
        AvatarPreset("male_006", "Eclipse", "Male", 40, "◈", 0xFFE06C9F, 0xFF51245E),

        AvatarPreset("female_001", "Rookie", "Female", 0, "✦", 0xFFB45CFF, 0xFF5936B8),
        AvatarPreset("female_002", "Mystic", "Female", 5, "◇", 0xFF7B61D1, 0xFF34306D),
        AvatarPreset("female_003", "Phantom", "Female", 10, "✧", 0xFFDA6BAA, 0xFF6A245A),
        AvatarPreset("female_004", "Sentinel", "Female", 20, "⬟", 0xFF3C9FCB, 0xFF1D426D),
        AvatarPreset("female_005", "Oracle", "Female", 30, "✹", 0xFFD5A34A, 0xFF67451E),
        AvatarPreset("female_006", "Eclipse", "Female", 40, "◈", 0xFF9B79F2, 0xFF38246E)
    )

    fun allForGender(gender: String): List<AvatarPreset> =
        presets.filter { it.gender == gender }

    fun find(id: String): AvatarPreset? = presets.firstOrNull { it.id == id }

    fun defaultFor(gender: String): AvatarPreset =
        allForGender(gender).first()

    fun isUnlocked(avatar: AvatarPreset, level: Int): Boolean =
        level >= avatar.minLevel

    fun evolutionStage(level: Int): Int =
        ((level.coerceAtLeast(0) / 10) + 1).coerceAtMost(6)

    fun evolutionName(level: Int): String = when (evolutionStage(level)) {
        1 -> "Awakening"
        2 -> "Rising"
        3 -> "Ascendant"
        4 -> "Elite"
        5 -> "Legend"
        else -> "Eternal"
    }
}