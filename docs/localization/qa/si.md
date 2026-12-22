# Sinhala (si) — QA notes
Confidence: Medium-Low (grammatical and understandable, but Sinhala UI vocabulary for system settings and the choice of loanwords should be checked by a native reader)
Register: polite written Sinhala ("ඔබ", imperatives in -න්න form; "-ා ඇත" for statements)   Script/direction: Sinhala, LTR
Android terms used: Settings = "සැකසීම්"; Permissions = "අවසර"; Location = "ස්ථානය"; Allow all the time = "සැම විටම ඉඩ දෙන්න"; Notifications = "දැනුම්දීම්"; Unrestricted = "සීමා රහිත" / Restricted = "සීමිත"; battery optimisation = "බැටරි ප්‍රශස්තිකරණය"; battery exemption label = "බැටරි නිදහස් කිරීම" (descriptive, not an Android label).
Vocabulary decisions: alarm = "එලාම්" (everyday loanword, as in Sri Lankan usage); station = "දුම්රියපළ" (railway station); destination = "ගමනාන්තය"; your stop = "නැවතුම්පළ"; ring = "නාද වේ"; alert/notify = "දැනුම් දෙයි / දැනුම්දීම"; km = "කි.මී."; seconds/minutes written in full ("තත්පර", "මිනිත්තු") before the number, the usual Sinhala order.
Needs human review (key — why):
- permission_location_steps — exact labels on Sinhala Android ("අවසර", "ස්ථානය", "සැම විටම ඉඩ දෙන්න" vs. "සෑම විටම ..."); alarm-critical.
- permission_location_body — same "Allow all the time" label; alarm-critical.
- battery_sheet_body / settings_battery_exemption — "බැටරි ප්‍රශස්තිකරණයෙන් නිදහස් කිරීම" is a descriptive rendering; Android Sinhala may use another label.
- alarm_config_ring_when_within — "දුර ඇතුළත නාද කරන්න" (ring within the distance); Sinhala puts the value before the verb, so check it against the slider layout.
- tab_alarms / "එලාම්" and "දුම්රියපළ" — loanword vs. native word choices.
- notif_channel_service / notif_channel_alerts / notif_foreground_title — source says "Station Alarm" (two words); rendered with the brand token "StationAlarm" so it matches the app name.
- Conjuncts (rakaransaya/yansaya) are written with ZWJ (U+200D), which is required Sinhala orthography, not a direction mark; please confirm they render correctly on a device ("දුම්රිය" correctly has no ZWJ).
Layout risks: permission_location_body, battery_sheet_body, settings_escalating_subtitle_format, home_hint_type_more, card_action_cancel_rename (Sinhala runs noticeably longer than English).
Digits are ASCII as the brief says for ar/fa/ur; kept ASCII here as well. "50%" followed by the suffix "ට" is kept with the percent sign right after the number.
