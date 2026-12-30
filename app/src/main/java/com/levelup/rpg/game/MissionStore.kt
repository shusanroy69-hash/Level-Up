package com.levelup.rpg.game

import android.content.Context

class MissionStore(context: Context) {
    private val preferences = context.applicationContext
        .getSharedPreferences("level_up_missions", Context.MODE_PRIVATE)

    fun isClaimed(missionId: String): Boolean =
        preferences.getStringSet(KEY_CLAIMED, emptySet())
            ?.contains(missionId) == true

    fun claimedIds(): Set<String> =
        preferences.getStringSet(KEY_CLAIMED, emptySet())
            ?.toSet() ?: emptySet()

    @Synchronized
    fun claim(missionId: String): Boolean {
        val current = claimedIds().toMutableSet()
        if (missionId in current) return false
        current.add(missionId)
        return preferences.edit()
            .putStringSet(KEY_CLAIMED, current)
            .commit()
    }

    companion object {
        private const val KEY_CLAIMED = "claimed_mission_ids"
    }
}