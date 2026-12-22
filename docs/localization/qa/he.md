# Hebrew (he) — QA notes
Confidence: Medium-High (natural Hebrew; Android's exact Hebrew Settings labels and the word for "alarm" are the main uncertainties)
Register: neutral-polite; masculine singular imperative for direct instructions ("הקש", "בחר", "פתח"), as Android's Hebrew UI does, and noun/infinitive forms on buttons and labels (so most strings are gender-neutral)   Script/direction: Hebrew, RTL
Android terms used: Settings = "הגדרות"; Permissions = "הרשאות"; Location = "מיקום"; Allow all the time = "אפשר כל הזמן"; Notifications = "התראות"; Unrestricted = "ללא הגבלה" / Restricted = "מוגבל"; battery optimisation = "אופטימיזציית סוללה".
Vocabulary decisions: alarm = "מעורר" (as in Google Assistant: "הגדר מעורר"; avoids "התראה" which means alert/notification); alert/notify = "התראה"; ring = "לצלצל"; station = "תחנה"; destination = "יעד"; passengers/travellers = "נוסעים". Units: "ק״מ" (U+05F4), "שנ׳" seconds and "דק׳" minutes (U+05F3 geresh, so no escaping needed).
Needs human review (key — why):
- permission_location_steps — verify the exact labels on Hebrew Android ("הרשאות", "מיקום", "אפשר כל הזמן"); alarm-critical.
- permission_location_body — same "אפשר כל הזמן" label; alarm-critical.
- tab_alarms / alarm wording — "מעורר" (plural "מעוררים") is a standard-sounding but unusual UI noun; Samsung's Clock uses "שעון מעורר", Google's uses "התראה/מעורר"; please confirm the preferred noun.
- battery_sheet_body / settings_battery_exemption — "פטור מאופטימיזציית סוללה" is descriptive; OEM label may differ.
- alarm_config_ring_when_within — "צלצול במרחק של עד" is a lead-in to the slider value; check it reads naturally.
- notif_channel_service / notif_channel_alerts / notif_foreground_title — source says "Station Alarm" (two words); rendered with the brand token "StationAlarm" so it matches the app name.
- Gender: "אתה" appears in permission_notifications_body and imperatives are masculine; a human reviewer may prefer a different convention.
Layout risks: permission_location_body, battery_sheet_body, settings_escalating_subtitle_format, notif_alarm_ringing_count_format (longer than English).
Direction marks: none inserted. Quotes use “ ” (not mirrored, no escape needed). Strings are written to start with a Hebrew word (e.g. "ה-GPS מושבת", "מתבצע חיפוש GPS…") so the paragraph direction is RTL. Digits are ASCII as required. "50%" is kept with the percent sign right after the number.
