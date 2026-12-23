# Odia (or) — QA notes
Confidence: Medium-Low
Register: polite "-ନ୍ତୁ" imperative (କରନ୍ତୁ, ବାଛନ୍ତୁ), "ଆପଣ"   Script/direction: Odia (Oriya), LTR
Android terms used: "Settings" = "ସେଟିଂସ୍", "Permissions" = "ଅନୁମତିଗୁଡ଼ିକ", "Location" = "ଲୋକେସନ୍", "Allow all the time" = "ସବୁବେଳେ ଅନୁମତି ଦିଅନ୍ତୁ", "Notifications" = "ବିଜ୍ଞପ୍ତି"; "Unrestricted" shown as "ପ୍ରତିବନ୍ଧ ନାହିଁ" (descriptive, Android's exact label not verified); "battery exemption" = "ବ୍ୟାଟେରୀ ଛାଡ଼". Odia Android labels are from memory and are the least certain part of this file.
Needs human review (key — why):
- permission_location_steps / permission_location_body — "ଅନୁମତିଗୁଡ଼ିକ", "ଲୋକେସନ୍", "ସବୁବେଳେ ଅନୁମତି ଦିଅନ୍ତୁ" must match a real Odia-locale phone's Settings.
- alarm_screen_wake_up / alarm_screen_dismiss / alarm_screen_arrived_at — alarm-critical; "ଉଠନ୍ତୁ!", "ବନ୍ଦ କରନ୍ତୁ", "ଆପଣ ପହଞ୍ଚିଲେ" (destination name appears below it).
- battery_sheet_body, settings_battery_exemption, settings_battery_exempt_yes/no — "ଛାଡ଼" / "ପ୍ରତିବନ୍ଧ" wording vs Android's real battery screen.
- alarm_config_ring_when_within — slider label, rendered "ଏହି ଦୂରତା ଭିତରେ ବଜାନ୍ତୁ".
- notif_monitoring_count_format — "%dଟି ଷ୍ଟେସନ୍ ..." uses the Odia counter "ଟି" directly after the placeholder.
- notif_foreground_title / notif_channel_* — "Station Alarm" (with space) kept in Latin as the product name; validator WARNs notif_foreground_title as identical to English (intentional).
Notes: ZWNJ (U+200C) used twice (ଆପ୍‌କୁ, ମୋଡ୍‌ରେ in battery_sheet_body) to prevent unwanted conjuncts; other places were rephrased to avoid needing it. Danda "।" ends sentences. Units: km = କିମି, min = ମିନିଟ୍, s = ସେକେଣ୍ଡ (full word). Loanwords kept where spoken: ଆଲାର୍ମ, ଷ୍ଟେସନ୍, ଭଲ୍ୟୁମ୍, ଆପ୍, ବ୍ଲୁଟୁଥ୍, GPS.
Layout risks: card_action_cancel_rename, settings_escalating_title, settings_ring_speaker_subtitle, permission_location_body, battery_sheet_body (all notably longer than English).
