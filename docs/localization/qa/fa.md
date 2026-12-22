# Persian (fa) — QA notes
Confidence: Medium (natural Persian prose; the exact Android Settings labels and the choice of "آلارم" for the wake-up alarm should be confirmed by a native reader)
Register: formal "شما" (imperatives in the -ید form; infinitive-style labels on buttons, as in Android's Persian UI)   Script/direction: Persian (Arabic script), RTL
Android terms used: Settings = "تنظیمات"; Permissions = "مجوزها"; Location = "مکان"; Allow all the time = "همیشه مجاز"; Notifications = "اعلان‌ها"; Unrestricted = "بدون محدودیت" / Restricted = "محدود"; battery optimisation = "بهینه‌سازی باتری".
Vocabulary decisions: alarm = "آلارم" (everyday loanword, avoids "هشدار" which means warning); alert = "هشدار"; notification = "اعلان"; station = "ایستگاه"; destination = "مقصد"; theme = "تم".
Needs human review (key — why):
- permission_location_steps — confirm that Persian Android shows "مجوزها", "مکان" and "همیشه مجاز" (Android 11+ wording for "Allow all the time"); alarm-critical.
- permission_location_body — same "همیشه مجاز" label; alarm-critical.
- battery_sheet_body / settings_battery_exemption — "مستثنا شدن از بهینه‌سازی باتری" is descriptive; the OEM label may differ.
- tab_alarms / alarm wording — "آلارم" vs. "زنگ" / "هشدار"; chosen to match the glossary (wake-up alarm, not warning).
- alarm_config_ring_when_within — "زنگ در فاصلهٔ" is a lead-in to the slider value; check it reads naturally.
- notif_channel_service / notif_channel_alerts / notif_foreground_title — source says "Station Alarm" (two words); rendered with the brand token "StationAlarm" so it matches the app name.
Layout risks: settings_escalating_title, settings_ring_speaker_subtitle, battery_sheet_body, share_app_text_format (longer than English). Units are written in full ("ثانیه", "دقیقه", "کیلومتر") because Persian has no standard short forms.
Direction marks: none inserted. Quotes use « » (mirrored automatically in RTL). ZWNJ (U+200C) is used inside words as normal Persian orthography (not a direction mark). Digits are ASCII as required. "50%" is kept with the percent sign right after the number.
