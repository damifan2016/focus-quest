package com.focusquest.app

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

const val DEFAULT_TIMER_SECONDS = 25 * 60
const val SESSION_XP = 20

enum class TimerMode {
    FOCUS,
    BREAK,
}

data class TimerPreset(
    val label: String,
    val seconds: Int,
    val mode: TimerMode,
)

val TIMER_PRESETS = listOf(
    TimerPreset(label = "Focus 25", seconds = 25 * 60, mode = TimerMode.FOCUS),
    TimerPreset(label = "Focus 50", seconds = 50 * 60, mode = TimerMode.FOCUS),
    TimerPreset(label = "Break 5", seconds = 5 * 60, mode = TimerMode.BREAK),
    TimerPreset(label = "Break 10", seconds = 10 * 60, mode = TimerMode.BREAK),
)

data class ProgressStats(
    val todaySessions: Int,
    val streak: Int,
    val xp: Int,
    val level: Int,
)

fun progressStats(
    sessions: List<Long>,
    today: LocalDate = LocalDate.now(),
    zoneId: ZoneId = ZoneId.systemDefault(),
): ProgressStats {
    val sessionDates = sessions.map { Instant.ofEpochMilli(it).atZone(zoneId).toLocalDate() }
    val xp = sessions.size * SESSION_XP

    return ProgressStats(
        todaySessions = sessionDates.count { it == today },
        streak = calculateStreak(sessionDates.toSet(), today),
        xp = xp,
        level = xp / 100 + 1,
    )
}

fun calculateStreak(sessionDates: Set<LocalDate>, today: LocalDate = LocalDate.now()): Int {
    if (sessionDates.isEmpty()) return 0

    var cursor = today
    var streak = 0

    while (sessionDates.contains(cursor)) {
        streak += 1
        cursor = cursor.minusDays(1)
    }

    return streak
}

fun formatTimer(seconds: Int): String {
    val safeSeconds = seconds.coerceAtLeast(0)
    val minutes = safeSeconds / 60
    val remainder = safeSeconds % 60
    return "%02d:%02d".format(minutes, remainder)
}
