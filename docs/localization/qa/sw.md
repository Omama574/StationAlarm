# Swahili (sw) — QA notes
Confidence: Medium   (solid general UI Swahili; Android Settings labels are from memory and should be checked on a Swahili-language phone)
Register: polite standard Swahili (2nd person singular, imperatives with "tafadhali" where a request is made)   Script/direction: Latin, LTR
Android terms used: "Settings" = "Mipangilio"; "Permissions" = "Ruhusa"; "Location" = "Mahali"; "Allow all the time" = "Ruhusu wakati wote"; "Notifications" = "Arifa"; battery "Unrestricted" = "Bila vikwazo" (battery restrictions = "vikwazo vya betri"); "System default" = "Chaguomsingi la mfumo". Quotation marks used: “ ”.
Validator: PASS. 1 WARN left (notif_foreground_title = "Station Alarm", the spaced product name, intentionally unchanged; the two other channel names keep "Station Alarm" inside a translated phrase).
Needs human review (key — why):
- permission_location_steps / permission_location_body — "Ruhusu wakati wote" is my best recollection of Android's label for "Allow all the time"; some OEM builds say "Ruhusu kila wakati". Alarm-critical: the user must find this exact label.
- settings_battery_exempt_yes / settings_battery_exempt_no / battery_sheet_body — "Bila vikwazo" / "vikwazo vya betri" for Android's "Unrestricted" battery mode; Swahili Android builds vary.
- alarm_screen_wake_up / alarm_screen_dismiss — "Amka!" / "Zima" (stop the ringing); check that "Zima" reads as "stop the alarm" and not "switch off the phone".
- map_perimeter — "Mzingo" (circumference) used for the circle around the destination; may sound technical.
- map_view_focus_radius_format — "radius" rendered as "Umbali wa tahadhari" (alert distance) to avoid the technical "nusu kipenyo".
- notif_monitoring_count_format / notif_alarm_ringing_count_format — written as "vituo %d" (number after the noun) to avoid the "station(s)" trick; "1 stations" is not an issue because the noun precedes the count in this phrasing.
- notif_foreground_title — kept "Station Alarm" (product name with space).
Layout risks: battery_sheet_body, permission_location_body, permission_notifications_body and settings_ring_speaker_subtitle run longer than English; "Kuondoa vikwazo vya betri" (settings_battery_exemption), "Lia kwenye spika pamoja na vipokea sauti" and "Ruhusa ya Mahali Inahitajika" are longer than their English labels. Slider end labels use "sek 15" / "dak 1" (Swahili abbreviations for seconds/minutes).
