# Finnish (fi) — QA notes
Confidence: Medium
Register: neutral polite imperative / impersonal (standard for Finnish apps; no "te" forms)   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Salli aina"; "Permissions" = "Käyttöoikeudet"; "Location" = "Sijainti"; "Settings" = "Asetukset"; notifications = "ilmoitukset"; "Unrestricted" = "Rajoittamaton"; battery exemption = "akun optimoinnin poikkeus" (Android's "Akun optimointi"; newer versions say "Akunkäytön optimointi"). Quotation marks are ”…”.
Needs human review (key — why):
- permission_location_steps — Android path labels (Käyttöoikeudet / Sijainti / Salli aina) vary by Android version and OEM skin.
- battery_sheet_body / settings_battery_exemption — exact Android Finnish label for the battery setting differs between versions.
- tab_alarms / card_badge_alarm / alarm_config_default_name — "Herätys" (wake-up alarm) chosen over "Hälytys" (alert) to match the glossary; native check welcome.
- alarm_screen_dismiss / notif_alert_dismiss — "Sammuta" used for "Dismiss" (clearer than Clock's "Hylkää").
- alarm_config_ring_when_within — "Herätys soi, kun matkaa on alle" is followed by a distance value in the UI; check it reads naturally with the slider value.
- permission_notifications_body — "pysäkkisi voi mennä ohi" is a free rendering of "you'll miss your stop".
Layout risks: Finnish compounds are long: "Aloita hiljaa, voimistu täyteen äänenvoimakkuuteen", permission_location_body, battery_sheet_body, "Herätys soi, kun matkaa on alle", "Uudelleenkäynnistys tarvitaan" (notification title). StationAlarm is used as "StationAlarm-sovellus" where a Finnish case ending would otherwise attach to the brand. The 2 WARN-identical strings are "1 min" and "15 min" (the Finnish abbreviation is also "min").
