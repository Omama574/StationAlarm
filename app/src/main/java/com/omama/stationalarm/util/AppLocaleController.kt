package com.omama.stationalarm.util

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import com.omama.stationalarm.data.UserPreferences

/**
 * Per-app language, using the platform API (Android 13+, API 33).
 *
 * Why not `AppCompatDelegate.setApplicationLocales`? On API 33+ it only forwards to the platform when an
 * `AppCompatActivity` is alive, and this app's activities extend `ComponentActivity`, so it silently did nothing
 * (the in-app picker saved the choice but the UI never changed). Calling [LocaleManager] directly needs no AppCompat
 * theme and also keeps the choice in sync with *Settings > Apps > StationAlarm > Language*, which is the same store.
 *
 * Below API 33 there is no platform per-app language; the phone's own language still selects the matching
 * `values-xx` resources automatically, so the in-app picker is shown read-only there ([isSupported] = false).
 */
object AppLocaleController {

    /** True where the platform per-app language API exists (Android 13+). */
    val isSupported: Boolean get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    /**
     * The picker tag the app is currently set to ([UserPreferences.LOCALE_SYSTEM] = follow the phone). The platform is
     * the source of truth, so a change made in system Settings is reflected too.
     */
    fun currentTag(context: Context): String {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return UserPreferences.LOCALE_SYSTEM
        val locales = context.getSystemService(LocaleManager::class.java)?.applicationLocales
            ?: return UserPreferences.LOCALE_SYSTEM
        if (locales.isEmpty) return UserPreferences.LOCALE_SYSTEM
        return matchSupportedTag(locales.get(0).toLanguageTag(), SupportedLanguages.all.map { it.tag })
            ?: UserPreferences.LOCALE_SYSTEM
    }

    /** Sets the app language to [tag] ([UserPreferences.LOCALE_SYSTEM] clears the override). The platform recreates the UI. */
    fun apply(context: Context, tag: String) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        val manager = context.getSystemService(LocaleManager::class.java) ?: return
        manager.applicationLocales =
            if (tag == UserPreferences.LOCALE_SYSTEM) LocaleList.getEmptyLocaleList() else LocaleList.forLanguageTags(tag)
    }
}

/**
 * Maps a BCP-47 tag reported by the platform (e.g. `zh-Hant-TW`, `iw`, `pt-BR`) to one of the [supported] picker tags,
 * or null if none fits. Exact match first, then language-only, with Chinese split by script/region.
 */
internal fun matchSupportedTag(languageTag: String, supported: Collection<String>): String? {
    val legacy = mapOf("iw" to "he", "in" to "id", "ji" to "yi")
    val parts = languageTag.replace('_', '-').split('-')
    val language = legacy[parts[0].lowercase()] ?: parts[0].lowercase()
    val normalised = (listOf(language) + parts.drop(1)).joinToString("-")

    supported.firstOrNull { it.equals(normalised, ignoreCase = true) }?.let { return it }
    if (language == "zh") {
        val traditional = Regex("(?i)(^|-)(Hant|TW|HK|MO)(-|$)").containsMatchIn(normalised)
        return supported.firstOrNull { it.equals(if (traditional) "zh-TW" else "zh-CN", ignoreCase = true) }
    }
    return supported.firstOrNull { it.substringBefore('-').equals(language, ignoreCase = true) }
}
