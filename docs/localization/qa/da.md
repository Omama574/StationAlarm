# Danish (da) — QA notes
Confidence: High
Register: neutral polite "du" (standard in Danish apps)   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Tillad hele tiden"; "Permissions" = "Tilladelser"; "Location" = "Placering"; "Settings" = "Indstillinger"; notifications = "notifikationer"; "Unrestricted" = "Ubegrænset"; battery exemption = "undtagelse fra batterioptimering" (Android's "Batterioptimering"). Quotation marks are „…“.
Needs human review (key — why):
- permission_location_steps — Android path labels (Tilladelser / Placering / Tillad hele tiden) vary a little by Android version and OEM skin.
- battery_sheet_body / settings_battery_exemption — Android's exact Danish label for the battery setting differs between versions.
- settings_distance_miles — "Engelske mil" chosen on purpose, because Danish "mil" is a different, older unit.
- map_perimeter — "Alarmzone" is a free rendering of "Perimeter".
- alarm_screen_dismiss / notif_alert_dismiss — "Afvis" (Android Clock wording) used for "Dismiss".
Layout risks: permission_location_body and battery_sheet_body (a little longer than English); settings_ring_speaker_title/subtitle; notification channel names "Tjeneste for stationsalarm" and "Notifikationer for stationsalarm". The 5 WARN-identical strings are legitimate Danish words: Menu, Alarm, Destination, Version.
