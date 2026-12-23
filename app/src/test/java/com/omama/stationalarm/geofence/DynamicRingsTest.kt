package com.omama.stationalarm.geofence

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Rules of the ring plan. Whether the plan actually wakes people up is tested by TripSimulationTest. */
class DynamicRingsTest {

    private val alerts = listOf(50f, 100f, 3_000f, 5_000f, 20_000f)

    @Test
    fun alwaysReturnsEveryLevel_startingAtTheAlertDistance_neverShrinking() {
        for (alert in alerts) for (dist in listOf(null, 0.0, 1_000.0, alert + 100.0, alert + 5_000.0, 80_000.0, 3_000_000.0)) {
            val rings = DynamicRings.compute(alert, dist)
            val label = "alert=$alert dist=$dist rings=$rings"
            assertEquals(label, 8, rings.size)
            assertEquals(label, alert, rings[0], 0.001f)
            assertTrue(label, rings.zipWithNext().all { (a, b) -> a <= b })
        }
    }

    @Test
    fun withoutAPosition_theRingsAreSpacedByWarningTimeAt200KmPerHour() {
        val expectedKm = listOf(5.0, 7.5, 10.0, 18.333, 31.667, 55.0, 105.0, 205.0)
        DynamicRings.compute(5_000f, null).zip(expectedKm).forEach { (ring, km) -> assertEquals(km * 1000, ring.toDouble(), 1.0) }
    }

    @Test
    fun withAPosition_everyRingIsAheadOfThePhone_andTheClosestRingsKeepTheirPlace() {
        for (alert in alerts) for (dist in listOf(alert + 300.0, alert + 2_000.0, alert + 9_000.0, 90_000.0, 1_500_000.0)) {
            val rings = DynamicRings.compute(alert, dist)
            assertTrue("alert=$alert dist=$dist rings=$rings", rings.drop(1).all { it > alert && it < dist })
        }
        assertEquals(DynamicRings.compute(5_000f, null).take(5), DynamicRings.compute(5_000f, 40_000.0).take(5))
        assertEquals(36_000f, DynamicRings.compute(5_000f, 40_000.0).last(), 1f)
    }

    @Test
    fun alreadyInsideTheAlertZone_usesTheFullPlan_soTheServiceStartsAtOnce() {
        assertEquals(DynamicRings.compute(5_000f, null), DynamicRings.compute(5_000f, 3_000.0))
    }
}
