# Localization

StationAlarm ships in **69 languages**: English (the source) plus 68 translations. This page describes how that works, how to add or change a language, how quality is controlled, and what is **not** verified yet.

## How it works

| Piece | Where |
|---|---|
| English source strings (the only file developers edit) | `app/src/main/res/values/strings.xml` |
| One translation per language | `app/src/main/res/values-<qualifier>/strings.xml` (e.g. `values-pt-rBR`, `values-zh-rTW`) |
| Language names, each in its **own** language (autonyms, not translated) | `app/src/main/res/values/language_names.xml` (`translatable="false"`) |
| Languages offered by Android 13+ *Settings > Apps > StationAlarm > Language* | `app/src/main/res/xml/locales_config.xml` |
| Languages offered by the in-app picker (*Settings > Language*) | `util/SupportedLanguages.kt` |
| Right-to-left layout | `android:supportsRtl="true"` in the manifest; Compose mirrors the layout from the locale (ar, fa, he, ur) |

On **Android 13+** the in-app picker sets the platform per-app language (`LocaleManager`, see `util/AppLocaleController.kt`), which is the same setting as *Settings > Apps > StationAlarm > Language*, and the Settings row reads the current value back from there. `AppCompatDelegate.setApplicationLocales` is deliberately **not** used: the activities extend `ComponentActivity`, so on API 33+ it silently does nothing. On **Android 12 and below** there is no platform per-app language; the phone's own language selects the matching `values-xx` folder automatically and the in-app row is shown read-only. (Backporting a per-app choice to API 26-32 would need `AppCompatActivity` + an AppCompat theme, or an `attachBaseContext` wrapper; not done.)

**Rule: no user-visible text in Kotlin.** Everything shown to a user comes from `strings.xml` (`stringResource` / `getString`). Log lines and analytics are not user-visible and stay English.

## Supported languages

| Language | Tag | Direction | Status |
|---|---|---|---|
| English | `en` | LTR | in the app before this change (not re-reviewed) |
| Hindi | `hi` | LTR | in the app before this change (not re-reviewed) |
| Spanish | `es` | LTR | in the app before this change (not re-reviewed) |
| French | `fr` | LTR | in the app before this change (not re-reviewed) |
| German | `de` | LTR | in the app before this change (not re-reviewed) |
| Portuguese (Brazil) | `pt-BR` | LTR | in the app before this change (not re-reviewed) |
| Portuguese (Portugal) | `pt-PT` | LTR | in the app before this change (not re-reviewed) |
| Italian | `it` | LTR | in the app before this change (not re-reviewed) |
| Russian | `ru` | LTR | in the app before this change (not re-reviewed) |
| Dutch | `nl` | LTR | in the app before this change (not re-reviewed) |
| Turkish | `tr` | LTR | in the app before this change (not re-reviewed) |
| Indonesian | `id` | LTR | in the app before this change (not re-reviewed) |
| Polish | `pl` | LTR | in the app before this change (not re-reviewed) |
| Vietnamese | `vi` | LTR | in the app before this change (not re-reviewed) |
| Korean | `ko` | LTR | in the app before this change (not re-reviewed) |
| Japanese | `ja` | LTR | in the app before this change (not re-reviewed) |
| Bengali | `bn` | LTR | in the app before this change (not re-reviewed) |
| Tamil | `ta` | LTR | in the app before this change (not re-reviewed) |
| Telugu | `te` | LTR | in the app before this change (not re-reviewed) |
| Marathi | `mr` | LTR | in the app before this change (not re-reviewed) |
| Gujarati | `gu` | LTR | in the app before this change (not re-reviewed) |
| Kannada | `kn` | LTR | machine translation; reviewer confidence **Medium** |
| Malayalam | `ml` | LTR | machine translation; reviewer confidence **Medium** |
| Punjabi (Gurmukhi) | `pa` | LTR | machine translation; reviewer confidence **Medium** |
| Odia | `or` | LTR | machine translation; reviewer confidence **Medium-Low** |
| Assamese | `as` | LTR | machine translation; reviewer confidence **Medium-Low** |
| Nepali | `ne` | LTR | machine translation; reviewer confidence **Medium-High** |
| Urdu | `ur` | RTL | machine translation; reviewer confidence **Medium** |
| Arabic | `ar` | RTL | machine translation; reviewer confidence **Medium-High** |
| Persian | `fa` | RTL | machine translation; reviewer confidence **Medium** |
| Hebrew | `he` | RTL | machine translation; reviewer confidence **Medium-High** |
| Sinhala | `si` | LTR | machine translation; reviewer confidence **Medium-Low** |
| Chinese (Simplified) | `zh-CN` | LTR | machine translation; reviewer confidence **High** |
| Chinese (Traditional) | `zh-TW` | LTR | machine translation; reviewer confidence **High** |
| Thai | `th` | LTR | machine translation; reviewer confidence **Medium** |
| Malay | `ms` | LTR | machine translation; reviewer confidence **High** |
| Filipino | `fil` | LTR | machine translation; reviewer confidence **Medium** |
| Khmer | `km` | LTR | machine translation; reviewer confidence **Low** |
| Lao | `lo` | LTR | machine translation; reviewer confidence **Low-Medium** |
| Amharic | `am` | LTR | machine translation; reviewer confidence **Medium-Low** |
| Georgian | `ka` | LTR | machine translation; reviewer confidence **Medium** |
| Armenian | `hy` | LTR | machine translation; reviewer confidence **Medium** |
| Kazakh | `kk` | LTR | machine translation; reviewer confidence **Medium** |
| Ukrainian | `uk` | LTR | machine translation; reviewer confidence **Medium-High** |
| Greek | `el` | LTR | machine translation; reviewer confidence **Medium-High** |
| Bulgarian | `bg` | LTR | machine translation; reviewer confidence **Medium-High** |
| Serbian (Cyrillic) | `sr` | LTR | machine translation; reviewer confidence **Medium-High** |
| Macedonian | `mk` | LTR | machine translation; reviewer confidence **Medium** |
| Albanian | `sq` | LTR | machine translation; reviewer confidence **Medium** |
| Swedish | `sv` | LTR | machine translation; reviewer confidence **High** |
| Danish | `da` | LTR | machine translation; reviewer confidence **High** |
| Norwegian Bokmål | `nb` | LTR | machine translation; reviewer confidence **High** |
| Finnish | `fi` | LTR | machine translation; reviewer confidence **Medium** |
| Icelandic | `is` | LTR | machine translation; reviewer confidence **Medium** |
| Estonian | `et` | LTR | machine translation; reviewer confidence **Medium** |
| Czech | `cs` | LTR | machine translation; reviewer confidence **High** |
| Slovak | `sk` | LTR | machine translation; reviewer confidence **High** |
| Hungarian | `hu` | LTR | machine translation; reviewer confidence **Medium** |
| Romanian | `ro` | LTR | machine translation; reviewer confidence **High** |
| Slovenian | `sl` | LTR | machine translation; reviewer confidence **Medium** |
| Croatian | `hr` | LTR | machine translation; reviewer confidence **Medium** |
| Lithuanian | `lt` | LTR | machine translation; reviewer confidence **Medium** |
| Latvian | `lv` | LTR | machine translation; reviewer confidence **Medium** |
| Catalan | `ca` | LTR | machine translation; reviewer confidence **High** |
| Azerbaijani | `az` | LTR | machine translation; reviewer confidence **Medium** |
| Uzbek (Latin) | `uz` | LTR | machine translation; reviewer confidence **Medium** |
| Swahili | `sw` | LTR | machine translation; reviewer confidence **Medium** |
| Afrikaans | `af` | LTR | machine translation; reviewer confidence **High** |
| Zulu | `zu` | LTR | machine translation; reviewer confidence **Low** |

Per-language translator notes (register, assumed Android Settings labels, strings to review first, layout risks) are in [`docs/localization/qa/`](localization/qa/); the independent back-translation reports are in [`docs/localization/linguistic-review/`](localization/linguistic-review/).

**Needs a native-speaker review first** (reviewer confidence Low or Medium-Low): Odia (`or`), Assamese (`as`), Sinhala (`si`), Khmer (`km`), Lao (`lo`), Amharic (`am`), Zulu (`zu`).

## Adding a language

1. Copy the English file to a working folder and translate **all** strings with the brief in [`tools/i18n/TRANSLATION_BRIEF.md`](../tools/i18n/TRANSLATION_BRIEF.md) (works for human translators and for AI-assisted translation).
2. Save it as `app/src/main/res/values-<qualifier>/strings.xml` (UTF-8, no BOM). Qualifiers: `xx`, `xx-rYY` for a region (`pt-rBR`, `zh-rTW`). **Exception:** Android looks resources up by Java's legacy language codes, so Hebrew must be `values-iw` and Indonesian `values-in` (not `he` / `id`), or the translation is silently ignored and English is shown (found on a device; `LocalizationIntegrityTest` enforces it). `locales_config.xml` and the picker still use the modern tags `he` / `id`.
3. Validate it: `powershell -File tools/i18n/validate.ps1 -Source <english strings.xml> -Target <your strings.xml> -Script <UnicodeBlock>` (it checks key parity, `%s`/`%d` placeholders, Android escaping, `\n`, brand tokens and that the text is in the right script). Fix every FAIL.
4. Add the language's own name to `language_names.xml`, a `<locale android:name="xx"/>` to `locales_config.xml`, and a line to `SupportedLanguages.kt`.
5. Run `./gradlew testDebugUnitTest --tests "*LocalizationIntegrityTest"`. It fails if the folder, `locales_config.xml`, the picker and the autonyms disagree, or if any translation drops a placeholder or has an unescaped quote.
6. Have a native speaker review it, starting with the alarm-critical strings below, and update the status table.

Adding a **new English string**: add it to `values/strings.xml` and to every `values-*/strings.xml` (`LocalizationIntegrityTest` fails until you do). Never edit a placeholder in a translation by hand without re-running the validator.

## Quality process used for the 48 languages added in this change

1. **Translation** by language batch with one brief (product context, formal register, glossary, Android-term rule, escaping rules).
2. **Automated validation** of every file (`validate.ps1`): all 48 files pass with 0 failures; remaining warnings were reviewed and are intentional (e.g. "Alarm", "1 min").
3. **Independent linguistic QA**: separate reviewers back-translated 17 alarm-critical strings per language (wake-up text, permission explanation and steps, arrival notification, restart notice, battery warning, remove confirmation, alarm/notify badges) and compared them with the English. One meaning risk was found (Odia battery-warning wording) and fixed; a few wording refinements were applied.
4. **CI guard**: `LocalizationIntegrityTest` (JVM, no emulator) keeps all of the above true on every build.

## What is NOT verified

* **No human native-speaker review** of the new translations. They are machine translations with the checks above. Because this is an alarm app, have each language reviewed before promoting it in the Play Store listing, in this order: the permission strings (`permission_location_*`), `alarm_screen_*`, `notif_alert_*`, `battery_sheet_body`.
* **Android Settings labels** quoted in `permission_location_steps` ("Allow all the time", "Permissions", "Location") were written from memory for each language and must be checked on a phone set to that language.
* **Visual fit**: long translations (notably Zulu, Finnish, German-style compounds) may wrap or truncate in buttons and notification titles; right-to-left and complex scripts were checked on a device only where noted in the release notes.
* **Plurals**: counts use the "station(s)" pattern. The proper Android fix is `<plurals>` with CLDR categories per language; that needs code changes and is a known follow-up.
* **Play Store listing** (title, description, screenshots) is not part of this repository.
* Indian languages not yet covered because they need human translators for acceptable quality: Santali, Kashmiri, Manipuri (Meitei), Bodo, Dogri, Konkani, Maithili, Sindhi.
