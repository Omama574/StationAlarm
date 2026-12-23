# Arabic (ar) — QA notes
Confidence: Medium-High (read as natural Modern Standard Arabic; Android terms from memory of Android Settings Arabic)
Register: neutral MSA, polite masculine-generic imperative ("اختر", "انقر"), as in Android's own Arabic UI   Script/direction: Arabic, RTL
Android terms used: Settings = "الإعدادات"; Permissions = "الأذونات"; Location = "الموقع"; Allow all the time = "السماح طوال الوقت"; Notifications = "الإشعارات"; Unrestricted = "غير مقيّد" / Restricted = "مقيّد"; battery exemption = "استثناء من تحسين البطارية" (Android's "تحسين البطارية" = battery optimisation).
Needs human review (key — why):
- permission_location_steps — verify the exact labels on Arabic Android ("الأذونات" vs "الإذن", "السماح طوال الوقت"); alarm-critical.
- permission_location_body — wording of the "Allow all the time" option; alarm-critical.
- battery_sheet_body / settings_battery_exemption — "استثناء من تحسين البطارية" is a descriptive rendering; Android's own label may differ per OEM.
- alarm_config_ring_when_within — written as a lead-in to the value ("يرنّ عند الاقتراب ضمن …"); check it reads naturally with the slider value.
- notif_channel_service / notif_channel_alerts / notif_foreground_title — source says "Station Alarm" (two words); rendered with the brand token "StationAlarm" so it matches the app name.
- map_perimeter ("النطاق") and map_pin_dropped_default ("دبوس على الخريطة") — chosen for clarity over literal sense.
Layout risks: settings_escalating_title, settings_ring_speaker_subtitle, battery_sheet_body, notif_alarm_ringing_count_format (longer than English). Units use "ث" (seconds), "د" (minutes), "كم" (km) abbreviations.
Direction marks: none inserted. Quotes use « » (mirrored automatically in RTL). Digits are ASCII as required.
