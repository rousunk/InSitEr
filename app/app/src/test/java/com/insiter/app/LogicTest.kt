package com.insiter.app

import com.insiter.app.domain.Logic
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LogicTest {

    @Test fun averageUsesTestedOnly() {
        assertEquals(26.0, Logic.cubeAverage(listOf(25.0, 27.0, null))!!, 0.001)
        assertNull(Logic.cubeAverage(listOf(null, null)))
        assertNull(Logic.cubeAverage(emptyList()))
    }

    @Test fun incompleteWhenAnyUntested() {
        assertTrue(Logic.isIncomplete(listOf(25.0, null)))
        assertTrue(Logic.isIncomplete(emptyList()))
        assertFalse(Logic.isIncomplete(listOf(25.0, 26.0)))
    }

    @Test fun gradeParsing() {
        assertEquals(25.0, Logic.parseGradeMpa("M25")!!, 0.001)
        assertEquals(20.0, Logic.parseGradeMpa(" m20 ")!!, 0.001)
        assertNull(Logic.parseGradeMpa("unknown"))
    }

    @Test fun lowAverageNeedsReviewOnly() {
        assertTrue(Logic.needsEngineerReview(21.0, "M25"))
        assertFalse(Logic.needsEngineerReview(27.0, "M25"))
        assertFalse(Logic.needsEngineerReview(null, "M25"))
    }

    @Test fun plannedDates() {
        val casting = 1_700_000_000_000L
        assertEquals(casting + 7 * Logic.DAY_MS, Logic.plannedDate(casting, 7))
        assertEquals(casting + 28 * Logic.DAY_MS, Logic.plannedDate(casting, 28))
    }

    @Test fun dueStatusAndHealthCounts() {
        val today = 100 * Logic.DAY_MS
        assertEquals(Logic.DueStatus.OVERDUE, Logic.dueStatus(today - Logic.DAY_MS, today, false))
        assertEquals(Logic.DueStatus.TODAY, Logic.dueStatus(today, today, false))
        assertEquals(Logic.DueStatus.UPCOMING, Logic.dueStatus(today + Logic.DAY_MS, today, false))
        assertEquals(Logic.DueStatus.DONE, Logic.dueStatus(today - Logic.DAY_MS, today, true))

        val health = Logic.healthCounts(
            dues = listOf(
                (today - Logic.DAY_MS) to false,
                today to false,
                (today + Logic.DAY_MS) to false,
                (today - Logic.DAY_MS) to true
            ),
            recordCount = 12,
            nowMs = today
        )
        assertEquals(1, health.complete)
        assertEquals(2, health.pending)
        assertEquals(1, health.overdue)
        assertEquals(12, health.recordCount)
    }

    @Test fun concreteVolumeAndDryVolume() {
        assertEquals(3.0, Logic.concreteVolumeM3(5.0, 4.0, 0.15)!!, 0.001)
        assertEquals(null, Logic.concreteVolumeM3(0.0, 4.0, 0.15))
        assertEquals(4.62, Logic.dryVolumeM3(3.0), 0.001)
    }

    @Test fun steelWeight() {
        // 12 mm bar, 12 m, 10 nos: 144/162 x 12 x 10 = 106.67 kg approx.
        assertEquals(106.67, Logic.steelWeightKg(12.0, 12.0, 10)!!, 0.01)
        assertEquals(null, Logic.steelWeightKg(12.0, 12.0, 0))
    }

    @Test fun unitConversion() {
        assertEquals(3.28084, Logic.convertUnit(1.0, Logic.UnitConversion.METRE_TO_FEET), 0.00001)
        assertEquals(25.4, Logic.convertUnit(1.0, Logic.UnitConversion.INCH_TO_MM), 0.001)
        assertEquals(1.0, Logic.convertUnit(2.20462, Logic.UnitConversion.POUND_TO_KG), 0.001)
    }
}
