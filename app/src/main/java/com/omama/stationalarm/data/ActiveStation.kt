package com.omama.stationalarm.data

import com.omama.stationalarm.repository.StationRepository

data class ActiveStation(
    val stationId: String,
    val alertDistanceKm: Double,      // 3.0 to 20.0
    val notify: Boolean,
    val vibrate: Boolean,
    val sound: Boolean,
    var currentDistanceKm: Double? = null,
    val customReminder: String? = null,
    val sendReminder: Boolean = false,
    val status: String = "MONITORING",
    val lat: Double = 0.0,
    val lon: Double = 0.0,
    val stationName: String = "",
    val lastTriggeredAt: Long? = null
) {
    // The wake-up geofence rings (level1..level8) are no longer fixed offsets from alertDistanceKm: they are planned
    // per registration from the phone's distance to the station and a worst-case train speed — see DynamicRings.

    /**
     * Resolves the Station object for this active station.
     * First checks hardcoded railway stations, then falls back to
     * the lat/lon persisted directly in the active_stations table.
     */
    fun getStation(): Station? {
        return StationRepository.getStationByIdSync(stationId)
            ?: if (lat != 0.0 || lon != 0.0) {
                Station(id = stationId, name = stationName.ifEmpty { "Custom Location" }, lat = lat, lon = lon)
            } else null
    }
}