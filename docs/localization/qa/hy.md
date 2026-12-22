# Armenian (hy) — QA notes
Confidence: Medium (Eastern Armenian grammar and vocabulary are sound; the exact Android Settings labels, especially "Allow all the time" and "System default", are recalled rather than verified)
Register: formal "Դուք" (polite plural imperatives: սեղմեք, ընտրեք, բացեք); buttons use infinitives (Չեղարկել, Բացել) as Android does.   Script/direction: Armenian, LTR. Armenian punctuation used: full stop "։", appositive colon "՝", quotes « ».
Android terms used: "Settings" = "Կարգավորումներ"; "Permissions" = "Թույլտվություններ"; "Location" = "Տեղադրություն"; "Allow all the time" = "Միշտ թույլատրել"; "Notifications" = "Ծանուցումներ"; "Unrestricted" = "Անսահմանափակ"; "Restricted" = "Սահմանափակված"; "System default" = "Համակարգի լռելյայն" (Android may use "կանխադրված"). Not verified on a device.
Needs human review (key — why):
- permission_location_steps — labels must match the Armenian phone's Settings screens exactly (esp. "Միշտ թույլատրել").
- permission_location_body — long explanatory sentence; "զարթուցիչը միանա" for "alarm sounds".
- alarm_screen_wake_up — written with ASCII "!" (Armenian "՜" exclamation mark omitted for rendering safety).
- alarm_screen_dismiss / notif_alert_dismiss — "Անջատել" (switch off).
- card_badge_ringing / alarm_config_ring_when_within — "Զանգում է" / "Զանգել, երբ մնում է" (rings when [X] remains); label order relies on the slider value following it.
- battery_sheet_body / settings_battery_exemption — "battery exemption" paraphrased: "մարտկոցի սահմանափակումը հանված չէ" / "Մարտկոցի սահմանափակման բացառություն".
- map_perimeter — "Պարագիծ" is a literal "perimeter"; a native speaker may prefer "Գոտի" (zone).
- map_pin_dropped_default — "Նշված կետ" (marked point).
- home_remove_body_format, card_alerts_within_format, notif_audio_failure_body_format — reworded so no case suffix is attached to a placeholder.
- notif_channel_* / notif_foreground_title — "Station Alarm" translated descriptively as "Կայարանային զարթուցիչ".
- Seconds "վրկ" and minutes written in full "րոպե"; "կմ" for km.
Layout risks: Armenian is typically 20-40% longer than English. Watch buttons (volume_low_increase, battery_sheet_skip), settings_escalating_title, settings_ring_speaker_title, battery_sheet_body, permission_location_body.
