
package com.levelup.rpg.game

import android.content.Context

class PlayerProgressManager(context: Context) {

    private val store = PlayerProgressStore(context)

    fun getPlayer(): PlayerProfile {
        return store.loadProfile()
    }

    fun createPlayer(
        username: String,
        gender: String
    ): Boolean {
        val current = store.loadProfile()

        val profile = current.copy(
            username = username.trim(),
            gender = gender
        )

        return store.saveProfile(profile)
    }

    /**
     * Adds EXP only when the caller confirms that
     * the reward has been verified.
     *
     * This is local progress logic, not server-side
     * anti-cheat verification.
     */
    fun awardVerifiedExp(
        amount: Long,
        verified: Boolean
    ): PlayerProfile {
        if (!verified || amount <= 0L) {
            return getPlayer()
        }

        val current = getPlayer()

        val updated = current.copy(
            totalExp = LevelSystem.addExp(
                current.totalExp,
                amount
            )
        )

        store.saveProfile(updated)
        return getPlayer()
    }

    fun awardVerifiedRankPoints(
        amount: Long,
        verified: Boolean
    ): PlayerProfile {
        if (!verified || amount <= 0L) {
            return getPlayer()
        }

        val current = getPlayer()

        val safeAmount = amount.coerceAtLeast(0L)

        val updatedPoints =
            if (Long.MAX_VALUE - current.totalRankPoints < safeAmount) {
                Long.MAX_VALUE
            } else {
                current.totalRankPoints + safeAmount
            }

        store.saveProfile(
            current.copy(totalRankPoints = updatedPoints)
        )

        return getPlayer()
    }

    fun updateUsername(username: String): Boolean {
        return store.updateUsername(username)
    }

    fun updateGender(gender: String): Boolean {
        return store.updateGender(gender)
    }

    fun updateAvatar(avatarId: String): Boolean {
        return store.updateAvatar(avatarId)
    }

    fun updateBio(bio: String): Boolean {
        return store.updateBio(bio)
    }
}
