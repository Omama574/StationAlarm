# Ukrainian (uk) — QA notes
Confidence: Medium-High (reads naturally; Android label wording unverified on a device)
Register: formal "Ви" (imperatives in plural/polite form: Натисніть, Виберіть)   Script/direction: Cyrillic, LTR
Android terms used: "Settings" = "Налаштування"; "Permissions" = "Дозволи"; "Location" = "Місцезнаходження"; "Allow all the time" = "Дозволити постійно"; "Unrestricted" = "Без обмежень"; "Restricted" = "З обмеженнями"; quotation marks « ».
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact wording of Android's "Allow all the time" label ("Дозволити постійно" vs "Дозволити весь час") differs between Android versions/OEMs.
- settings_battery_exemption — "Виняток з оптимізації батареї" is a descriptive phrase; Android's own row is "Оптимізація використання заряду".
- settings_theme_system / settings_language_system — "Як у системі" chosen for "System default".
- notif_alarm_ringing_count_format / notif_monitoring_count_format — plural-neutral phrasing "станцій: %d".
- Terminology: "додаток" used throughout for "app" (not "застосунок").
Layout risks: card_badge_alarm/ringing ("Будильник", "Дзвенить"), alarm_config_ring_when_within, settings_ring_speaker_title, settings_battery_exempt_yes may be longer than English.
