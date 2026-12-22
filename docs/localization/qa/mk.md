# Macedonian (mk) — QA notes
Confidence: Medium
Register: formal plural "Вие" (Допрете, Изберете, ве)   Script/direction: Cyrillic, LTR
Android terms used: "Settings" = "Поставки"; "Permissions" = "Дозволи"; "Location" = "Локација"; "Allow all the time" = "Дозволи цело време"; "Unrestricted" = "Неограничено"; "Restricted" = "Ограничено"; quotation marks „ “. "Alarm" = "аларм" throughout (Android Clock wording).
Needs human review (key — why):
- permission_location_steps / permission_location_body — Macedonian Android localisation is thin; the labels "Дозволи" (Permissions; looks like the verb "Allow") and "Дозволи цело време" are best guesses and must be checked on a mk-locale phone.
- permission_notifications_body — "заѕвони тивко" (ring silently) wording.
- settings_battery_exemption / battery_sheet_body — "исклучок од оптимизацијата на батеријата" is a descriptive phrase; Android's own label may differ.
- card_alerts_within_format — "Се огласува во рамки на %s".
- alarm_screen_wake_up — "Разбудете се!" (urgent, plural-polite imperative).
Layout risks: settings_theme_system / settings_language_system ("Стандардно за системот"), settings_ring_speaker_title, settings_escalating_title, permission_location_body.
