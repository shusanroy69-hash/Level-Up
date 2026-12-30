
package com.levelup.rpg.game

import android.content.Context

class PlayerProgressStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences("level_up_player_data", Context.MODE_PRIVATE)

    fun loadProfile(): PlayerProfile {
        return PlayerProfile(
            username = preferences.getString("username", "Player") ?: "Player",
            gender = preferences.getString("gender", "Male") ?: "Male",
            avatarId = preferences.getString("avatar_id", "avatar_001")
                ?: "avatar_001",
            totalExp = preferences.getLong("total_exp", 0L),
            totalRankPoints = preferences.getLong("rank_points", 0L),
            bio = preferences.getString("bio", "") ?: "",
            createdAt = preferences.getLong(
                "created_at",
                System.currentTimeMillis()
            )
        )
    }

    fun saveProfile(profile: PlayerProfile): Boolean {
        if (!profile.isValid()) return false

        return preferences.edit()
            .putString("username", profile.username)
            .putString("gender", profile.gender)
            .putString("avatar_id", profile.avatarId)
            .putLong("total_exp", profile.totalExp)
            .putLong("rank_points", profile.totalRankPoints)
            .putString("bio", profile.bio)
            .putLong("created_at", profile.createdAt)
            .commit()
    }

    fun updateUsername(username: String): Boolean {
        if (username.isBlank() || username.length > 24) return false

        return preferences.edit()
            .putString("username", username.trim())
            .commit()
    }

    fun updateGender(gender: String): Boolean {
        if (gender !in listOf("Male", "Female")) return false

        return preferences.edit()
            .putString("gender", gender)
            .commit()
    }

    fun updateAvatar(avatarId: String): Boolean {
        if (avatarId.isBlank()) return false

        return preferences.edit()
            .putString("avatar_id", avatarId)
            .commit()
    }

    fun updateBio(bio: String): Boolean {
        if (bio.length > 200) return false

        return preferences.edit()
            .putString("bio", bio)
            .commit()
    }

    fun clearProgress() {
        preferences.edit().clear().commit()
    }
}
