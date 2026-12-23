# Azerbaijani (az) — QA notes
Confidence: Medium   (readable and consistent; terminology choice for "alarm" and several Android labels need native confirmation)
Register: formal "siz" in sentences (e.g. "toxunun", "seçin"); buttons use the short imperative form Android's own Azerbaijani UI uses ("Ləğv et", "Sil")   Script/direction: Latin (Azerbaijan), LTR
Android terms used: "Allow all the time" = "Həmişə icazə ver"; "Permissions" = "İcazələr"; "Location" = "Məkan"; "Settings" = "Ayarlar"; "Notifications" = "Bildirişlər"; "Unrestricted" = "Məhdudiyyətsiz"; battery exemption = "Batareya istisnası". Alarm = "siqnal" (alternative "zəngli saat"). Percent written without a space and without a leading sign ("50%-dən").
Needs human review (key — why):
- permission_location_steps — exact Android labels ("Həmişə icazə ver", "İcazələr", "Məkan") must match the phone; the user follows this path to make the alarm work.
- permission_location_body — explains why background location is needed; confirm wording.
- alarm_screen_wake_up / alarm_screen_arrived_at — "Oyanın!" and "Çatdınız:" are the full-screen alarm text.
- alarm_config_ring_when_within ("Bu məsafədə çal") — slider label; "at/within this distance" is approximate because Azerbaijani word order puts the value before the verb.
- Terminology: "siqnal" was chosen for "alarm" (short, common in phone UIs); "zəngli saat" is the alternative. A native should confirm.
- settings_battery_exempt_yes/no — "Məhdudiyyətsiz"/"Məhdud" are best guesses for the Android battery labels.
- map_perimeter ("Zona") — "perimeter" rendered as "zone" for clarity.
Layout risks: permission_location_body, battery_sheet_body, notif_watchdog_default_body, settings_escalating_subtitle_format and settings_ring_speaker_subtitle are longer than English. Seconds use "san" (3 letters) instead of "s".
