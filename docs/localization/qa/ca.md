# Catalan (ca) — QA notes
Confidence: High   (standard Catalan; the Android Settings labels are well known; a few register choices are stylistic)
Register: formal "vostè" (formal imperatives/subjunctives such as "Toqui", "Seleccioni", "Triï" in sentences; neutral infinitives on buttons and menu items). Note: Android's own Catalan UI usually addresses the user informally ("tu"); switch if the product prefers that.   Script/direction: Latin, LTR
Android terms used: "Allow all the time" = "Permet sempre"; "Permissions" = "Permisos"; "Location" = "Ubicació"; "Settings" = "Configuració"; "Notifications" = "Notificacions"; "Unrestricted" = "Sense restriccions"; battery = "optimització de la bateria". Alarm = "alarma". Percent written with a space ("50 %") per Catalan norm. Quotation marks «…» as requested.
Needs human review (key — why):
- permission_location_steps — confirm "Permet sempre" / "Permisos" / "Ubicació" match the phone's current Android version.
- permission_location_body — "l’alarma soni i el desperti" uses the generic masculine object pronoun.
- volume_low_body — same generic masculine "el desperti".
- alarm_screen_wake_up ("Desperti’s!") — formal imperative; a native may prefer "Desperti!" or the informal "Desperta!".
- notif_boot_restart_body ("Obri StationAlarm…") — formal imperative "obri" is correct but sounds formal/dated to some speakers.
- settings_battery_exemption ("Excepció de bateria") — short form of "excepció a l’optimització de la bateria".
Layout risks: permission_location_body, battery_sheet_body, settings_ring_speaker_subtitle, settings_escalating_title, card_action_cancel_rename ("Cancel·lar el canvi de nom") are longer than English.
