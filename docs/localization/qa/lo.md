# Lao (lo) — QA notes
Confidence: Low-Medium (Lao is a lower-resource language for me; vocabulary is simple and literal, but spelling and idiom have not been checked by a native reader)
Register: neutral-polite (ທ່ານ "you", ກະລຸນາ "please"; Lao has no strict T-V split in UI text)   Script/direction: Lao script, LTR
Android terms used: "Settings" = "ການຕັ້ງຄ່າ"; "Permissions" = "ການອະນຸຍາດ"; "Location" = "ສະຖານທີ່"; "Allow all the time" = "ອະນຸຍາດຕະຫຼອດເວລາ"; "Notifications" = "ການແຈ້ງເຕືອນ"; "Unrestricted" = "ບໍ່ຈຳກັດ"; "Restricted" = "ຈຳກັດ". These are my best recollection of Android's Lao labels and were not verified on a Lao-locale phone.
Needs human review (key — why):
- permission_location_steps — the four labels must match the Lao Android Settings screens exactly (Permissions / Location / Allow all the time).
- permission_location_body — core explanation of why "Allow all the time" is needed; check natural wording.
- alarm_screen_wake_up / alarm_screen_dismiss / alarm_screen_press_button_hint — alarm-critical; "ປິດ" is used for "dismiss" (could be read as "close").
- battery_sheet_body, settings_battery_exemption — "battery exemption" has no exact Lao Settings label; paraphrased via "ບໍ່ຈຳກັດ" (Unrestricted).
- card_badge_ringing / alarm_config_ring_when_within — "ring" rendered as "ດັງ" (sounds).
- notif_channel_service / notif_channel_alerts / notif_foreground_title — "Station Alarm" (two words) translated descriptively as "ໂມງປຸກສະຖານີ", not kept as the brand.
- map_pin_dropped_default — "ໝຸດທີ່ປັກໄວ້" (pinned pin).
- Units: "ກມ" (km) and "ວິ" (s) are the CLDR/common short forms; minutes written in full as "ນາທີ" to avoid an uncertain abbreviation. "Android" and "Bluetooth"/"GPS" kept in Latin script.
Layout risks: Lao has no spaces between words, so wrapping is unpredictable; longest strings are permission_location_body, battery_sheet_body, permission_notifications_body, settings_ring_speaker_subtitle, settings_escalating_title. Lao glyphs with stacked vowel/tone marks need slightly more line height.
