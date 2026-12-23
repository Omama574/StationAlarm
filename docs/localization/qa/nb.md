# Norwegian Bokmål (nb) — QA notes
Confidence: High
Register: neutral polite "du" (standard in Norwegian apps)   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Tillat hele tiden"; "Permissions" = "Tillatelser"; "Location" = "Posisjon"; "Settings" = "Innstillinger"; notifications = "varsler"; "Unrestricted" = "Ubegrenset"; battery exemption = "unntak fra batterioptimalisering" (Android's "Batterioptimalisering"). Quotation marks are «…».
Needs human review (key — why):
- permission_location_steps — Android path labels (Tillatelser / Posisjon / Tillat hele tiden) vary a little by Android version and OEM skin.
- battery_sheet_body / settings_battery_exemption — Android's exact Norwegian label for the battery setting differs between versions.
- settings_distance_miles — "Engelske mil" chosen on purpose, because Norwegian "mil" means 10 km.
- map_perimeter — "Alarmsone" is a free rendering of "Perimeter".
- alarm_screen_dismiss / notif_alert_dismiss — "Avvis" (Android Clock wording) used for "Dismiss".
- alarm_screen_arrived_at — "Fremme ved" (natural spoken phrasing, followed by the destination name on the screen).
Layout risks: permission_location_body and battery_sheet_body (slightly longer than English); settings_ring_speaker_title/subtitle; notification channel names "Tjeneste for stasjonsalarm" and "Varsler for stasjonsalarm". The 4 WARN-identical strings are legitimate Norwegian: Alarm, 1 min, 15 min.
