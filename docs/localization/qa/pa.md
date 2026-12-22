# Punjabi (pa) — QA notes
Confidence: Medium
Register: polite "-ੋ" imperative (ਕਰੋ, ਚੁਣੋ, ਦਿਓ), "ਤੁਸੀਂ"   Script/direction: Gurmukhi, LTR
Android terms used: "Settings" = "ਸੈਟਿੰਗਾਂ", "Permissions" = "ਇਜਾਜ਼ਤਾਂ", "Location" = "ਟਿਕਾਣਾ", "Allow all the time" = "ਹਰ ਸਮੇਂ ਇਜਾਜ਼ਤ ਦਿਓ", "Notifications" = "ਸੂਚਨਾਵਾਂ"; "Unrestricted" shown as "ਬਿਨਾਂ ਪਾਬੰਦੀ" (descriptive, Android's exact label not verified); "battery exemption" = "ਬੈਟਰੀ ਛੋਟ". The "Allow all the time" label is from memory and is the least certain Android term.
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Android labels ("ਇਜਾਜ਼ਤਾਂ", "ਹਰ ਸਮੇਂ ਇਜਾਜ਼ਤ ਦਿਓ") must match a Punjabi-locale phone.
- alarm_screen_wake_up / alarm_screen_dismiss / alarm_screen_arrived_at — alarm-critical; "ਉੱਠੋ!", "ਬੰਦ ਕਰੋ", "ਤੁਸੀਂ ਪਹੁੰਚ ਗਏ ਹੋ" (destination name appears below it).
- battery_sheet_body, settings_battery_exemption, settings_battery_exempt_yes/no — "ਛੋਟ" / "ਪਾਬੰਦੀ" wording vs Android's real battery screen.
- alarm_config_ring_when_within — slider label, rendered "ਇਸ ਦੂਰੀ ਦੇ ਅੰਦਰ ਵਜਾਓ".
- notif_foreground_title / notif_channel_* — "Station Alarm" (with space) kept in Latin as the product name; validator WARNs notif_foreground_title as identical to English (intentional).
Notes: avoided the apostrophe-like "’ਤੇ" spelling (written with ਤੱਕ / ਵੇਲੇ / ਦੌਰਾਨ instead) so no ASCII apostrophe or escaping is needed. Sentence-final danda "।" used. Units: km = ਕਿ.ਮੀ., min = ਮਿੰਟ, s = ਸਕਿੰਟ (full word, short enough).
Layout risks: card_action_cancel_rename, settings_ring_speaker_subtitle, settings_escalating_subtitle_format, battery_sheet_body, permission_location_body (longer than English).
