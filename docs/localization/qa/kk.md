# Kazakh (kk) — QA notes
Confidence: Medium (grammar and vocabulary are good; the key uncertainty is which word Android's Kazakh Settings uses for "Location" and some terminology choices)
Register: formal "Сіз" (polite imperatives: басыңыз, таңдаңыз, ашыңыз); buttons use verbal nouns (Бас тарту, Ашу) as Android does.   Script/direction: Kazakh Cyrillic, LTR
Android terms used: "Settings" = "Параметрлер"; "Permissions" = "Рұқсаттар"; "Location" = "Геодерек" (Google/Android kk word for location data; some OEMs say "Орын" or "Орналасқан жер"); "Allow all the time" = "Үнемі рұқсат ету"; "Notifications" = "Хабарландырулар"; "Unrestricted" = "Шектеусіз"; "Restricted" = "Шектелген". Recalled from Android's Kazakh Settings, not verified on a device.
Needs human review (key — why):
- permission_location_steps — "Геодерек" and "Үнемі рұқсат ету" must match the Kazakh phone's Settings labels; this is the single most important string to verify.
- permission_location_body — long sentence, same labels; "геодерек" is used in system-related text, whereas "орын" is used in user-facing phrases (map_my_location "Менің орным", card_locating) — check the mix reads naturally.
- alarm_screen_wake_up — "Ояныңыз!" (polite imperative); alarm_screen_dismiss / notif_alert_dismiss — "Өшіру" (switch off).
- card_badge_ringing / alarm_config_ring_when_within — "Қоңырау соғуда" / "…жеткенде қоңырау соғылсын" for "ring"; label order relies on the slider value following it.
- battery_sheet_body / settings_battery_exemption — "battery exemption" paraphrased as the "Шектеусіз" (Unrestricted) battery mode.
- "station" = "бекет" (railway station) throughout; "станция" or "вокзал" are alternatives a native speaker may prefer.
- home_remove_body_format — reworded as "Бақылау тоқтатылады: %s." to avoid possessive suffixes on the station name.
- notif_channel_* / notif_foreground_title — "Station Alarm" translated descriptively as "Бекет оятқышы".
- Units: км, с (seconds), мин (minutes) are the standard Kazakh short forms.
Layout risks: Kazakh agglutination makes some labels long: settings_ring_speaker_title, alarm_config_ring_when_within, settings_alarm_sound_reset, card_action_cancel_rename, permission_location_body, battery_sheet_body. Watch buttons volume_low_increase and battery_sheet_skip.
