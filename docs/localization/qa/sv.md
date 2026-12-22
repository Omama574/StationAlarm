# Swedish (sv) — QA notes
Confidence: High
Register: neutral polite "du" (standard for Swedish apps; no formal "ni")   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Tillåt hela tiden"; "Permissions" = "Behörigheter"; "Location" = "Plats"; "Settings" = "Inställningar"; notifications = "aviseringar"; "Unrestricted" = "Obegränsad"; battery exemption = "undantag från batterioptimering" (Android's "Batterioptimering"). The "Tillåt hela tiden" label is the Android 10+ wording; some OEM skins show "Tillåt alltid".
Needs human review (key — why):
- permission_location_steps — Android path labels (Behörigheter / Plats / Tillåt hela tiden) vary slightly by Android version and OEM skin.
- battery_sheet_body / settings_battery_exemption — Android's exact label for the battery setting differs between versions ("Batterioptimering", "Obegränsad").
- settings_distance_miles — "Engelska mil" chosen on purpose, because Swedish "mil" means 10 km.
- map_perimeter — "Larmzon" is a free rendering of "Perimeter" (the circle around the destination).
- alarm_screen_dismiss / notif_alert_dismiss — "Stäng av" (Android Clock wording) used for "Dismiss".
Layout risks: permission_location_body, battery_sheet_body (slightly longer than English); settings_ring_speaker_subtitle; "Tjänst för stationsalarm" and "Aviseringar för stationsalarm" notification channel names. The 5 WARN-identical strings are legitimate Swedish words: Alarm, 1 min, 15 min, Version.
