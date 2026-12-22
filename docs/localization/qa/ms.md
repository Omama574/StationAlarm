# Malay (ms) — QA notes
Confidence: High
Register: polite neutral "anda" (formal)   Script/direction: Latin, LTR
Android terms used: "Settings" = "Tetapan"; "Permissions" = "Kebenaran"; "Location" = "Lokasi"; "Allow all the time" = "Benarkan sepanjang masa"; "Notifications" = "Pemberitahuan"; "Unrestricted" = "Tidak terhad"; "Restricted" = "Terhad"; battery optimisation = "pengoptimuman bateri". App = "apl" (Malaysian standard). Alarm = "penggera", ring = "berbunyi", notify = "Beritahu".
WARN lines reviewed (all intentional, same word in Malay): nav_menu "Menu", card_action_edit "Edit", map_perimeter "Perimeter", settings_alarm_duration_min "1 min", settings_alarm_duration_max "15 min".
Needs human review (key — why):
- permission_location_steps — confirm the exact Android labels on a Malaysian-locale phone ("Kebenaran", "Lokasi", "Benarkan sepanjang masa").
- settings_distance_miles — "Batu (mil)" chosen because "batu" alone also means "stone"; a native may prefer just "Batu" or "Mil".
- settings_battery_exemption / battery_sheet_body — "Pengecualian bateri" / "pengecualian pengoptimuman bateri" is descriptive; verify against the real battery screen.
- alarm_screen_dismiss — "Matikan" (switch off) used for dismiss.
Layout risks: permission_location_body, battery_sheet_body, settings_ring_speaker_title (longer than English, roughly +20%); alarm_config_ring_when_within.
