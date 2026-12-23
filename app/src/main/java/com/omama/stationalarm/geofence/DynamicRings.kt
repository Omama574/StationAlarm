package com.omama.stationalarm.geofence

/**
 * Plans the radii of the "level" geofences (the extra one, "alert", is the user's own alert distance).
 *
 * The level rings are tripwires: crossing one restarts GPS polling even if the phone killed the app. Each sits a fixed
 * *time* outside the alert ring at [DESIGN_SPEED_MPS], so the warning does not depend on how fast the train is. The two
 * closest rings matter most: they are the last chance to wake an app that was killed again after an earlier ring.
 * TripSimulationTest rides whole journeys against this plan; change the numbers only together with it.
 *
 * When the distance to the destination is known, rings that would lie behind the phone are moved into the remaining
 * distance instead of being wasted.
 */
object DynamicRings {

    /** 200 km/h. Faster trains get proportionally less warning (300 km/h: two thirds). */
    const val DESIGN_SPEED_MPS = 200_000.0 / 3_600.0

    /** Warning before the alert ring at the design speed, for level2 onwards. */
    val LEAD_MINUTES: List<Double> = listOf(0.75, 1.5, 4.0, 8.0, 15.0, 30.0, 60.0)

    /** level1 (the alert distance itself) plus one ring per lead time. */
    val LEVEL_COUNT = LEAD_MINUTES.size + 1

    /** Rings stay inside this fraction of a known remaining distance, so none of them fires at once. */
    const val CEILING_FRACTION = 0.9

    /** Smallest useful space between the alert ring and the outermost ring. */
    const val MIN_GAP_M = 200.0

    /**
     * @param distanceToStationM distance from the phone to the destination, or null when unknown.
     * @return [LEVEL_COUNT] radii in metres for level1, level2, ...: non-decreasing, never below [alertRadiusM].
     */
    fun compute(alertRadiusM: Float, distanceToStationM: Double?): List<Float> {
        val alert = alertRadiusM.toDouble()
        val ladder = LEAD_MINUTES.map { alert + DESIGN_SPEED_MPS * it * 60 }
        // Unknown position, or already at the alert ring (every ring then fires at once and starts the service).
        val ceiling = distanceToStationM?.takeIf { it > alert + MIN_GAP_M }
            ?.let { maxOf(it * CEILING_FRACTION, alert + MIN_GAP_M) } ?: Double.MAX_VALUE

        val kept = ladder.filter { it <= ceiling }
        val from = kept.lastOrNull() ?: alert
        val moved = ladder.size - kept.size
        return (listOf(alert) + kept + (1..moved).map { from + (ceiling - from) * it / moved }).map { it.toFloat() }
    }
}
