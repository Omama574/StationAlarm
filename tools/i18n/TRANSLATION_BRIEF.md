# StationAlarm — translation brief (give this to every translator, human or AI)

## The product
StationAlarm is an Android app that **wakes a sleeping or distracted traveller before their train/bus/place is reached**:
the user picks a destination station (or drops a pin on a map), chooses an alert distance, and the phone sounds an alarm
when they get near. A wrong or unclear translation can make someone miss their stop, so **clarity beats elegance**.
Users are ordinary adults (many travel long distance by train, often at night). Tone: calm, direct, friendly, never slangy.

## What you produce
For every language assigned to you, one Android resource file plus a QA note:

    <OUT>/<resdir>/strings.xml     the translation (UTF-8, NO byte-order mark, LF line endings)
    <OUT>/<resdir>/QA.md           your review notes (format below)

`<OUT>` and the list of `(language, BCP-47 tag, resdir, .NET script block)` are in your task prompt.
Translate **every** `<string>` in the source file — all 180, same `name` attributes, same order. No key may be added,
dropped, renamed or merged. Do not translate the keys. Comments are optional (copy none or all; they are ignored).

Start each file with exactly this skeleton (keep the header comment, put your language name in it):

    <resources>
        <!-- <Language name> (<tag>) — machine translation, pending native-speaker review -->
        <string name="app_name">StationAlarm</string>
        ...
    </resources>

## Hard technical rules (the validator enforces these; the app will not build if they are broken)
1. **Format placeholders are code.** Keep `%s`, `%d`, `%1$s`, `%2$s`, `%1$d`, `%2$d` exactly as written, the same number
   of each. In strings that already have numbered placeholders (`%1$s … %2$s`) you MAY reorder them to suit grammar.
   Strings with a single `%s`/`%d` keep it once. `%ds` means `%d` followed by the letter s ("seconds"); localise the
   letter after the placeholder, never the placeholder.
2. **A literal percent sign stays directly AFTER the number**: `50%`. Never write `%50` and never `%%`. If your language
   normally writes it with a space (`50 %`) use a normal or non-breaking space before the `%`.
3. **Escape for Android:** an apostrophe must be written `\'` (or use the typographic ’ which needs no escape and is
   preferred where the language uses it). A double quote inside text must be `\"` — but prefer your language's own
   typographic quotes (“ ” „ “ « » 「 」) which need no escape. **Never put a raw ASCII `'` or `"` in the text.**
   `&` must be `&amp;`, `<` must be `&lt;`. A string must not start with `@` or `?`.
4. **Keep `\n`** (backslash + n, two characters) exactly as many times as the source has it, in the same role (line
   break). Never type a real line break inside a string. No other backslash escapes except `\'`, `\"`, `\\`, `\@`, `\?`, `\u….`.
5. **Brand and technical tokens stay verbatim, in Latin script:** `StationAlarm`, `LocationIQ.com`, the URL
   `https://play.google.com/store/apps/details?id=%s`, `GPS`, `Wi-Fi` if present. `app_name` and `share_app_subject`
   are always exactly `StationAlarm`.
6. Keep these symbols as they are: `•` `…` `—` `⚠` `♥` `©` `·`. Keep "…" as the single character, not three dots.
   Keep the digits as ASCII digits (0-9) — Android localises number *formatting* itself.
7. Output encoding: UTF-8, no BOM. Write the file with the Write tool (not echo/redirects in a shell, which can corrupt
   non-Latin text on Windows).

## Style rules
- **Register:** polite/formal "you" where the language has one (vous, Sie, usted, siz, 당신 → 합쇼/해요체 polite, です/ます,
  Вы, etc.). Consistent across all strings.
- **Buttons and menu items** are short imperatives or noun phrases in the form native apps use; keep them short.
  Title-case vs sentence-case: follow the language's convention (do not force English Title Case).
- **Length:** UI space is tight (buttons, a notification title). Prefer the shorter natural phrasing when two are equal.
- **Do not transliterate English** when a normal native word exists. Use the established loanword only where native
  speakers really use it (e.g. "GPS", "Wi-Fi", often "Bluetooth").
- **Android system terms** (the permission steps, battery settings, "Allow all the time", "Permissions", "Location",
  "Settings", "Notifications", "Unrestricted") must use the wording of **Android's own Settings app in that language**,
  because the user has to find those exact labels on their phone. If unsure of the exact label, use the most common
  one and say so in QA.md.
- **Right-to-left languages (Arabic, Persian, Urdu, Hebrew):** write naturally; do NOT insert direction-control
  characters (U+200E/U+200F/U+202A-202E) unless a string would visibly misplace punctuation or the brand name — and then
  list those strings in QA.md. Keep `StationAlarm` and numbers as they are; Android's bidi algorithm handles them.
- **No English leftovers:** every user-visible word is translated except the tokens in rule 5. Unit abbreviations
  (`km`, `min`, `s`) use the language's normal abbreviation (e.g. `мин`, `分`, `นาที`); if the language has no standard
  short form keep the Latin one and say so.

## Glossary (use these meanings consistently in every string)
| English | Meaning / how to translate |
|---|---|
| alarm | the wake-up alarm that rings loudly (not "alert"/"warning") |
| ring / ringing | the alarm *sounds* ("Ring when within 5 km" = the alarm sounds when you are within 5 km) |
| notify (badge/option) | a quiet notification only, no loud alarm |
| station | railway/train station (also used for a bus stop or any chosen place) |
| destination / your stop | where the user gets off |
| alert distance | how far from the destination the alarm should start |
| perimeter / alert radius | the circle drawn around the destination on the map |
| dropped pin | a marker the user placed on the map |
| location | the phone's GPS position / the Android "Location" setting |
| GPS fix (as in "last fix 5m ago") | a successful GPS position reading; `%dm` there = minutes |
| paused / re-arm | paused = switched off for now; re-arm = switch on / set up again |
| ramp / escalating volume | the alarm starts quiet and gets louder over some seconds |
| audio routing | which speaker/headphones the sound plays through |
| battery exemption / unrestricted | Android's "battery optimisation" setting (use Android's own wording) |
| dismiss | stop the ringing alarm |
| debug logs | diagnostic log files the user can share with support |

## Per-string context
- `permission_location_steps`: four bullet lines (`•`, separated by `\n`) that mirror the real Android Settings path
  (Settings → Permissions → Location → Allow all the time). Match Android's labels. `'Settings'` etc. are quoted — use
  your language's quotation marks, escaped per rule 3.
- `permission_location_body`: explains why "Allow all the time" is needed (alarm must work with the app closed/phone locked).
- `battery_sheet_body`: "Without a battery exemption, Android can put StationAlarm to sleep" = Android's background restriction.
- `card_reminder_format`: the user's own reminder note shown in quotation marks → use your language's quotation marks
  around `%s` (never ASCII quotes).
- `time_today_format` / `time_yesterday_format`: `%s` is a clock time like 14:30 → "Today 14:30".
- `notif_alert_title_format`: shown as a notification title when the destination is reached, e.g. "Station Reached: Chennai".
- `notif_watchdog_*`: "Searching for GPS…" notification while the phone has no position; "last fix %dm ago" = minutes.
- `notif_nearest_format`: `%1$s` = station name, `%2$s` = distance (a number like 12.5) followed by km (in the source text).
- `notif_monitoring_count_format`, `notif_alarm_ringing_count_format`: `%d` is a count. The source writes "station(s)"; in
  languages where that bracket trick is awkward, use a natural plural-neutral phrasing (the count is always shown).
- `alarm_screen_wake_up`: full-screen text when the alarm rings — short and urgent, imperative.
- `alarm_screen_press_button_hint`: "physical button" = a hardware button (volume/power).
- `map_hint_railway_station`: "India · Railway Station" — translate both words ("India" in your language), keep the `·`.
- `about_made_with_love`: warm, short, keeps the `♥`.
- `settings_language_system`: "System default" (the phone's own language setting). `settings_language_more_coming` is a footer note.
- `common_open_settings` / `battery_sheet_open`: "Open Settings" — opens Android's settings screen.
- `settings_ramp_15s`, `settings_ramp_60s`, `settings_alarm_duration_min/max`: slider end labels ("15s", "60s", "1 min", "15 min").

## Self-check loop (mandatory)
After writing each file run the validator and fix every FAIL until it prints `RESULT: PASS`:

    powershell.exe -NoProfile -ExecutionPolicy Bypass -File "<VALIDATOR>" -Source "<SOURCE>" -Target "<OUT>\<resdir>\strings.xml" -Script <ScriptBlock>

(`-Script` is the .NET Unicode block for your language; omit it for Latin-script languages.) WARN lines about strings
identical to English: re-read each one and fix it unless the English word is genuinely the normal word in your language.
Do not finish a language until it PASSes.

## QA.md format (one per language, short)
    # <Language> (<tag>) — QA notes
    Confidence: High | Medium | Low   (your honest estimate of native-reader quality; Low is fine and useful)
    Register: <e.g. formal "Sie">   Script/direction: <e.g. Arabic, RTL>
    Android terms used: <the Android Settings labels you assumed, e.g. "Allow all the time" = "Zawsze zezwalaj">
    Needs human review (key — why): <list the strings you are least sure about; at least the 3 most alarm-critical ones if confidence < High>
    Layout risks: <strings that may be much longer than English>

## Boundaries
Work only inside `<OUT>` (read the source and rules files, write your output). Do not touch the Git repository, do not
run Gradle/adb, do not install anything, do not edit the source file or the validator. If a language is too uncertain,
still deliver your best faithful translation and say so in QA.md — never leave strings in English to "stay safe".
