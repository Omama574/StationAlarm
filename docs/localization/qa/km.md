# Khmer (km) — QA notes
Confidence: Low
Register: neutral polite "អ្នក" (no royal/monastic register, no particles such as "សូម" overused); imperatives of the "សូម..." form only in sentences addressed to the user   Script/direction: Khmer, LTR, words not space-separated; spaces used between phrases as in modern Khmer UI text; Khmer "។" used as full stop and "៖" before values
Android terms used (assumed, not verified on a Khmer-locale phone): "Settings" = "ការកំណត់"; "Permissions" = "ការអនុញ្ញាត"; "Location" = "ទីតាំង"; "Allow all the time" = "អនុញ្ញាតគ្រប់ពេល"; "Notifications" = "ការជូនដំណឹង"; "Unrestricted" = "គ្មានការដាក់កម្រិត"; "Restricted" = "មានការដាក់កម្រិត"; battery optimisation = "ការបង្កើនប្រសិទ្ធភាពថ្ម". Alarm = "ម៉ោងរោទិ៍" (the noun) and "រោទិ៍" (verb, ring). Station = "ស្ថានី". Km written as "គ.ម".
Needs human review (key — why):
- permission_location_steps — the three Android labels must match the phone exactly; Khmer Android strings are inconsistent and I could not verify them ("អនុញ្ញាតគ្រប់ពេល" especially).
- permission_location_body / permission_notifications_body — alarm-critical explanations; check clarity and spelling.
- alarm_screen_wake_up — "ភ្ញាក់ឡើង!" (Wake Up!), alarm-critical; check it is natural and urgent.
- notif_alert_title_format — "បានដល់ស្ថានី៖ %s" (Station Reached), alarm-critical.
- battery_sheet_body / settings_battery_exemption — "ការលើកលែងពីការបង្កើនប្រសិទ្ធភាពថ្ម" is descriptive; verify against the real battery screen.
- General vocabulary: "ម៉ោងរោទិ៍" spelling (រោទិ៍ vs រោទ៍), "ស្ថានី" vs "ស្ថានីយ៍", "ឧបករណ៍បំពងសំឡេង" (speaker), "ម្ជុល" (pin), "បរិមាត្រ" (perimeter) and the whole file should be checked by a native speaker.
Layout risks: Khmer script has tall stacked glyphs and no inter-word spaces; permission_location_body, battery_sheet_body, permission_notifications_body, settings_ring_speaker_title and settings_escalating_subtitle_format are noticeably longer than English and may wrap oddly.
