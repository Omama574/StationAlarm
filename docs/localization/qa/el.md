# Greek (el) — QA notes
Confidence: Medium-High
Register: formal plural "σας" / polite imperatives (Πατήστε, Επιλέξτε)   Script/direction: Greek, LTR
Android terms used: "Settings" = "Ρυθμίσεις"; "Permissions" = "Άδειες"; "Location" = "Τοποθεσία"; "Allow all the time" = "Να επιτρέπεται συνεχώς" (unverified; could be "Να επιτρέπεται πάντα" on some versions); "Unrestricted" = "Χωρίς περιορισμούς"; "Restricted" = "Με περιορισμούς"; quotation marks « ». "Alarm" = "ξυπνητήρι" throughout.
Needs human review (key — why):
- permission_location_steps / permission_location_body — exact Android label for "Allow all the time" varies by Android version.
- settings_battery_exemption — "Εξαίρεση μπαταρίας" is descriptive; Android's own row is "Βελτιστοποίηση μπαταρίας".
- alarm_screen_dismiss / notif_alert_dismiss — "Διακοπή" (stop) chosen over "Απόρριψη" for clarity.
- card_alerts_within_format — "Ειδοποίηση εντός %s" (alert within).
- Seconds abbreviation "δευτ." and minutes "λ."/"λεπτά" used (no single-letter standard).
Layout risks: seconds labels ("15 δευτ."), settings_ring_speaker_title, settings_debug_logs ("Αρχεία καταγραφής αποσφαλμάτωσης"), notif_watchdog_default_body.
