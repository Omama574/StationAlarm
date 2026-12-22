# Filipino (fil) — QA notes
Confidence: Medium
Register: neutral-polite "mo / iyong" as in Android's own Filipino UI (no "po", no plural "ninyo")   Script/direction: Latin, LTR
Android terms used (assumed): "Settings" = "Mga Setting"; "Permissions" = "Mga Pahintulot"; "Location" = "Lokasyon"; "Allow all the time" = "Payagan sa lahat ng oras" (least certain; Android may use "Palaging payagan"); "Notifications" = "Mga Notification"; "Unrestricted" = "Walang paghihigpit"; "Restricted" = "Pinaghihigpitan"; battery optimisation = "pag-optimize ng baterya". Filipino UIs routinely keep English tech loanwords (alarm, notification, app, setting, GPS, volume, log, error, speaker, headphones), which are used here where they are the natural word.
WARN lines reviewed (all intentional, same word in Filipino): nav_menu "Menu", card_badge_alarm "Alarm", alarm_config_default_name "Alarm", settings_alarm_duration_min "1 min", settings_alarm_duration_max "15 min".
Needs human review (key — why):
- permission_location_steps — exact Android labels for "Allow all the time" and "Permissions" on a Filipino-locale phone.
- permission_location_body — long; check natural flow and that "Payagan sa lahat ng oras" is consistent with the steps.
- notif_alert_title_format / alarm_screen_wake_up — alarm-critical; "Nakarating na sa Istasyon: %s" and "Gumising na!" are my best phrasing.
- card_badge_notify / alarm_config_channel_notify — "Abiso" for the quiet-notification option; some natives would write "Notification".
- settings_battery_exemption / battery_sheet_body — "Exemption sa baterya" / "exemption sa pag-optimize ng baterya" mixes English loanword and Filipino; verify against the real battery screen.
Layout risks: card_action_cancel_rename, settings_ring_speaker_title, settings_escalating_title, battery_sheet_body, permission_location_body (Filipino typically runs 20-30% longer than English). "seg" is used for seconds, "min" for minutes.
