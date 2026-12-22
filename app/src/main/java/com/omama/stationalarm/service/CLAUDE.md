# service/ — CLAUDE.md

Loads only when working under `service/`. The root `CLAUDE.md` still holds the Behaviour-Locked file list, the Reliability & Safety rules and the Logging Standards, and all of them apply here.

## Audio Routing (Bluetooth/Headphones)
- **Dual Routing**: Alarm rings through speaker AND active external device (BT/Wired) by default.
- **Dynamic**: `AlarmAudioController` uses `AudioDeviceCallback` to rebuild routes if Bluetooth drops during an alarm.
- **Preferences**: Global `ring_speaker_with_headphones` toggle in `UserPreferences`.

## GPS & Location Architecture
- **Layered Provider**: Primary is Google's Fused Location Provider (FLP). Secondary is a "Coarse Fallback" using `LocationManager` (NETWORK/GPS) to handle cases where Google Play Services is throttled or killed.
- **Adaptive Polling**: GPS interval scales from 10s (within 5 km) to 10m (beyond 60 km), plus a 5s cold-start hunt for the first 90s. Never bypass `adjustPollingInterval()` logic without explicit reason.
- **FlpClientGuardian**: Internal logic that monitors FLP health and recreates the client if locations stop flowing during an active alarm.
