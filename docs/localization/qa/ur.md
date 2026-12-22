# Urdu (ur) — QA notes
Confidence: Medium (clear, natural Urdu; Android's exact Urdu Settings labels are the main uncertainty)
Register: polite "آپ" (imperatives in the -یں form)   Script/direction: Urdu (Arabic script, Naskh-style wording), RTL
Android terms used: Settings = "ترتیبات"; Permissions = "اجازتیں"; Location = "مقام"; Allow all the time = "ہر وقت اجازت دیں"; Notifications = "اطلاعات"; Unrestricted = "غیر محدود" / Restricted = "محدود"; battery optimisation = "بیٹری آپٹیمائزیشن".
Vocabulary decisions: alarm = "الارم" (everyday loanword); alert = "الرٹ"; station = "اسٹیشن"; destination = "منزل"; "India" = "بھارت"; yesterday = "گزشتہ کل" (plain "کل" also means tomorrow). Urdu full stop "۔" and question mark "؟" are used. Units written in full ("سیکنڈ", "منٹ", "کلومیٹر").
Needs human review (key — why):
- permission_location_steps — verify the exact labels on Urdu Android ("اجازتیں", "مقام", "ہر وقت اجازت دیں"); alarm-critical.
- permission_location_body — same "ہر وقت اجازت دیں" label; alarm-critical.
- battery_sheet_body / settings_battery_exemption — "بیٹری آپٹیمائزیشن" and "بیٹری استثنا" are loanword-based; Android Urdu may use another label.
- alarm_config_ring_when_within — "اتنے فاصلے کے اندر آنے پر بجائیں" reads as a self-contained label because Urdu puts the value before the verb; check against the slider layout.
- gps_disabled_title / gps_disabled_turn_on / notif_watchdog_title / settings_debug_logs_gps — written "مقام (GPS) ..." so the string starts with Urdu rather than the Latin token GPS (a leading Latin word can flip the paragraph direction); please confirm this is acceptable.
- notif_channel_service / notif_channel_alerts / notif_foreground_title — source says "Station Alarm" (two words); rendered with the brand token "StationAlarm" so it matches the app name.
Layout risks: permission_location_body, battery_sheet_body, notif_alarm_ringing_count_format (longer than English). Plural-neutral phrasing used for the "station(s)" counts.
Direction marks: none inserted. Quotes use “ ” (not mirrored, no escape needed). Digits are ASCII as required. "50%" is kept with the percent sign right after the number.
