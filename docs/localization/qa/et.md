# Estonian (et) — QA notes
Confidence: Medium
Register: neutral polite "sina" (standard in Estonian apps)   Script/direction: Latin (õ ä ö ü š ž), LTR
Android terms used: "Allow all the time" = "Luba alati"; "Permissions" = "Load"; "Location" = "Asukoht"; "Settings" = "Seaded"; notifications = "teatised" (permission text) / "teavitus" (alert channel option); "Unrestricted" = "Piiranguteta"; battery exemption = "akukasutuse optimeerimise erand" (Android's "Akukasutuse optimeerimine"). Quotation marks are „…“.
Needs human review (key — why):
- permission_location_steps — Android path labels (Load / Asukoht / Luba alati) vary by Android version and OEM skin; users must find these exact labels.
- battery_sheet_body / settings_battery_exemption / settings_battery_exempt_yes — exact Android Estonian label for battery optimisation and "Unrestricted" uncertain ("Piiranguteta" vs "Piiramatu").
- notif_alert_title_format ("Jõudsid kohale: %s") — free rendering of "Station Reached"; check it reads naturally as a notification title.
- permission_notifications_body — "maha magada" (to oversleep) used for "miss your stop".
- tab_alarms / alarm_config_default_name — "Äratus" (wake-up alarm) chosen per glossary.
Layout risks: permission_location_body, battery_sheet_body, settings_ring_speaker_subtitle and "Alusta vaikselt, suurenda täishelitugevuseni" run longer than English; Estonian compounds are long. StationAlarm is written as "rakendus StationAlarm" where a case ending would otherwise attach to the brand. The 2 WARN-identical strings are "1 min" and "15 min" (Estonian abbreviation is also "min").
