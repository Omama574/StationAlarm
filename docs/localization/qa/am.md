# Amharic (am) — QA notes
Confidence: Medium-Low (grammar and everyday vocabulary are solid; exact Android Settings labels and some idiom choices are unverified)
Register: formal/polite plural "እርስዎ" (verbs in -ኩ/-ጡ polite plural imperative, e.g. ይንኩ, ይምረጡ). Short button labels use the usual bare imperative form that Android itself uses (ይቅር, አስወግድ, ተመለስ, አቁም); this is a deliberate mix, as in Android's own Amharic UI.   Script/direction: Ethiopic (Ge'ez), LTR
Android terms used: "Settings" = "ቅንብሮች"; "Permissions" = "ፈቃዶች"; "Location" = "አካባቢ"; "Allow all the time" = "ሁልጊዜ ፍቀድ"; "Notifications" = "ማሳወቂያዎች"; "Unrestricted" = "ያልተገደበ"; "Restricted" = "የተገደበ"; "Android" = "አንድሮይድ". Recalled from Android's Amharic Settings, not verified on a device.
Needs human review (key — why):
- permission_location_steps — labels must match the Amharic phone's Settings screens (esp. "ሁልጊዜ ፍቀድ").
- permission_location_body — long sentence explaining the always-on permission; "ለማደወል" (to ring) for "sound the alarm".
- alarm_screen_wake_up — "ከእንቅልፍ ይንቁ!" chosen for unambiguous "wake up" (alternative: ተነሱ!).
- alarm_screen_dismiss / notif_alert_dismiss — "አቁም" (stop); Android may say "አሰናብት".
- card_badge_ringing / alarm_config_ring_when_within — "ring" rendered as ደወለ / ይደውል.
- battery_sheet_body, settings_battery_exemption — "battery exemption" paraphrased as "ከባትሪ ገደብ ነፃ መሆን" / "ያልተገደበ".
- map_pin_dropped_default — "የተጣለ ፒን" (ፒን is a loanword; "ምልክት" is a native alternative).
- Station-name suffixes: used prefix "የ%s" / "ለ%s" instead of suffixes so any name works.
- notif_channel_* / notif_foreground_title — "Station Alarm" translated descriptively as "የጣቢያ ማንቂያ".
Layout risks: Ge'ez script is wide; most labels run 20-50% longer than English. Watch buttons (volume_low_increase, battery_sheet_skip), settings_ring_speaker_title, notif_alarm_ringing_count_format, settings_battery_exempt_*. Seconds/minutes are written in full (ሰከንድ, ደቂቃ) because I am unsure of a standard short form; "ኪ.ሜ" used for km.
