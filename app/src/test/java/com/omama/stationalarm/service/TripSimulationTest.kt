package com.omama.stationalarm.service

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.omama.stationalarm.geofence.DynamicRings
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/**
 * Whole journeys: does the alarm ring before the train reaches the station, whatever its speed and however often the
 * phone kills the app?
 *
 * Real code: the ring planner ([DynamicRings]) and LocationService's own alarm decision and polling gears (through
 * [LocationServiceRig]). Simulated: the train, Play Services (a ring event arrives [Phone.ringDelaySec] after the ring
 * is crossed), late GPS batches ([Phone.fixDelayFactor] x the requested interval; 2 is the most the app allows) and a
 * phone that kills the app [Phone.appSurvivesSec] after each wake-up. A dead app gets no GPS at all: only a ring can
 * wake it, exactly as on a real phone.
 */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [33], application = android.app.Application::class)
class TripSimulationTest {

    private class Phone(val name: String, val ringDelaySec: Double, val fixDelayFactor: Double, val appSurvivesSec: Double)

    private val healthy = Phone("healthy phone", ringDelaySec = 15.0, fixDelayFactor = 1.0, appSurvivesSec = Double.MAX_VALUE)
    private val slow = Phone("late rings, late GPS batches", ringDelaySec = 120.0, fixDelayFactor = 2.0, appSurvivesSec = Double.MAX_VALUE)
    private val killer = Phone("app killed 2 min after every wake-up", ringDelaySec = 60.0, fixDelayFactor = 1.0, appSurvivesSec = 120.0)
    private val worst = Phone("late rings and app killed after 1 min", ringDelaySec = 120.0, fixDelayFactor = 2.0, appSurvivesSec = 60.0)

    /** Runs one trip and returns how many km before the station the alarm rang (negative: too late). */
    private fun ride(phone: Phone, speedKmh: Double, startKm: Double, radiusKm: Double, positionKnown: Boolean): Double =
        LocationServiceRig().use { rig ->
            val kmPerSec = speedKmh / 3600
            val id = "trip"
            rig.monitor(rig.station(id, radiusKm = radiusKm))
            rig.needsInitialEvaluation += id
            fun kmLeft(t: Double) = startKm - kmPerSec * t
            fun rang() = rig.status(id) == "ALERTING"

            val rings = DynamicRings.compute((radiusKm * 1000).toFloat(), if (positionKnown) startKm * 1000 else null)
                .map { it / 1000.0 }
            // Rings the phone is already inside fire on registration (the level rings use INITIAL_TRIGGER_ENTER).
            val wakeUps = rings.map { maxOf(0.0, (startKm - it) / kmPerSec) + phone.ringDelaySec }.sorted().toMutableList()
            val alertRing = (startKm - radiusKm) / kmPerSec + phone.ringDelaySec

            var nextFix = 0.0
            var deadAt = phone.appSurvivesSec
            while (true) {
                val fix = if (nextFix <= deadAt) nextFix else Double.MAX_VALUE
                val wake = wakeUps.firstOrNull() ?: Double.MAX_VALUE
                val now = minOf(fix, wake, alertRing)
                if (now == alertRing) return@use kmLeft(now) // the alert ring rings the alarm by itself, app dead or alive
                if (now == wake) {
                    wakeUps.removeAt(0)
                    deadAt = now + phone.appSurvivesSec
                }
                rig.process(rig.fixAtKm(maxOf(kmLeft(now), 0.0)))
                if (rang()) return@use kmLeft(now)
                nextFix = now + rig.currentPollingIntervalMs / 1000.0 * phone.fixDelayFactor
            }
            @Suppress("UNREACHABLE_CODE") Double.NaN
        }

    private val speeds = listOf(30.0, 80.0, 130.0, 160.0, 200.0)
    private val starts = listOf(12.0, 40.0, 185.0, 1000.0)
    private val radii = listOf(3.0, 5.0, 20.0)

    private fun check(phone: Phone, minKmLeft: (radius: Double, speed: Double) -> Double) {
        val failures = mutableListOf<String>()
        for (speed in speeds) for (start in starts) for (radius in radii) for (known in listOf(true, false)) {
            if (start <= radius) continue
            val left = ride(phone, speed, start, radius, known)
            val need = minKmLeft(radius, speed)
            if (left < need) failures += "%.0f km/h, %.0f km trip, ring at %.0f km, position %s: rang %.1f km before the station (need %.1f)"
                .format(speed, start, radius, if (known) "known" else "unknown", left, need)
        }
        assertTrue("${phone.name}: ${failures.size} trip(s) failed\n" + failures.joinToString("\n"), failures.isEmpty())
    }

    @Test
    fun healthyPhone_ringsWithinHalfAMinuteOfTheAlertDistance() = check(healthy) { radius, speed -> radius - speed / 3600 * 31 }

    @Test
    fun lateRingsAndLateGps_stillRingBeforeTheStation() = check(slow) { _, _ -> 0.5 }

    @Test
    fun appKilledAfterEveryWakeUp_stillRingsBeforeTheStation() = check(killer) { _, _ -> 0.5 }

    @Test
    fun worstCasePhone_stillRingsBeforeTheStation() = check(worst) { _, _ -> 0.5 }
}
