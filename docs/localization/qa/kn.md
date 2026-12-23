# Kannada (kn) — QA notes
Confidence: Medium
Register: polite imperative (-ಿ / -ಇರಿ forms: ಟ್ಯಾಪ್ ಮಾಡಿ, ತೆರೆಯಿರಿ), "ನೀವು"   Script/direction: Kannada, LTR
Android terms used: "Settings" = "ಸೆಟ್ಟಿಂಗ್‌ಗಳು", "Permissions" = "ಅನುಮತಿಗಳು", "Location" = "ಸ್ಥಳ", "Allow all the time" = "ಎಲ್ಲಾ ಸಮಯದಲ್ಲೂ ಅನುಮತಿಸಿ", "Notifications" = "ಅಧಿಸೂಚನೆಗಳು", "Unrestricted" = "ನಿರ್ಬಂಧರಹಿತ" (this last one and "Allow all the time" are from memory of Android's wording and are the least certain). "battery exemption" rendered as "ಬ್ಯಾಟರಿ ವಿನಾಯಿತಿ" (not Android's own "battery optimisation" label, because the source says exemption).
Needs human review (key — why):
- permission_location_steps — the exact Android Settings labels (esp. "ಎಲ್ಲಾ ಸಮಯದಲ್ಲೂ ಅನುಮತಿಸಿ" and "ಅನುಮತಿಗಳು") must match the user's phone; check on a Kannada-locale device.
- alarm_screen_wake_up / alarm_screen_dismiss — alarm-critical; "ಎದ್ದೇಳಿ!" and "ನಿಲ್ಲಿಸಿ" chosen as the clearest everyday words.
- battery_sheet_body, settings_battery_exempt_yes/no — "ವಿನಾಯಿತಿ" / "ನಿರ್ಬಂಧರಹಿತ" vs the real Android battery screen wording.
- alarm_config_ring_when_within — label for a distance slider ("Ring when within"); rendered as "ಈ ಅಂತರದೊಳಗೆ ಮೊಳಗಿಸಿ".
- notif_channel_* / notif_foreground_title — "Station Alarm" (with space) left in Latin as the product name, so validator WARNs notif_foreground_title as identical to English (intentional).
Notes: ZWNJ (U+200C) is used in loanwords such as ಸೆಟ್ಟಿಂಗ್‌ಗಳು, ಅಪ್‌ಡೇಟ್, ಹೆಡ್‌ಫೋನ್, ಲಾಗ್‌ಗಳು to avoid wrong conjuncts (26 occurrences); keep them if the file is re-saved. Units: km = ಕಿಮೀ, min = ನಿಮಿ, s = ಸೆ.
Layout risks: card_action_cancel_rename, settings_ring_speaker_title, settings_escalating_title, battery_sheet_body (Kannada runs longer than English; buttons "ಸೆಟ್ಟಿಂಗ್‌ಗಳನ್ನು ತೆರೆಯಿರಿ" / "ಸದ್ಯಕ್ಕೆ ಬಿಟ್ಟುಬಿಡಿ" are notably longer than the English).
