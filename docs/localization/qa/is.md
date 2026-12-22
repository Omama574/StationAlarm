# Icelandic (is) — QA notes
Confidence: Medium
Register: neutral "þú" (standard in Icelandic apps; no formal "þér")   Script/direction: Latin (Icelandic letters þ ð æ ö), LTR
Android terms used: "Allow all the time" = "Leyfa alltaf"; "Permissions" = "Heimildir"; "Location" = "Staðsetning"; "Settings" = "Stillingar"; notifications = "tilkynningar"; "Unrestricted" = "Ótakmarkað"; battery exemption = "undanþága frá rafhlöðubestun" (the exact Icelandic Android label for battery optimisation is uncertain; "Rafhlöðubestun" is the most common wording). Quotation marks are „…“.
Needs human review (key — why):
- permission_location_steps — Icelandic Android path labels (Heimildir / Staðsetning / Leyfa alltaf) are my best recollection; older Android versions used "Leyfa allan tímann". Highest priority for a native check because the user must find these exact labels.
- battery_sheet_body / settings_battery_exemption / settings_battery_exempt_yes — exact Icelandic Android wording for battery optimisation and "Unrestricted" unsure.
- alarm_screen_arrived_at — "Áfangastað náð" (fixed phrase, grammatically neutral to avoid kominn/komin gender agreement).
- notif_alarm_ringing_count_format / notif_alert_title_format — "komið á stöð(var)" phrased impersonally to avoid number/gender agreement problems with the count.
- permission_notifications_body — "stoppistöð" for "stop" (also used for train stops in practice; Iceland has no passenger railway, so wording is generic).
Layout risks: permission_location_body, battery_sheet_body and settings_ring_speaker_subtitle are a bit longer than English; "Aðgangur að staðsetningu nauðsynlegur" (dialog title). No WARN lines (the Icelandic abbreviation for minutes is "mín.", so no English-identical strings remain).
