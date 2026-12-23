package com.omama.stationalarm.geofence

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** The ring planner is pure Kotlin, so these are plain JVM tests (no Robolectric). */
class DynamicRingsTest {

    private val designKmh = DynamicRings.DESIGN_SPEED_MPS * 3.6

    // ── shape, whatever the inputs ───────────────────────────────────────────

    @Test
    fun alwaysReturnsEightRings_level1IsTheAlertDistance_andNothingIsBelowIt() {
        for (alertM in listOf(50f, 100f, 3_000f, 5_000f, 20_000f)) {
            for (distM in listOf(null, 0.0, 1_000.0, alertM + 100.0, alertM + 5_000.0, 80_000.0, 400_000.0, 3_000_000.0)) {
                val rings = DynamicRings.compute(alertM, distM)
                val label = "alert=$alertM dist=$distM rings=$rings"
                assertEquals(label, DynamicRings.LEVEL_COUNT, rings.size)
                assertEquals(label, alertM, rings[0], 0.001f)
                assertTrue(label, rings.zipWithNext().all { (a, b) -> a <= b })
                assertTrue(label, rings.all { it >= alertM })
                assertTrue(label, rings.all { it <= DynamicRings.MAX_RING_M.toFloat() + 1f })
            }
        }
    }

    // ── position unknown: plan for the whole speed range ─────────────────────

    @Test
    fun unknownPosition_spacesTheRingsByLeadTimeAtTheDesignSpeed() {
        val rings = DynamicRings.compute(5_000f, null)
        // level2..level7 are exactly alert + design speed x lead time (4, 8, 15, 30, 60, 120 min)
        val leads = listOf(4.0, 8.0, 15.0, 30.0, 60.0, 120.0)
        leads.forEachIndexed { i, minutes ->
            val expectedM = 5_000.0 + DynamicRings.DESIGN_SPEED_MPS * minutes * 60
            assertEquals("level${i + 2}", expectedM.toFloat(), rings[i + 1], 1f)
        }
        // the 240-minute rung would be 800 km out: it is re-spaced up to the 600 km sanity cap
        assertEquals(600_000f, rings[7], 1f)
        assertTrue(rings[6] < rings[7])
    }

    @Test
    fun unknownPosition_giveAtLeastTheLeadTimeAtDesignSpeedBeforeTheAlertRing() {
        val rings = DynamicRings.compute(5_000f, null)
        DynamicRings.LEAD_MINUTES.take(6).forEachIndexed { i, minutes ->
            val secondsToAlertRing = (rings[i + 1] - rings[0]) / DynamicRings.DESIGN_SPEED_MPS
            assertTrue("level${i + 2} warns ${secondsToAlertRing / 60} min", secondsToAlertRing >= minutes * 60 - 1)
        }
    }

    @Test
    fun designSpeedIs200KmPerHour() {
        assertEquals(200.0, designKmh, 0.01)
    }

    // ── position known: every ring stays ahead of the phone ──────────────────

    @Test
    fun knownPosition_farAway_keepsTheSpeedLadderAndFillsTheRestUnderTheCeiling() {
        val rings = DynamicRings.compute(5_000f, 300_000.0)
        val ceiling = 300_000f * DynamicRings.CEILING_FRACTION.toFloat()
        assertTrue("every ring ahead of the phone: $rings", rings.drop(1).all { it <= ceiling + 1f })
        // the first rungs of the ladder that fit are untouched
        assertEquals(5_000f + (DynamicRings.DESIGN_SPEED_MPS * 4 * 60).toFloat(), rings[1], 1f)
        assertEquals(ceiling, rings[7], 1f)
    }

    @Test
    fun knownPosition_nearby_squeezesAllRingsIntoTheRemainingDistance() {
        // 40 km out with a 5 km alert: the 4- and 8-minute rungs (18.3 and 31.7 km) fit, the rest are spread up to 90 % of 40 km
        val rings = DynamicRings.compute(5_000f, 40_000.0)
        assertEquals(18_333f, rings[1], 1f)
        assertEquals(31_667f, rings[2], 1f)
        assertEquals(36_000f, rings[7], 1f)
        assertTrue(rings.drop(1).all { it < 40_000f })
        assertTrue("strictly widening after level2", rings.drop(1).zipWithNext().all { (a, b) -> a < b })
    }

    @Test
    fun knownPosition_noRingEverLiesBehindThePhone_unlessAlreadyInsideTheAlertZone() {
        for (alertM in listOf(3_000f, 5_000f, 20_000f)) {
            for (distM in listOf(alertM + 300.0, alertM + 2_000.0, 30_000.0, 90_000.0, 250_000.0, 1_500_000.0)) {
                val rings = DynamicRings.compute(alertM, distM)
                val rest = rings.drop(1)
                assertTrue("alert=$alertM dist=$distM rings=$rings", rest.all { it < distM })
            }
        }
    }

    @Test
    fun knownPosition_insideTheAlertZone_usesTheFullLadder_soTheServiceStartsAtOnce() {
        // 3 km from a station whose alert distance is 5 km: nothing is "ahead", the phone is already inside every ring
        val inside = DynamicRings.compute(5_000f, 3_000.0)
        assertEquals(DynamicRings.compute(5_000f, null), inside)
        assertTrue(inside.drop(1).all { it > 3_000f })
    }

    @Test
    fun knownPosition_justOutsideTheAlertRing_packsTheRingsBetweenTheAlertRingAndThePhone() {
        // 500 m outside a 5 km alert ring: there is almost no room, so every ring sits in the thin band
        // (alert, alert + MIN_GAP] — still outside the alert ring, still ahead of the phone.
        val rings = DynamicRings.compute(5_000f, 5_500.0)
        val bandTop = 5_000f + DynamicRings.MIN_GAP_M.toFloat()
        assertTrue("rings=$rings", rings.drop(1).all { it > 5_000f && it <= bandTop + 0.5f && it < 5_500f })
        assertEquals(bandTop, rings.last(), 0.5f)
    }

    // ── the guarantee: any speed up to the design speed ──────────────────────

    @Test
    fun anyTrainUpToDesignSpeed_getsAtLeastTheLeadTime_aheadOfEachRingThatIsPlannedBySpeed() {
        val alertM = 5_000f
        val rings = DynamicRings.compute(alertM, null)
        val speeds = listOf(30.0, 80.0, 120.0, 160.0, designKmh).map { it / 3.6 }
        for (v in speeds) {
            DynamicRings.LEAD_MINUTES.take(6).forEachIndexed { i, minutes ->
                val warningSec = (rings[i + 1] - alertM) / v
                assertTrue("speed ${v * 3.6} km/h, level${i + 2}: ${warningSec / 60} min", warningSec >= minutes * 60 - 1)
            }
        }
    }

    @Test
    fun aFasterTrainThanTheDesignSpeed_stillGetsAPositiveWarning_justProportionallyLess() {
        // a 300 km/h train (TGV/Shinkansen class) against rings designed for 200 km/h: two thirds of each lead time
        val alertM = 5_000f
        val rings = DynamicRings.compute(alertM, null)
        val v = 300.0 / 3.6
        val fourMinuteRungSec = (rings[1] - alertM) / v
        assertEquals(4 * 60 * (designKmh / 300.0), fourMinuteRungSec, 1.0)
        assertTrue(fourMinuteRungSec > 2 * 60)
    }

    @Test
    fun theGapBetweenConsecutiveSpeedPlannedRings_isNeverMoreThanDoubleTheLeadTimeBefore() {
        // lead times roughly double (4, 8, 15, 30, 60): if the app is killed between two rings it is woken by the next one
        // with a warning that is at worst about as long as the previous rung, never an unbounded jump
        val rings = DynamicRings.compute(5_000f, null)
        for (i in 1..4) {
            val inner = rings[i] - 5_000f
            val outer = rings[i + 1] - 5_000f
            assertTrue("level${i + 1} -> level${i + 2}", outer / inner <= 2.2f)
        }
    }
}
