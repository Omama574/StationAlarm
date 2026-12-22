# Serbian, Cyrillic (sr) — QA notes
Confidence: Medium-High
Register: formal plural "ви" (Додирните, Изаберите, вас)   Script/direction: Cyrillic (Ekavian), LTR
Android terms used: "Settings" = "Подешавања"; "Permissions" = "Дозволе"; "Location" = "Локација"; "Allow all the time" = "Дозволи све време"; "Unrestricted" = "Без ограничења"; "Restricted" = "Ограничено"; quotation marks „ “. "Alarm" = "аларм" throughout (Android Clock wording).
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Android label for "Allow all the time" and "Permissions" in Serbian Cyrillic Android builds.
- settings_battery_exemption — "Изузетак за батерију" is descriptive; Android's own row is "Оптимизација батерије".
- card_alerts_within_format — "Оглашава се у кругу од %s" (sounds within a radius of %s).
- alarm_screen_arrived_at — "Стигли сте у" is followed by the destination name on a separate line (case may need adjusting).
- settings_debug_logs — "Евиденције" used for "logs" (alternative: "Логови").
Layout risks: settings_theme_system / settings_language_system ("Подразумевано за систем"), settings_escalating_title, permission_location_body, battery_sheet_body.
