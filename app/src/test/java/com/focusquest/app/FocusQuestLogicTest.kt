package com.focusquest.app

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

class FocusQuestLogicTest {
    @Test
    fun formatTimerPadsMinutesAndSeconds() {
        assertEquals("25:00", formatTimer(1500))
        assertEquals("50:00", formatTimer(3000))
        assertEquals("10:00", formatTimer(600))
        assertEquals("00:09", formatTimer(9))
        assertEquals("00:00", formatTimer(0))
    }

    @Test
    fun formatTimerDoesNotShowNegativeValues() {
        assertEquals("00:00", formatTimer(-3))
    }

    @Test
    fun calculateStreakCountsBackFromToday() {
        val today = LocalDate.of(2026, 5, 15)
        val dates = setOf(
            LocalDate.of(2026, 5, 15),
            LocalDate.of(2026, 5, 14),
            LocalDate.of(2026, 5, 13),
            LocalDate.of(2026, 5, 11),
        )

        assertEquals(3, calculateStreak(dates, today))
    }

    @Test
    fun calculateStreakReturnsZeroWhenTodayHasNoSession() {
        val today = LocalDate.of(2026, 5, 15)
        val dates = setOf(LocalDate.of(2026, 5, 14))

        assertEquals(0, calculateStreak(dates, today))
    }

    @Test
    fun progressStatsCalculatesSessionsXpAndLevel() {
        val zoneId = ZoneId.of("UTC")
        val today = LocalDate.of(2026, 5, 15)
        val sessions = listOf(
            today.atStartOfDay(zoneId).toInstant().toEpochMilli(),
            today.atTime(12, 0).atZone(zoneId).toInstant().toEpochMilli(),
            today.minusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli(),
            today.minusDays(2).atStartOfDay(zoneId).toInstant().toEpochMilli(),
            today.minusDays(4).atStartOfDay(zoneId).toInstant().toEpochMilli(),
        )

        val stats = progressStats(sessions, today, zoneId)

        assertEquals(2, stats.todaySessions)
        assertEquals(3, stats.streak)
        assertEquals(100, stats.xp)
        assertEquals(2, stats.level)
    }

    @Test
    fun timerPresetsIncludeFocusAndBreakOptions() {
        assertEquals(
            listOf("Focus 25", "Focus 50", "Break 5", "Break 10"),
            TIMER_PRESETS.map { it.label },
        )
        assertEquals(TimerMode.FOCUS, TIMER_PRESETS[0].mode)
        assertEquals(TimerMode.FOCUS, TIMER_PRESETS[1].mode)
        assertEquals(TimerMode.BREAK, TIMER_PRESETS[2].mode)
        assertEquals(TimerMode.BREAK, TIMER_PRESETS[3].mode)
    }
}
