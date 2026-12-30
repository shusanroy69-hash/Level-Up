
package com.levelup.rpg.game

import kotlin.math.roundToInt

/**
 * LEVEL UP progression engine.
 *
 * Level 0 starts at 0 EXP.
 * Required EXP doubles after every level:
 * Level 0 -> 1 = 100
 * Level 1 -> 2 = 200
 * Level 2 -> 3 = 400
 */
object LevelSystem {

    const val STARTING_LEVEL = 0
    const val BASE_EXP = 100L

    data class LevelSnapshot(
        val level: Int,
        val lifetimeExp: Long,
        val currentLevelExp: Long,
        val requiredExp: Long,
        val remainingExp: Long,
        val progressPercent: Int,
        val isMaxRepresentableLevel: Boolean
    )

    /**
     * Returns the EXP required to advance from the given level.
     */
    fun requiredExp(level: Int): Long {
        val safeLevel = level.coerceAtLeast(STARTING_LEVEL)

        // Prevent Long overflow at extremely high levels.
        if (safeLevel >= 57) return Long.MAX_VALUE

        return BASE_EXP * (1L shl safeLevel)
    }

    /**
     * Calculates the player's current level and progress
     * from lifetime EXP.
     */
    fun calculate(totalExp: Long): LevelSnapshot {
        var remainingTotal = totalExp.coerceAtLeast(0L)
        var currentLevel = STARTING_LEVEL

        while (currentLevel < 57) {
            val needed = requiredExp(currentLevel)

            if (remainingTotal < needed) break

            remainingTotal -= needed
            currentLevel++
        }

        val neededForNext = requiredExp(currentLevel)
        val currentExp = remainingTotal.coerceAtMost(neededForNext)
        val remaining = (neededForNext - currentExp).coerceAtLeast(0L)

        val percentage = if (neededForNext == Long.MAX_VALUE) {
            0
        } else {
            ((currentExp.toDouble() / neededForNext.toDouble()) * 100.0)
                .roundToInt()
                .coerceIn(0, 100)
        }

        return LevelSnapshot(
            level = currentLevel,
            lifetimeExp = totalExp.coerceAtLeast(0L),
            currentLevelExp = currentExp,
            requiredExp = neededForNext,
            remainingExp = remaining,
            progressPercent = percentage,
            isMaxRepresentableLevel = currentLevel >= 57
        )
    }

    /**
     * Safely adds verified EXP without overflowing Long.
     */
    fun addExp(currentExp: Long, earnedExp: Long): Long {
        val current = currentExp.coerceAtLeast(0L)
        val earned = earnedExp.coerceAtLeast(0L)

        if (Long.MAX_VALUE - current < earned) {
            return Long.MAX_VALUE
        }

        return current + earned
    }

    /**
     * Formats EXP for display.
     */
    fun formatExp(exp: Long): String {
        return "${exp.coerceAtLeast(0L)} EXP"
    }
}
