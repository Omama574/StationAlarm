package com.omama.stationalarm.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

/**
 * CI guard for localization. Plain JVM test: it reads the real `res/` folder, so a translation that is missing a key,
 * drops a `%s`, has an unescaped apostrophe (a build error / swallowed text on device) or is not registered in
 * `locales_config.xml` / [SupportedLanguages] fails here instead of on a user's phone.
 *
 * What it can NOT check is whether a translation is *good*; see docs/LOCALIZATION.md for the review process.
 */
class LocalizationIntegrityTest {

    private val resDir: File =
        listOf(File("src/main/res"), File("app/src/main/res")).first { it.isDirectory }

    private fun parseStrings(file: File): Map<String, Pair<String, Boolean>> {
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
        val out = LinkedHashMap<String, Pair<String, Boolean>>()
        val nodes = doc.documentElement.getElementsByTagName("string")
        for (i in 0 until nodes.length) {
            val e = nodes.item(i) as Element
            val name = e.getAttribute("name")
            check(name !in out) { "duplicate <string name=\"$name\"> in ${file.path}" }
            out[name] = e.textContent to (e.getAttribute("translatable") != "false")
        }
        return out
    }

    private val defaultStrings get() = parseStrings(File(resDir, "values/strings.xml"))
    private val translatableDefaults get() = defaultStrings.filterValues { it.second }.mapValues { it.value.first }

    /** Android resolves resource folders with Java's legacy language codes; the picker / locales_config use BCP-47. */
    private val legacyFolderCodes = mapOf("iw" to "he", "in" to "id", "ji" to "yi")

    /** `values-pt-rBR` -> `pt-BR`, `values-iw` -> `he`; only plain language[-region] folders that contain a strings.xml. */
    private fun localeFolders(): Map<String, File> =
        resDir.listFiles { f -> f.isDirectory && f.name.startsWith("values-") && File(f, "strings.xml").isFile }!!
            .associate { dir ->
                val qualifier = dir.name.removePrefix("values-").replace(Regex("-r([A-Z]{2})$"), "-$1")
                (legacyFolderCodes[qualifier] ?: qualifier) to File(dir, "strings.xml")
            }

    private fun localesConfigTags(): List<String> {
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(File(resDir, "xml/locales_config.xml"))
        val nodes = doc.documentElement.getElementsByTagName("locale")
        return (0 until nodes.length).map { (nodes.item(it) as Element).getAttribute("android:name") }
    }

    private val formatToken = Regex("%(?:\\d+\\$)?[sdf]")

    // ── every locale is complete and well-formed ─────────────────────────────

    @Test
    fun everyLocaleHasExactlyTheTranslatableKeysOfTheDefaultFile() {
        val expected = translatableDefaults.keys
        val problems = localeFolders().mapNotNull { (tag, file) ->
            val keys = parseStrings(file).keys
            val missing = expected - keys
            val extra = keys - expected
            if (missing.isEmpty() && extra.isEmpty()) null
            else "$tag: missing=${missing.take(5)}(${missing.size}) extra=${extra.take(5)}(${extra.size})"
        }
        assertTrue("locales out of step with values/strings.xml:\n" + problems.joinToString("\n"), problems.isEmpty())
    }

    @Test
    fun formatPlaceholdersAreIdenticalInEveryTranslation() {
        val source = translatableDefaults
        val problems = mutableListOf<String>()
        for ((tag, file) in localeFolders()) {
            for ((key, pair) in parseStrings(file)) {
                val en = source[key] ?: continue
                val want = formatToken.findAll(en).map { it.value }.sorted().toList()
                val got = formatToken.findAll(pair.first).map { it.value }.sorted().toList()
                if (want != got) problems += "$tag/$key: expected $want but found $got"
            }
        }
        assertTrue("placeholder mismatches:\n" + problems.joinToString("\n"), problems.isEmpty())
    }

    @Test
    fun noTranslationHasUnescapedQuotesOrNewlineMismatches() {
        val source = translatableDefaults
        val problems = mutableListOf<String>()
        for ((tag, file) in localeFolders()) {
            for ((key, pair) in parseStrings(file)) {
                val text = pair.first
                if (Regex("(?<!\\\\)'").containsMatchIn(text)) problems += "$tag/$key: unescaped apostrophe"
                if (Regex("(?<!\\\\)\"").containsMatchIn(text)) problems += "$tag/$key: unescaped double quote (aapt2 swallows it)"
                if (text.startsWith("@") || text.startsWith("?")) problems += "$tag/$key: starts with @ or ?"
                // "50% alatt": '%' + space/flag + letter reads as a format specifier to lint (StringFormatInvalid, an error)
                if (Regex("%(?![sdf%]|\\d+\\$)[ #+0,(\\-]*[A-Za-z]").containsMatchIn(text)) problems += "$tag/$key: '%' followed by a space and a letter looks like a format specifier"
                if (text.isBlank()) problems += "$tag/$key: blank"
                val en = source[key] ?: continue
                if (Regex("\\\\n").findAll(en).count() != Regex("\\\\n").findAll(text).count()) problems += "$tag/$key: \\n count differs"
                for (token in listOf("StationAlarm", "LocationIQ.com", "https://play.google.com/store/apps/details?id=%s")) {
                    if (en.contains(token) && !text.contains(token)) problems += "$tag/$key: lost '$token'"
                }
            }
        }
        assertTrue("string-format problems:\n" + problems.joinToString("\n"), problems.isEmpty())
    }

    // ── the picker, locales_config.xml, the folders and the autonyms agree ───

    @Test
    fun localesConfigListsEnglishPlusEveryTranslatedFolder_withoutDuplicates() {
        val tags = localesConfigTags()
        assertEquals("duplicate <locale> entries", tags.size, tags.toSet().size)
        assertEquals(localeFolders().keys + "en", tags.toSet())
    }

    @Test
    fun theInAppLanguagePickerOffersExactlyTheLanguagesInLocalesConfig() {
        val pickerTags = SupportedLanguages.all.map { it.tag }
        assertEquals("duplicate tags in SupportedLanguages", pickerTags.size, pickerTags.toSet().size)
        assertEquals(localesConfigTags().toSet(), pickerTags.toSet())
    }

    @Test
    fun everyLanguageHasANonTranslatableAutonym_andNoTranslationRedefinesIt() {
        val names = parseStrings(File(resDir, "values/language_names.xml"))
        assertTrue("language names must all be translatable=\"false\"", names.values.none { it.second })
        assertEquals("one autonym per picker entry", SupportedLanguages.all.size, names.size)
        assertTrue("blank autonym", names.values.none { it.first.isBlank() })
        // a translated copy of an autonym would trigger lint ExtraTranslation (fatal for release builds)
        val clash = localeFolders().flatMap { (tag, file) -> parseStrings(file).keys.filter { it in names }.map { "$tag/$it" } }
        assertTrue("autonyms redefined in locale files: $clash", clash.isEmpty())
    }

    @Test
    fun hebrewAndIndonesianFoldersUseAndroidsLegacyLanguageCodes() {
        // Verified on a device: with values-he / values-id the translation is silently ignored and English is shown,
        // because the framework looks resources up by Java's legacy codes (iw, in). lint reports it as LocaleFolder.
        val folders = resDir.list()!!.toSet()
        val wrong = legacyFolderCodes.values.filter { "values-$it" in folders }
        assertTrue("rename values-${wrong.joinToString(", values-")} to the legacy codes iw / in / ji", wrong.isEmpty())
    }

    @Test
    fun rightToLeftLanguagesAreSupportedByTheManifest() {
        val manifest = File(resDir.parentFile, "AndroidManifest.xml").readText()
        assertTrue("android:supportsRtl=\"true\" is required for ar/he/fa/ur", manifest.contains("android:supportsRtl=\"true\""))
        val rtl = setOf("ar", "he", "fa", "ur")
        assertTrue("an RTL language folder is missing", localeFolders().keys.containsAll(rtl.intersect(SupportedLanguages.all.map { it.tag }.toSet())))
    }
}
