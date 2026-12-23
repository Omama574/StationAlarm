# Afrikaans (af) — QA notes
Confidence: High   (Afrikaans is close to the Dutch/English patterns I know best; only the exact Android label for "Allow all the time" is a recollection)
Register: informal "jy/jou" — deliberate: Afrikaans app and Android UI use "jy", while "u" would read as archaic/religious in a consumer app. (Brief asks for the polite form where one exists; flagging this choice.)   Script/direction: Latin, LTR
Android terms used: "Settings" = "Instellings"; "Permissions" = "Toestemmings"; "Location" = "Ligging"; "Allow all the time" = "Laat heeltyd toe"; "Notifications" = "Kennisgewings"; battery "Unrestricted" = "Onbeperk" / "Restricted" = "Beperk"; "System default" = "Stelselstandaard". Quotation marks used: „ ” (Afrikaans standard).
Validator: PASS. 1 WARN line left (listing 3 strings), all intentional: settings_alarm_duration_min / settings_alarm_duration_max ("1 min" / "15 min" — "min" is the normal Afrikaans abbreviation) and notif_foreground_title ("Station Alarm", the spaced product name).
Needs human review (key — why):
- permission_location_steps / permission_location_body — "Laat heeltyd toe" vs older "Laat altyd toe" depending on Android version. Alarm-critical because the user must find this exact label.
- settings_battery_exemption / battery_sheet_body — "batteryvrystelling" is my wording for Android's battery-optimisation exemption; Android's own Afrikaans text says "Batteryoptimering" / "Onbeperk".
- alarm_screen_dismiss / notif_alert_dismiss — "Stop" (stop the ringing); chosen over "Maak toe" to avoid it meaning "close".
- notif_monitoring_count_format / notif_alarm_ringing_count_format — rephrased to "Stasies gemonitor: %d..." / "stasies bereik: %d" to avoid the "station(s)" trick.
- card_alerts_within_format — "Waarsku binne %s" assumes %s is a distance such as "5 km".
Layout risks: battery_sheet_body, permission_location_body, permission_notifications_body and settings_ring_speaker_subtitle are longer than English (Afrikaans compounds and longer phrasing); "Liggingtoegang nodig" and "Hernoem wekker" are fine. Seconds are written "sek" (e.g. "15 sek"), slightly longer than "15s".
