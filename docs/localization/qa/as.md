# Assamese (as) — QA notes
Confidence: Medium-Low
Register: polite "-ক" imperative (কৰক, খোলক, দিয়ক), "আপুনি"   Script/direction: Assamese (Bengali-Assamese script, validator block Bengali), LTR
Android terms used: "Settings" = "ছেটিংসমূহ", "Permissions" = "অনুমতিসমূহ", "Location" = "অৱস্থান", "Allow all the time" = "সদায় অনুমতি দিয়ক", "Notifications" = "জাননী"; "Unrestricted" shown as "সীমাবদ্ধতাবিহীন" (descriptive, Android's exact label not verified); "battery exemption" = "বেটাৰী অব্যাহতি". Assamese Android labels are from memory and are the least certain part of this file.
Needs human review (key — why):
- permission_location_steps / permission_location_body — "অনুমতিসমূহ", "অৱস্থান", "সদায় অনুমতি দিয়ক" must match a real Assamese-locale phone's Settings.
- alarm_screen_wake_up / alarm_screen_dismiss / alarm_screen_arrived_at — alarm-critical; "উঠক!" (get up), "বন্ধ কৰক", "আপুনি পালেহি" (destination name appears below it).
- permission_location_body, battery_sheet_body — "জগাই" (wake someone) vs "সাৰ পোৱাই"; check which is more natural.
- battery_sheet_body, settings_battery_exemption, settings_battery_exempt_yes/no — "অব্যাহতি" / "সীমাবদ্ধতাবিহীন" vs Android's real battery screen.
- alarm_config_ring_when_within — slider label, rendered "এই দূৰত্বৰ ভিতৰত বজাওক".
- notif_alarm_ringing_count_format — "%dটা ষ্টেচন পালেহি" uses the Assamese counter "টা" directly after the placeholder.
- notif_foreground_title / notif_channel_* — "Station Alarm" (with space) kept in Latin as the product name; validator WARNs notif_foreground_title as identical to English (intentional).
Notes: Assamese-specific letters ৰ (U+09F0) and ৱ (U+09F1) are used throughout; no Bengali র (U+09B0) appears (checked). Typographic ’ (U+2019) is used for the vowel-elision mark in হ’ল / নগ’ল / ছ’ৰ্চ (needs no escaping). Danda "।" ends sentences. Suffixes on Latin brand use a hyphen (StationAlarm-ক). Units: km = কিমি, min = মিনিট, s = ছেকেণ্ড (full word).
Layout risks: card_action_cancel_rename, settings_escalating_title, settings_ring_speaker_subtitle, permission_location_body, battery_sheet_body (longer than English).
