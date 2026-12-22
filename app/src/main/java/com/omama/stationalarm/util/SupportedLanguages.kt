package com.omama.stationalarm.util

import androidx.annotation.StringRes
import com.omama.stationalarm.R

/**
 * One language the user can pick in Settings → Language.
 *
 * @property tag BCP-47 tag, exactly as used by `AppCompatDelegate.setApplicationLocales` and as listed in
 *   `res/xml/locales_config.xml`.
 * @property nameRes the language's own name (autonym), from `values/language_names.xml`. Never translated.
 */
data class AppLanguage(val tag: String, @StringRes val nameRes: Int)

/**
 * Single source of truth for the in-app language picker. Adding a language = add the `values-xx/strings.xml`
 * folder, its autonym in `language_names.xml`, a `<locale>` in `locales_config.xml` and a line here;
 * `LocalizationIntegrityTest` fails if any of the four is missing. See docs/LOCALIZATION.md.
 */
object SupportedLanguages {

    val all: List<AppLanguage> = listOf(
        AppLanguage("en", R.string.settings_language_english),
        AppLanguage("hi", R.string.settings_language_hindi),
        AppLanguage("es", R.string.settings_language_spanish),
        AppLanguage("fr", R.string.settings_language_french),
        AppLanguage("de", R.string.settings_language_german),
        AppLanguage("pt-BR", R.string.settings_language_portuguese_br),
        AppLanguage("pt-PT", R.string.settings_language_portuguese_pt),
        AppLanguage("it", R.string.settings_language_italian),
        AppLanguage("ru", R.string.settings_language_russian),
        AppLanguage("nl", R.string.settings_language_dutch),
        AppLanguage("tr", R.string.settings_language_turkish),
        AppLanguage("id", R.string.settings_language_indonesian),
        AppLanguage("pl", R.string.settings_language_polish),
        AppLanguage("vi", R.string.settings_language_vietnamese),
        AppLanguage("ko", R.string.settings_language_korean),
        AppLanguage("ja", R.string.settings_language_japanese),
        AppLanguage("bn", R.string.settings_language_bengali),
        AppLanguage("ta", R.string.settings_language_tamil),
        AppLanguage("te", R.string.settings_language_telugu),
        AppLanguage("mr", R.string.settings_language_marathi),
        AppLanguage("gu", R.string.settings_language_gujarati),
        AppLanguage("kn", R.string.settings_language_kannada),
        AppLanguage("ml", R.string.settings_language_malayalam),
        AppLanguage("pa", R.string.settings_language_punjabi),
        AppLanguage("or", R.string.settings_language_odia),
        AppLanguage("as", R.string.settings_language_assamese),
        AppLanguage("ne", R.string.settings_language_nepali),
        AppLanguage("ur", R.string.settings_language_urdu),
        AppLanguage("ar", R.string.settings_language_arabic),
        AppLanguage("fa", R.string.settings_language_persian),
        AppLanguage("he", R.string.settings_language_hebrew),
        AppLanguage("si", R.string.settings_language_sinhala),
        AppLanguage("zh-CN", R.string.settings_language_chinese_simplified),
        AppLanguage("zh-TW", R.string.settings_language_chinese_traditional),
        AppLanguage("th", R.string.settings_language_thai),
        AppLanguage("ms", R.string.settings_language_malay),
        AppLanguage("fil", R.string.settings_language_filipino),
        AppLanguage("km", R.string.settings_language_khmer),
        AppLanguage("lo", R.string.settings_language_lao),
        AppLanguage("am", R.string.settings_language_amharic),
        AppLanguage("ka", R.string.settings_language_georgian),
        AppLanguage("hy", R.string.settings_language_armenian),
        AppLanguage("kk", R.string.settings_language_kazakh),
        AppLanguage("uk", R.string.settings_language_ukrainian),
        AppLanguage("el", R.string.settings_language_greek),
        AppLanguage("bg", R.string.settings_language_bulgarian),
        AppLanguage("sr", R.string.settings_language_serbian),
        AppLanguage("mk", R.string.settings_language_macedonian),
        AppLanguage("sq", R.string.settings_language_albanian),
        AppLanguage("sv", R.string.settings_language_swedish),
        AppLanguage("da", R.string.settings_language_danish),
        AppLanguage("nb", R.string.settings_language_norwegian_bokmal),
        AppLanguage("fi", R.string.settings_language_finnish),
        AppLanguage("is", R.string.settings_language_icelandic),
        AppLanguage("et", R.string.settings_language_estonian),
        AppLanguage("cs", R.string.settings_language_czech),
        AppLanguage("sk", R.string.settings_language_slovak),
        AppLanguage("hu", R.string.settings_language_hungarian),
        AppLanguage("ro", R.string.settings_language_romanian),
        AppLanguage("sl", R.string.settings_language_slovenian),
        AppLanguage("hr", R.string.settings_language_croatian),
        AppLanguage("lt", R.string.settings_language_lithuanian),
        AppLanguage("lv", R.string.settings_language_latvian),
        AppLanguage("ca", R.string.settings_language_catalan),
        AppLanguage("az", R.string.settings_language_azerbaijani),
        AppLanguage("uz", R.string.settings_language_uzbek),
        AppLanguage("sw", R.string.settings_language_swahili),
        AppLanguage("af", R.string.settings_language_afrikaans),
        AppLanguage("zu", R.string.settings_language_zulu),
    )

    /** The autonym string for [tag], or null for "system default" / an unknown (e.g. since removed) tag. */
    @StringRes
    fun nameResFor(tag: String): Int? = all.firstOrNull { it.tag == tag }?.nameRes
}
