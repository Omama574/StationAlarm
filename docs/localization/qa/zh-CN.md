# Chinese, Simplified (zh-CN) — QA notes
Confidence: High
Register: polite "您"   Script/direction: Simplified Chinese, LTR
Android terms used: "Settings" = "设置"; "Permissions" = "权限"; "Location" = "位置信息"; "Allow all the time" = "始终允许"; "Notifications" = "通知"; "Unrestricted" = "不受限制"; "Restricted" = "受限制". Battery setting named "电池优化豁免" (Android 12+ wording is "电池优化"; OEM skins vary, e.g. "忽略电池优化"). Dropped pin = "放置的图钉" (Google Maps wording).
Needs human review (key — why):
- permission_location_steps — labels must match the user's phone exactly; OEM skins (Xiaomi/Huawei/OPPO) may word "位置信息"/"始终允许" differently.
- permission_location_body — long sentence; check that it reads naturally and conveys "app closed / phone locked".
- battery_sheet_body / settings_battery_exemption — "电池优化豁免" is descriptive; verify against the real Android battery screen.
- alarm_screen_wake_up — "快醒醒！" chosen as short and urgent; native reader may prefer "该起床了！".
Layout risks: permission_location_body, battery_sheet_body, permission_notifications_body (long but Chinese is compact, so shorter than English). "公里" used for km (standard Chinese word), so slightly different from the Latin "km".
