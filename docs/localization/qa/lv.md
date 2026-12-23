# Latvian (lv) — QA notes
Confidence: Medium   (clear, natural wording; Android Settings labels are from memory and a few phrases such as the slider label need native confirmation)
Register: formal "jūs" (plural/polite imperatives in sentences; infinitives on buttons and menu items)   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Atļaut visu laiku"; "Permissions" = "Atļaujas"; "Location" = "Atrašanās vieta"; "Settings" = "Iestatījumi"; "Notifications" = "Paziņojumi"; "Unrestricted" = "Bez ierobežojumiem"; battery exemption = "Akumulatora izņēmums". Alarm = "modinātājs" (wake-up alarm). Percent written without a space ("50%"). Quotation marks „…“ as requested.
Needs human review (key — why):
- permission_location_steps — exact Android labels ("Atļaut visu laiku", "Atļaujas", "Atrašanās vieta") must match the phone; the user follows this path to make the alarm work.
- permission_location_body — explains why background location is needed; confirm wording and the system label.
- alarm_config_ring_when_within ("Zvanīt, kad atlicis") — slider label, the distance value follows it.
- alarm_screen_arrived_at ("Ierašanās vieta") — label form chosen because the station name cannot be declined.
- settings_battery_exempt_yes/no — "Bez ierobežojumiem"/"Ierobežots" are best guesses for Android's battery labels.
- map_perimeter ("Zona") — "perimeter" rendered as "zone" for clarity.
Layout risks: permission_location_body, battery_sheet_body, settings_escalating_title, settings_ring_speaker_subtitle, notif_monitoring_count_format ("Uzraudzīto staciju skaits: %d...") are longer than English.
