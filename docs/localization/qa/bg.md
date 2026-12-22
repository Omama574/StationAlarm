# Bulgarian (bg) — QA notes
Confidence: Medium-High
Register: formal plural "вие" (Докоснете, Изберете, ви)   Script/direction: Cyrillic, LTR
Android terms used: "Settings" = "Настройки"; "Permissions" = "Разрешения"; "Location" = "Местоположение"; "Allow all the time" = "Разрешаване през цялото време"; "Unrestricted" = "Без ограничения"; "Restricted" = "С ограничения"; quotation marks „ “. "Alarm" = "будилник" throughout.
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Android label for "Allow all the time" (assumed "Разрешаване през цялото време").
- settings_battery_exemption — "Изключение за батерията" is descriptive; Android's own row is "Оптимизиране на батерията".
- alarm_screen_wake_up / alarm_screen_arrived_at — "Пристигнахте в" is followed by the destination name on a separate line.
- card_alerts_within_format — "Сигнал в рамките на %s".
- "станция" translated as "гара" (railway station) consistently; "stop" as "спирка".
Layout risks: settings_ring_speaker_title, settings_escalating_title, settings_theme_system / settings_language_system ("По подразбиране на системата"), permission_location_steps.
