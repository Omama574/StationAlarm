# Albanian (sq) — QA notes
Confidence: Medium
Register: formal plural "ju" (Trokitni, Zgjidhni, t’ju)   Script/direction: Latin, LTR
Android terms used: "Settings" = "Cilësimet"; "Permissions" = "Lejet"; "Location" = "Vendndodhja"; "Allow all the time" = "Lejo gjatë gjithë kohës"; "Unrestricted" = "Pa kufizime"; "Restricted" = "Me kufizime"; quotation marks „ “. "Alarm" = "alarm" (the normal Albanian loanword).
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Android label for "Allow all the time" and "Permissions" in Albanian builds (assumed "Lejo gjatë gjithë kohës" / "Lejet").
- card_badge_alarm and alarm_config_default_name — "Alarm" is identical to English because it is the genuine Albanian word (validator WARN is intentional). settings_alarm_duration_min / _max ("1 min", "15 min") are also identical because "min" is the standard Albanian abbreviation.
- settings_battery_exemption / battery_sheet_body — "Përjashtim për baterinë" / "përjashtim nga optimizimi i baterisë" are descriptive; Android's own label may differ.
- card_alerts_within_format — "Njofton brenda %s".
- Albanian definite/indefinite forms: placeholders %s follow nouns with no case marking, so a few strings (home_remove_body_format, snackbar_*) read slightly generic.
Layout risks: settings_theme_system / settings_language_system ("E parazgjedhur e sistemit"), permission_location_body, battery_sheet_body, notif_watchdog_default_body.
