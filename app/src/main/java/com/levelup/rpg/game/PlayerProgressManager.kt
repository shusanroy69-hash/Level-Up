package com.levelup.rpg.game

import android.content.Context

class PlayerProgressManager(context: Context) {
    private val store = PlayerProgressStore(context)

    fun getPlayer(): PlayerProfile = store.loadProfile()

    fun createPlayer(username: String, gender: String): Boolean {
        if (gender !in listOf("Male", "Female")) return false
        val current = store.loadProfile()
        return store.saveProfile(
            current.copy(
                username = username.trim(),
                gender = gender,
                avatarId = AvatarCatalog.defaultFor(gender).id
            )
        )
    }

    fun awardVerifiedExp(amount: Long, verified: Boolean): PlayerProfile {
        if (!verified || amount <= 0L) return getPlayer()
        val current = getPlayer()
        val updated = current.copy(
            totalExp = LevelSystem.addExp(current.totalExp, amount)
        )
        store.saveProfile(updated)
        return getPlayer()
    }

    fun awardVerifiedRankPoints(amount: Long, verified: Boolean): PlayerProfile {
        if (!verified || amount <= 0L) return getPlayer()
        val current = getPlayer()
        val safeAmount = amount.coerceAtLeast(0L)
        val updatedPoints = if (Long.MAX_VALUE - current.totalRankPoints < safeAmount) {
            Long.MAX_VALUE
        } else {
            current.totalRankPoints + safeAmount
        }
        store.saveProfile(current.copy(totalRankPoints = updatedPoints))
        return getPlayer()
    }

    fun updateUsername(username: String): Boolean = store.updateUsername(username)

    fun updateGender(gender: String): Boolean {
        if (gender !in listOf("Male", "Female")) return false
        val current = getPlayer()
        val currentAvatar = AvatarCatalog.find(current.avatarId)
        val nextAvatar = if (currentAvatar?.gender == gender) {
            current.avatarId
        } else {
            AvatarCatalog.defaultFor(gender).id
        }
        return store.saveProfile(current.copy(gender = gender, avatarId = nextAvatar))
    }

    fun updateAvatar(avatarId: String): Boolean {
        val current = getPlayer()
        val avatar = AvatarCatalog.find(avatarId) ?: return false
        if (avatar.gender != current.gender) return false
        if (!AvatarCatalog.isUnlocked(avatar, current.level)) return false
        return store.updateAvatar(avatarId)
    }

    fun updateBio(bio: String): Boolean = store.updateBio(bio)
}