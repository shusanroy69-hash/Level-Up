package com.levelup.rpg.game

data class Mission(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val rewardExp: Long,
    val durationLabel: String
)

object MissionCatalog {
    val all: List<Mission> = listOf(
        Mission("learn_15", "Focused Learning", "Spend 15 minutes learning a useful topic or school subject.", "Knowledge", 40, "15 min"),
        Mission("read_10", "Reading Time", "Read a book or a useful article for 10 minutes.", "Knowledge", 30, "10 min"),
        Mission("skill_15", "Skill Practice", "Practice a creative, technical, or practical skill.", "Skills", 40, "15 min"),
        Mission("plan_day", "Plan Your Day", "Write down a few realistic tasks for today.", "Discipline", 25, "5 min"),
        Mission("organize_space", "Organize Your Space", "Tidy one small study or work area.", "Discipline", 25, "5–10 min"),
        Mission("fresh_air", "Fresh Air Break", "Take a comfortable outdoor walk if it is safe and convenient.", "Wellbeing", 30, "10 min"),
        Mission("gentle_mobility", "Mobility Break", "Do a few gentle, comfortable mobility movements. Stop if anything hurts.", "Wellbeing", 25, "5 min"),
        Mission("screen_break", "Mindful Break", "Take a short break away from screens and relax your attention.", "Wellbeing", 20, "5 min")
    )

    fun find(id: String): Mission? = all.firstOrNull { it.id == id }
}