# Thai (th) — QA notes
Confidence: Medium
Register: polite neutral "คุณ", no gendered particles (ครับ/ค่ะ) so the text works for any user   Script/direction: Thai, LTR
Android terms used: "Settings" = "การตั้งค่า"; "Permissions" = "สิทธิ์"; "Location" = "ตำแหน่ง"; "Allow all the time" = "อนุญาตตลอดเวลา"; "Notifications" = "การแจ้งเตือน"; "Unrestricted" = "ไม่จำกัด"; "Restricted" = "จำกัด"; battery optimisation = "การเพิ่มประสิทธิภาพแบตเตอรี่". "Alarm" (the app's alarm) = "นาฬิกาปลุก" / short form "ปลุก"; "notify" = "แจ้งเตือน". Units: กม. (km), นาที (min), วินาที (seconds, written out in full for slider labels).
Needs human review (key — why):
- permission_location_steps — Android Thai labels ("สิทธิ์" vs "การอนุญาต" / "ตัวจัดการสิทธิ์") vary by Android version and OEM.
- permission_location_body — long sentence; check natural flow and that "อนุญาตตลอดเวลา" matches the phone.
- alarm_screen_wake_up — "ตื่นได้แล้ว!" short and urgent, native reader may prefer another phrase.
- battery_sheet_body / settings_battery_exemption — "ยกเว้นการเพิ่มประสิทธิภาพแบตเตอรี่" is descriptive; verify against the real battery screen.
- card_alerts_within_format — "แจ้งเตือนเมื่ออยู่ในระยะ %s" depends on %s being a distance with its unit.
Layout risks: permission_location_body, battery_sheet_body, permission_notifications_body (Thai text is longer than English with no spaces for line-breaking); settings_ring_speaker_*, settings_escalating_subtitle_format; Thai uses "ๆ" as the repetition mark ("ค่อยๆ", "เร็วๆ") without a space, per common app style.
