# Chinese, Traditional (zh-TW) — QA notes
Confidence: High
Register: polite "您"   Script/direction: Traditional Chinese (Taiwan), LTR
Android terms used: "Settings" = "設定"; "Permissions" = "權限"; "Location" = "位置"; "Allow all the time" = "一律允許"; "Notifications" = "通知"; "Unrestricted" = "不受限制"; "Restricted" = "受限制". Battery setting named "電池最佳化豁免" (Android zh-TW uses "電池最佳化"). Dropped pin = "已放置的大頭針". Taiwan vocabulary throughout (應用程式, 震動, 喇叭, 網路, 記錄, 偵錯, 鈴聲, 本機, 公里).
Needs human review (key — why):
- permission_location_steps — "位置" vs "位置資訊" depends on Android version / OEM; "一律允許" is the standard Android zh-TW label.
- permission_location_body — long sentence; check natural flow.
- battery_sheet_body / settings_battery_exemption — "電池最佳化豁免" is descriptive; verify against the real battery screen.
- alarm_screen_wake_up — "快醒醒！" is short and urgent; native reader may prefer "該起床了！".
Layout risks: permission_location_body, battery_sheet_body, permission_notifications_body (long, but Chinese is compact). "公里" used for km instead of Latin "km". Dashes are single "—" with spaces (Taiwan typography varies).
