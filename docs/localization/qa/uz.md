# Uzbek (uz) — QA notes
Confidence: Medium   (clear Latin-script Uzbek; several Android Settings labels and the "alarm" terminology need native confirmation)
Register: formal "siz" (e.g. "bosing", "tanlang", "oching"); buttons and menu items use the verbal-noun form ("Ochish", "Tozalash"), the usual app convention   Script/direction: Latin (Uzbekistan), LTR. oʻ/gʻ written with U+02BB; no tutuq belgisi (ʼ) needed.
Android terms used: "Allow all the time" = "Doim ruxsat berish" (could be "Har doim ruxsat berish" on some builds); "Permissions" = "Ruxsatlar"; "Location" = "Joylashuv"; "Settings" = "Sozlamalar"; "Notifications" = "Bildirishnomalar"; "Unrestricted" = "Cheklovsiz"; battery exemption = "Batareya istisnosi". Alarm = "budilnik" (standard everyday word; "uygʻotkich" is the literary alternative). Station = "bekat". Percent written "50% dan".
Needs human review (key — why):
- permission_location_steps — exact Android labels ("Doim ruxsat berish", "Ruxsatlar", "Joylashuv") must match the phone; the user follows this path to make the alarm work.
- permission_location_body — explains why background location is needed; confirm wording and system label.
- alarm_config_ring_when_within ("Quyidagi masofada jaranglasin") — slider label; approximate because Uzbek word order puts the value before the verb.
- alarm_screen_wake_up / alarm_screen_arrived_at — "Uygʻoning!" and "Yetib keldingiz:" are the full-screen alarm text.
- settings_battery_exempt_yes/no — "Cheklovsiz"/"Cheklangan" are best guesses for the Android battery labels.
- map_perimeter ("Hudud") — "perimeter" rendered as "area" for clarity.
Layout risks: permission_location_body, battery_sheet_body, settings_ring_speaker_title, settings_ring_speaker_subtitle, card_action_cancel_rename ("Nomni oʻzgartirishni bekor qilish") are longer than English. Minutes use "daq" instead of "min".
