package com.omama.stationalarm.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.util.Log
import androidx.core.content.ContextCompat
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingEvent
import com.omama.stationalarm.repository.StationRepository
import com.omama.stationalarm.service.LocationService
import com.omama.stationalarm.util.Analytics
import com.omama.stationalarm.util.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class GeofenceBroadcastReceiver : BroadcastReceiver() {

    private val TAG = "GeofenceBR"

    companion object {
        /**
         * Bridge wake lock, one per event: held from onReceive() until the event is handled. Without it the CPU can
         * suspend between goAsync()'s finish and LocationService taking its own lock, which under Doze / MIUI Deep
         * Sleep drops geofence events entirely. The timeout releases it even if our code dies in between.
         */
        internal fun acquireStartupLock(context: Context): PowerManager.WakeLock =
            (context.applicationContext.getSystemService(Context.POWER_SERVICE) as PowerManager)
                .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "StationAlarm::GeofenceStartup")
                .apply { setReferenceCounted(false); acquire(10_000L) }
    }

    override fun onReceive(context: Context, intent: Intent) {
        val startupLock = acquireStartupLock(context) // before any other work

        val geofencingEvent = GeofencingEvent.fromIntent(intent)
        if (geofencingEvent == null) {
            Log.e(TAG, "No geofencing event in intent")
            startupLock.release()
            return
        }

        if (geofencingEvent.hasError()) {
            Log.e(TAG, "Geofence error: ${geofencingEvent.errorCode}")
            Logger.breadcrumb("GEOFENCE_ERROR", extra = "errorCode=${geofencingEvent.errorCode}")
            Analytics.event("geofence_event_error") {
                putInt("error_code", geofencingEvent.errorCode)
            }
            // GEOFENCE_NOT_AVAILABLE means Play Services dropped every geofence: register them again.
            StationRepository.reRegisterAllGeofences()
            startupLock.release()
            return
        }

        val triggeringGeofences = geofencingEvent.triggeringGeofences ?: emptyList()
        if (triggeringGeofences.isEmpty()) {
            Log.d(TAG, "No triggering geofences")
            startupLock.release()
            return
        }

        // Use goAsync to allow long-running operation
        val pendingResult = goAsync()

        // Process in background thread
        CoroutineScope(Dispatchers.IO).launch {
            try {
                for (geofence in triggeringGeofences) {
                    val requestId = geofence.requestId ?: continue
                    // Parse requestId "geofence_<stationId>_<layer>" from the END: the station ID may itself contain
                    // underscores (geocoder IDs such as liq_481312177), which the old split("_", limit = 3) mis-split.
                    val parsed = GeofenceIds.parse(requestId)
                    if (parsed == null) {
                        Log.w(TAG, "Invalid requestId format: $requestId")
                        continue
                    }
                    val stationId = parsed.stationId
                    val layer = parsed.layer

                    // Verify station is still armed (not deleted, not PAUSED).
                    // PAUSED rows linger after dismissal while geofence removal is
                    // in flight — events delivered in that window must be dropped,
                    // otherwise the alarm re-fires seconds after being dismissed.
                    if (!StationRepository.isArmed(stationId)) {
                        Log.d(TAG, "Station $stationId is not armed, ignoring geofence")
                        continue
                    }

                    Log.d(TAG, "Geofence triggered: $stationId, layer=$layer")
                    Logger.breadcrumb("GEOFENCE_TRIGGERED", stationId, layer)
                    Analytics.event("geofence_triggered") {
                        putString("layer", layer)
                    }

                    if (layer == "alert") {
                        // Suspending variant: ensures the DB write + geofence
                        // removal complete before we move on, so a subsequent
                        // resetToMonitoring on the failure path can't race the
                        // markAlerting write and resurrect a stale ALERTING row.
                        StationRepository.markAlertingSync(stationId)
                    }

                    // Start LocationService to ensure it reacts to the DB update
                    val serviceIntent = Intent(context, LocationService::class.java).apply {
                        action = if (layer == "alert") {
                            LocationService.ACTION_ALERT_GEOFENCE_TRIGGERED
                        } else {
                            LocationService.ACTION_GEOFENCE_TRIGGERED
                        }
                        putExtra("stationId", stationId)
                        putExtra("layer", layer)
                    }
                    try {
                        ContextCompat.startForegroundService(context, serviceIntent)
                    } catch (e: Exception) {
                        // BackgroundServiceStartNotAllowed or vendor security
                        // exceptions can leave DB in ALERTING with no service
                        // running. Reset so a later trigger can retry cleanly.
                        Log.e(TAG, "startForegroundService failed for $stationId", e)
                        Logger.error("SERVICE_START_FAILED", e, stationId)
                        Analytics.event("service_start_failed") {
                            putString("reason", e.javaClass.simpleName)
                        }
                        if (layer == "alert") {
                            // markAlertingSync() removed the geofences, so they must be registered again too.
                            try {
                                StationRepository.resetToMonitoring(stationId)
                                StationRepository.reRegisterAllGeofencesNow()
                            } catch (_: Exception) {}
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error processing geofence", e)
                Logger.error("GEOFENCE_PROCESSING_ERROR", e)
            } finally {
                pendingResult.finish()
                startupLock.release()
            }
        }
    }
}