# Zulu (zu) — QA notes
Confidence: Low   (readable, grammatically careful Zulu, but noun-class agreement, loanword spelling and the exact Android Settings labels are not verified by a native speaker; a native reviewer is strongly recommended before release)
Register: polite/neutral second person singular, imperatives for buttons   Script/direction: Latin, LTR
Android terms used (from memory, unverified): "Settings" = "Izilungiselelo"; "Permissions" = "Izimvume"; "Location" = "Indawo"; "Allow all the time" = "Vumela ngaso sonke isikhathi"; "Notifications" = "Izaziso"; battery "Unrestricted" = "Akukhawulelwe" / "Restricted" = "Kukhawulelwe"; "System default" = "Okuzenzakalelayo kwesistimu". "Alarm" is the borrowed form "i-alamu" (plural "ama-alamu"), "app" = "i-app", "GPS" = "i-GPS". Quotation marks used: “ ”.
Validator: PASS. 1 WARN line left (listing 3 strings), all intentional: settings_alarm_duration_min / settings_alarm_duration_max ("1 min" / "15 min" — no standard Zulu short form for minutes, Latin abbreviation kept; seconds written "s" with a space) and notif_foreground_title ("Station Alarm", the spaced product name).
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Zulu Android labels "Izimvume", "Indawo", "Vumela ngaso sonke isikhathi" are the single most alarm-critical item; the user must find these on the phone. Verify on a Zulu-language handset.
- settings_battery_exempt_yes / settings_battery_exempt_no / settings_battery_exemption / battery_sheet_body — "imikhawulo yebhethri" (battery restrictions) and "Akukhawulelwe" for "Unrestricted" are guesses at Android's wording.
- alarm_config_channel_vibrate — "Dlidliza" for "Vibrate"; the verb Android uses may differ.
- alarm_screen_dismiss / notif_alert_dismiss — "Misa" (stop) for dismissing the ringing alarm.
- alarm_screen_wake_up — "Vuka!" (wake up) imperative.
- home_empty_body — "kumephu" (locative of the loanword "imephu") may need "emephini"/"kwimephu" depending on orthography.
- alarm_config_ring_when_within — "Khala uma ungaphakathi" is left open-ended like the English "Ring when within"; the following distance value may read slightly abrupt.
- card_alerts_within_format / settings_escalating_subtitle_format / notif_watchdog_body_format — numeral/measure concord ("kuka-%s", "esingu-%d s", "%d min edlule") assumes the substituted values are plain numbers with units.
- notif_monitoring_count_format / notif_alarm_ringing_count_format — rephrased as "Iziteshi ...: %d" to avoid the "station(s)" trick.
- nav_rate_us — "Sinikeze Izinga" (give us a rating).
Layout risks: Zulu is agglutinative and noticeably longer than English. Likely overflow on buttons/titles: permission_location_title, volume_low_increase, card_action_cancel_rename, alarm_config_reminder_label, settings_escalating_title, settings_battery_exemption, settings_battery_exempt_yes/no, settings_ring_speaker_subtitle, battery_sheet_body, permission_location_body, permission_notifications_body, force_update_body.
