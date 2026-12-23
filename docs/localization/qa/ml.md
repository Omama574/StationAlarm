# Malayalam (ml) — QA notes
Confidence: Medium
Register: polite "-ക" imperative (ടാപ്പ് ചെയ്യുക, തുറക്കുക), neutral address   Script/direction: Malayalam, LTR
Android terms used: "Settings" = "ക്രമീകരണം", "Permissions" = "അനുമതികൾ", "Location" = "ലൊക്കേഷൻ", "Allow all the time" = "എല്ലായ്‌പ്പോഴും അനുവദിക്കുക", "Notifications" = "അറിയിപ്പുകൾ"; "Unrestricted" shown as "നിയന്ത്രണമില്ല" (descriptive, not verified against Android's exact label); "battery exemption" = "ബാറ്ററി ഇളവ്".
Needs human review (key — why):
- permission_location_steps / permission_location_body — "എല്ലായ്‌പ്പോഴും അനുവദിക്കുക" and "അനുമതികൾ" must match the phone's Settings labels exactly.
- alarm_screen_wake_up / alarm_screen_dismiss — alarm-critical; "ഉണരൂ!" and "നിർത്തുക" chosen as clearest everyday words.
- battery_sheet_body, settings_battery_exemption, settings_battery_exempt_yes/no — "ഇളവ്" and "നിയന്ത്രണമില്ല/ഉണ്ട്" vs Android's real battery-screen wording (Android uses "ബാറ്ററി ഒപ്റ്റിമൈസേഷൻ" / "നിയന്ത്രിക്കാത്തത്" style labels).
- alarm_config_ring_when_within — slider label ("Ring when within"), rendered "ഈ ദൂരത്തിനുള്ളിൽ മുഴക്കുക".
- notif_foreground_title / notif_channel_* — "Station Alarm" (with space) kept in Latin as the product name; validator WARNs notif_foreground_title as identical to English (intentional).
Notes: ZWNJ (U+200C) is used in എല്ലായ്‌പ്പോഴും, ആക്‌സസ്, ലാൻഡ്‌മാർക്ക്, റിംഗ്‌ടോണുകൾ, ഔട്ട്‌പുട്ട്, ഹെഡ്‌ഫോൺ (8 occurrences); keep them. Units: km = കി.മീ, min = മിനിറ്റ്, s = സെ. Suffixes on Latin names use a hyphen (StationAlarm-നെ).
Layout risks: Malayalam is much longer than English in buttons/badges: card_badge_paused ("താൽക്കാലികമായി നിർത്തി"), card_action_cancel_rename, settings_ring_speaker_title, alarm_screen_press_button_hint, battery_sheet_body.
