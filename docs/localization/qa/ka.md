# Georgian (ka) — QA notes
Confidence: Medium (grammar and vocabulary are good; the Android Settings labels and a few idiom choices are unverified, and Georgian verb agreement is intricate)
Register: formal/polite "თქვენ" (plural -თ endings, e.g. შეეხეთ, აირჩიეთ); buttons use verbal nouns (გაუქმება, გახსნა) as Android does.   Script/direction: Georgian (Mkhedruli), LTR
Android terms used: "Settings" = "პარამეტრები"; "Permissions" = "ნებართვები"; "Location" = "მდებარეობა"; "Allow all the time" = "ყოველთვის დაშვება"; "Notifications" = "შეტყობინებები"; "Unrestricted" = "შეუზღუდავი"; "Restricted" = "შეზღუდული". Recalled from Android's Georgian Settings, not verified on a device. Georgian quotation marks „ “ used around labels.
Needs human review (key — why):
- permission_location_steps — labels must match the Georgian phone's Settings screens exactly (especially "ყოველთვის დაშვება").
- permission_location_body — sentence uses passive "მაღვიძარა ჩაირთოს" for "sound the alarm"; check naturalness.
- volume_low_body — "რათა მაღვიძარამ აუცილებლად გაგაღვიძოთ": subjunctive with ergative subject and polite -თ object marker; native check of verb agreement requested.
- alarm_screen_wake_up / alarm_screen_dismiss — "გაიღვიძეთ!" and "გამორთვა" (turn off).
- card_badge_ringing / alarm_config_ring_when_within — "რეკავს" / "დარეკოს ამ მანძილზე" for "ring"; label order relies on the slider value following it.
- battery_sheet_body / settings_battery_exemption — "battery exemption" paraphrased as "ბატარეის შეზღუდვის მოხსნა" (removing the battery restriction).
- card_alerts_within_format — rewritten as "გაფრთხილება %s მანძილზე" ("alert at %s distance") to avoid case suffixes on %s.
- home_remove_body_format, notif_audio_failure_body_format — reworded with "…: %s" / "(%s)" so no Georgian suffix is attached to a placeholder.
- notif_channel_* / notif_foreground_title — "Station Alarm" translated descriptively as "სადგურის მაღვიძარა".
- Brand + suffix: "StationAlarm-ს / -ის" uses a hyphen before the case ending; "Android-მა" likewise.
Layout risks: Georgian runs roughly 20-40% longer than English. Watch buttons (volume_low_increase, battery_sheet_skip, settings_alarm_sound_reset), settings_ring_speaker_title, battery_sheet_body, permission_location_body. Units: კმ (km), წმ (s), წთ (min) are the standard Georgian short forms.
