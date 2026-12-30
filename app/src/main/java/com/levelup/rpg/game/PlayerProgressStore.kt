package com.levelup.rpg.game

import android.content.Context

class PlayerProgressStore(context: Context) {
    private val preferences = context.applicationContext
        .getSharedPreferences("level_up_player_data", Context.MODE_PRIVATE)

    fun loadProfile(): PlayerProfile {
        val gender = preferences.getString("gender", "Male") ?: "Male"
        val storedAvatar = preferences.getString("avatar_id", "") ?: ""
        val avatarId = AvatarCatalog.find(storedAvatar)
            ?.takeIf { it.gender == gender }
            ?.id ?: AvatarCatalog.defaultFor(gender).id

        return PlayerProfile(
            username = preferences.getString("username", "Player") ?: "Player",
            gender = gender,
            avatarId = avatarId,
            totalExp = preferences.getLong("total_exp", 0L),
            totalRankPoints = preferences.getLong("rank_points", 0L),
            bio = preferences.getString("bio", "") ?: "",
            createdAt = preferences.getLong("created_at", System.currentTimeMillis())
        )
    }

    fun saveProfile(profile: PlayerProfile): Boolean {
        if (!profile.isValid()) return false
        return preferences.edit()
            .putString("username", profile.username.trim())
            .putString("gender", profile.gender)
            .putString("avatar_id", profile.avatarId)
            .putLong("total_exp", profile.totalExp)
            .putLong("rank_points", profile.totalRankPoints)
            .putString("bio", profile.bio)
            .putLong("created_at", profile.createdAt)
            .commit()
    }

    fun updateUsername(username: String): Boolean {
        val clean = username.trim()
        if (clean.isBlank() || clean.length > 24) return false
        return preferences.edit().putString("username", clean).commit()
    }

    fun updateGender(gender: String): Boolean {
        if (gender !in listOf("Male", "Female")) return false
        val current = loadProfile()
        return saveProfile(current.copy(
            gender = gender,
            avatarId = AvatarCatalog.defaultFor(gender).id
        ))
    }

    fun updateAvatar(avatarId: String): Boolean {
        val current = loadProfile()
        val avatar = AvatarCatalog.find(avatarId) ?: return false
        if (avatar.gender != current.gender ||
            !AvatarCatalog.isUnlocked(avatar, current.level)
        ) return false
        return preferences.edit().putString("avatar_id", avatarId).commit()
    }

    fun updateBio(bio: String): Boolean {
        if (bio.length > 200) return false
        return preferences.edit().putString("bio", bio.trim()).commit()
    }

    fun clearProgress() {
        preferences.edit().clear().commit()
    }
}