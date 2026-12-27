package com.insiter.app.domain

import java.util.Calendar

/** Pure Kotlin logic, unit-tested in LogicTest. No Android dependencies. */
object Logic {
    const val DAY_MS: Long = 86_400_000L

    /** A recorded cube strength must be a real, positive, plausible MPa value. */
    fun isValidCubeResult(value: Double?): Boolean =
        value != null && value.isFinite() && value > 0.0 && value <= 200.0

    /** Average of valid tested specimens only. Null when nothing valid yet. */
    fun cubeAverage(results: List<Double?>): Double? {
        val tested = results.filter { isValidCubeResult(it) }.filterNotNull()
        if (tested.isEmpty()) return null
        return tested.sum() / tested.size
    }

    /** Standard sample is 3 specimens; fewer, missing or invalid = incomplete. */
    fun isIncomplete(results: List<Double?>, expectedSpecimens: Int = 3): Boolean =
        results.size < expectedSpecimens || results.any { !isValidCubeResult(it) }

    /** "M25" -> 25.0, "m20" -> 20.0, anything else -> null. */
    fun parseGradeMpa(grade: String): Double? {
        val digits = grade.trim().removePrefix("M").removePrefix("m").trim()
        return digits.toDoubleOrNull()?.takeIf { it.isFinite() && it > 0.0 }
    }

    /**
     * Low-result flag only. This never decides pass/fail or safety;
     * it only asks for an engineer review when the average of tested
     * specimens is below the nominal grade value.
     */
    /**
     * Age-aware review flag: 7-day cubes are normally about 65% of grade,
     * 28-day about full grade (linear in between). Flag only, never pass/fail.
     */
    fun needsEngineerReview(average: Double?, grade: String, ageDays: Int = 28): Boolean {
        val gradeMpa = parseGradeMpa(grade) ?: return false
        if (!isValidCubeResult(average)) return false
        val ratio = when {
            ageDays <= 7 -> 0.65
            ageDays >= 28 -> 1.0
            else -> 0.65 + (ageDays - 7) * (0.35 / 21.0)
        }
        return average!! < gradeMpa * ratio
    }

    /** Local calendar day start (timezone/DST safe, unlike epoch division). */
    fun startOfLocalDay(ms: Long): Long {
        val c = Calendar.getInstance()
        c.timeInMillis = ms
        c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0)
        c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0)
        return c.timeInMillis
    }

    fun plannedDate(castingDateMs: Long, ageDays: Int): Long {
        val c = Calendar.getInstance()
        c.timeInMillis = startOfLocalDay(castingDateMs)
        c.add(Calendar.DAY_OF_YEAR, ageDays)
        return c.timeInMillis
    }

    enum class DueStatus { OVERDUE, TODAY, UPCOMING, DONE }

    fun dueStatus(dueMs: Long, nowMs: Long, done: Boolean): DueStatus {
        if (done) return DueStatus.DONE
        val dueDay = startOfLocalDay(dueMs)
        val today = startOfLocalDay(nowMs)
        return when {
            dueDay < today -> DueStatus.OVERDUE
            dueDay == today -> DueStatus.TODAY
            else -> DueStatus.UPCOMING
        }
    }

    data class HealthCounts(
        val complete: Int,
        val pending: Int,
        val overdue: Int,
        val recordCount: Int
    )

    /**
     * Health summary is record-keeping status only (counts, no percentage,
     * no safety claim). dues = (dueDateMs, done) pairs.
     */
    fun healthCounts(
        dues: List<Pair<Long, Boolean>>,
        recordCount: Int,
        nowMs: Long
    ): HealthCounts {
        var complete = 0
        var pending = 0
        var overdue = 0
        for ((dueMs, done) in dues) {
            when (dueStatus(dueMs, nowMs, done)) {
                DueStatus.DONE -> complete++
                DueStatus.OVERDUE -> overdue++
                DueStatus.TODAY, DueStatus.UPCOMING -> pending++
            }
        }
        return HealthCounts(complete, pending, overdue, recordCount)
    }

    // ---------- Simple site calculator (estimates only) ----------

    /** Wet concrete volume in cubic metres: length x width x thickness (m). */
    fun concreteVolumeM3(lengthM: Double, widthM: Double, thicknessM: Double): Double? {
        if (lengthM <= 0 || widthM <= 0 || thicknessM <= 0) return null
        return lengthM * widthM * thicknessM
    }

    /** Approx dry volume of materials for ordering estimate (wet x 1.54). */
    fun dryVolumeM3(wetVolumeM3: Double): Double = wetVolumeM3 * 1.54

    /**
     * Steel bar weight in kg: (diameter mm)^2 / 162 x length (m) x quantity.
     * Standard site approximation for round bars.
     */
    fun steelWeightKg(diameterMm: Double, lengthM: Double, quantity: Int): Double? {
        if (diameterMm <= 0 || lengthM <= 0 || quantity <= 0) return null
        return diameterMm * diameterMm / 162.0 * lengthM * quantity
    }

    enum class UnitConversion {
        METRE_TO_FEET, FEET_TO_METRE,
        SQ_METRE_TO_SQ_FEET, SQ_FEET_TO_SQ_METRE,
        MM_TO_INCH, INCH_TO_MM,
        KG_TO_POUND, POUND_TO_KG
    }

    fun convertUnit(value: Double, conversion: UnitConversion): Double = when (conversion) {
        UnitConversion.METRE_TO_FEET -> value * 3.28084
        UnitConversion.FEET_TO_METRE -> value / 3.28084
        UnitConversion.SQ_METRE_TO_SQ_FEET -> value * 10.7639
        UnitConversion.SQ_FEET_TO_SQ_METRE -> value / 10.7639
        UnitConversion.MM_TO_INCH -> value / 25.4
        UnitConversion.INCH_TO_MM -> value * 25.4
        UnitConversion.KG_TO_POUND -> value * 2.20462
        UnitConversion.POUND_TO_KG -> value / 2.20462
    }
}
