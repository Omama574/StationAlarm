# Nepali (ne) — QA notes
Confidence: Medium-High
Register: polite "-नुहोस्" imperative (गर्नुहोस्, खोल्नुहोस्), "तपाईं"   Script/direction: Devanagari, LTR
Android terms used: "Settings" = "सेटिङ", "Permissions" = "अनुमतिहरू", "Location" = "स्थान", "Allow all the time" = "सधैँ अनुमति दिनुहोस्", "Notifications" = "सूचनाहरू"; "Unrestricted" shown as "प्रतिबन्धरहित" (Android's exact label not verified); "battery exemption" = "ब्याट्री छुट".
Needs human review (key — why):
- permission_location_steps / permission_location_body — "अनुमतिहरू", "स्थान", "सधैँ अनुमति दिनुहोस्" must match the Nepali-locale Settings labels.
- alarm_screen_wake_up / alarm_screen_dismiss / alarm_screen_arrived_at — alarm-critical; "उठ्नुहोस्!", "बन्द गर्नुहोस्", "तपाईं पुग्नुभयो" (destination name appears below it).
- battery_sheet_body, settings_battery_exemption, settings_battery_exempt_yes/no — "छुट" / "प्रतिबन्धरहित" vs Android's real battery screen wording.
- alarm_config_ring_when_within — slider label, rendered "यो दूरीभित्र बजाउनुहोस्".
- map_hint_railway_station — "India" translated as "भारत" per the brief (not Nepal).
- notif_foreground_title / notif_channel_* — "Station Alarm" (with space) kept in Latin as the product name; validator WARNs notif_foreground_title as identical to English (intentional).
Notes: dandas "।" end sentences. Loanwords kept where spoken: अलार्म, स्टेसन, भोल्युम, एप, ब्लुटुथ, GPS. Suffixes after Latin brand are written with a space (StationAlarm लाई, StationAlarm को). Units: km = कि.मि., min = मिनेट, s = सेकेन्ड (full word).
Layout risks: card_action_cancel_rename, settings_ring_speaker_title, settings_escalating_subtitle_format, battery_sheet_body (longer than English).
