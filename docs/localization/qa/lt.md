# Lithuanian (lt) — QA notes
Confidence: Medium   (natural, clear wording; a few Android Settings labels and the "ring when within" slider label are unverified against a real Lithuanian phone)
Register: formal "jūs" (plural imperatives in sentences; infinitives on buttons and menu items)   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Leisti visą laiką"; "Permissions" = "Leidimai"; "Location" = "Vietovė"; "Settings" = "Nustatymai"; "Notifications" = "Pranešimai"; "Unrestricted" = "Neapribota"; battery exemption = "Akumuliatoriaus optimizavimo išimtis". Alarm = "žadintuvas" (wake-up alarm). Percent written with a space ("50 %") per Lithuanian norm.
Needs human review (key — why):
- permission_location_steps — exact Android labels ("Leisti visą laiką", "Leidimai", "Vietovė") must match the phone; the user follows this path to make the alarm work.
- permission_location_body — long explanation; confirm it reads clearly and that "Leisti visą laiką" matches the system label.
- alarm_config_ring_when_within ("Skambėti likus") — slider label, value follows; "likus 5 km" depends on how the UI places the value.
- alarm_screen_arrived_at ("Atvykimo vieta") — used as a label because the station name cannot be declined after "Atvykote į".
- settings_battery_exempt_yes/no — "Neapribota"/"Apribota" are my best guess for Android's battery-usage labels.
- map_perimeter ("Zona") — "perimeter" rendered as "zone" for clarity.
Layout risks: settings_battery_exemption ("Akumuliatoriaus optimizavimo išimtis"), settings_escalating_title, permission_location_body, battery_sheet_body, settings_ring_speaker_subtitle are noticeably longer than English.
