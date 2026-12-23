package com.omama.stationalarm.geofence

import kotlin.math.max
import kotlin.math.min

/**
 * Plans the radii of the eight "level" geofences (the 9th, "alert", is the user's own alert distance).
 *
 * The level rings are OS-level wake-up tripwires: crossing one resurrects the app and restarts GPS polling even if the
 * process was killed. Their only job is to leave enough time between *waking up* and *reaching the alert ring*, whatever
 * the speed of the train. Fixed kilometre offsets cannot do that, so the rings are planned from two things instead:
 *
 *  1. **Lead time at the fastest plausible speed.** Ring `k` sits `DESIGN_SPEED x LEAD_MINUTES[k]` outside the alert
 *     ring. At [DESIGN_SPEED_MPS] (200 km/h) crossing ring `k` still leaves at least that many minutes before the
 *     alert ring; any slower train gets proportionally more.
 *  2. **Where the phone is.** When the distance to the destination is known, rings are only kept where they are still
 *     ahead of the phone (at most [CEILING_FRACTION] of the remaining distance). Rings that would lie behind the phone
 *     are re-spaced inside the remaining distance instead of being wasted, so the coverage ahead is always dense.
 *
 * Pure Kotlin on purpose (no Android types): it is exercised by ordinary JVM unit tests.
 */
object DynamicRings {

    /**
     * Fastest approach speed the rings are designed for: 200 km/h. Above every conventional and most express services;
     * 250-320 km/h high-speed lines (TGV, ICE, Shinkansen, ...) get proportionally less warning than the lead times
     * below, but still positive (a 300 km/h train gets two thirds of each).
     */
    const val DESIGN_SPEED_MPS = 200_000.0 / 3_600.0

    /** Warning time each outer ring guarantees before the alert ring at [DESIGN_SPEED_MPS]: level2 ... level8. */
    val LEAD_MINUTES: List<Double> = listOf(4.0, 8.0, 15.0, 30.0, 60.0, 120.0, 240.0)

    /** No ring is larger than this: very large circles are unreliable and the foreground service covers the far trip. */
    const val MAX_RING_M = 600_000.0

    /** With a known position, rings stay inside this fraction of the remaining distance (so none fires at once). */
    const val CEILING_FRACTION = 0.9

    /** Smallest useful space between the alert ring and the first ring beyond it. */
    const val MIN_GAP_M = 200.0

    /** Number of level rings: level1 (the alert distance itself) plus level2..level8. */
    const val LEVEL_COUNT = 8

    /**
     * @param alertRadiusM the user's alert distance in metres (level1 is exactly this).
     * @param distanceToStationM current distance from the phone to the destination, or null when the position is
     *   unknown or stale (rings are then planned for the whole speed range, up to [MAX_RING_M]).
     * @return [LEVEL_COUNT] radii in metres for level1..level8: never below [alertRadiusM], non-decreasing.
     */
    fun compute(alertRadiusM: Float, distanceToStationM: Double?): List<Float> {
        val alert = alertRadiusM.toDouble()
        val speedLadder = LEAD_MINUTES.map { alert + DESIGN_SPEED_MPS * it * 60.0 }

        val outer: List<Double> =
            if (distanceToStationM == null) {
                fitBeneath(speedLadder, ceiling = MAX_RING_M, floor = alert)
            } else if (distanceToStationM <= alert + MIN_GAP_M) {
                // Already at (or inside) the alert zone: there is no "ahead" left to place rings in. Keep the full
                // ladder; the rings the phone is already inside fire at once, which starts the service immediately.
                fitBeneath(speedLadder, ceiling = MAX_RING_M, floor = alert)
            } else {
                val ceiling = max(min(distanceToStationM * CEILING_FRACTION, MAX_RING_M), alert + MIN_GAP_M)
                fitBeneath(speedLadder, ceiling = ceiling, floor = alert)
            }

        return (listOf(alert) + outer).map { it.toFloat() }
    }

    /**
     * Keeps the ladder rungs that fit under [ceiling]; the rungs that do not fit are re-spaced evenly between the
     * last rung that fit (or [floor]) and [ceiling], so there are always [LEAD_MINUTES].size rings.
     */
    private fun fitBeneath(ladder: List<Double>, ceiling: Double, floor: Double): List<Double> {
        val kept = ladder.filter { it <= ceiling }
        val missing = ladder.size - kept.size
        if (missing == 0) return kept
        val lo = kept.lastOrNull() ?: floor
        val spread = (1..missing).map { j -> lo + (max(ceiling, lo) - lo) * j / missing }
        return kept + spread
    }
}
