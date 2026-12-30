
package com.levelup.rpg.game

data class PlayerProfile(
    val username: String = "Player",
    val gender: String = "Male",
    val avatarId: String = "avatar_001",
    val totalExp: Long = 0L,
    val totalRankPoints: Long = 0L,
    val bio: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    val levelSnapshot: LevelSystem.LevelSnapshot
        get() = LevelSystem.calculate(totalExp)

    val level: Int
        get() = levelSnapshot.level

    val currentLevelExp: Long
        get() = levelSnapshot.currentLevelExp

    val nextLevelExp: Long
        get() = levelSnapshot.requiredExp

    val remainingExp: Long
        get() = levelSnapshot.remainingExp

    val progressPercent: Int
        get() = levelSnapshot.progressPercent

    fun isValid(): Boolean {
        return username.isNotBlank() &&
            username.length <= 24 &&
            gender in listOf("Male", "Female") &&
            bio.length <= 200 &&
            totalExp >= 0L &&
            totalRankPoints >= 0L
    }
}
