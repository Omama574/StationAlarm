package com.omama.stationalarm.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Pure JVM tests for the tag matcher that reads the platform's per-app language back into the picker. */
class AppLocaleMatchTest {

    private val supported = listOf("en", "hi", "pt-BR", "pt-PT", "zh-CN", "zh-TW", "he", "id", "fil", "nb", "sr", "ar")

    private fun match(tag: String) = matchSupportedTag(tag, supported)

    @Test fun exactTagsMatch() {
        assertEquals("pt-BR", match("pt-BR"))
        assertEquals("pt-PT", match("pt-PT"))
        assertEquals("ar", match("ar"))
    }

    @Test fun matchingIgnoresCaseAndAcceptsUnderscores() {
        assertEquals("pt-BR", match("pt_br"))
        assertEquals("hi", match("HI"))
    }

    @Test fun aRegionOrScriptVariantFallsBackToTheLanguage() {
        assertEquals("ar", match("ar-EG"))
        assertEquals("sr", match("sr-Cyrl-RS"))
        assertEquals("hi", match("hi-IN"))
    }

    @Test fun chineseIsSplitIntoSimplifiedAndTraditional() {
        assertEquals("zh-CN", match("zh-Hans-CN"))
        assertEquals("zh-CN", match("zh"))
        assertEquals("zh-TW", match("zh-Hant-TW"))
        assertEquals("zh-TW", match("zh-HK"))
        assertEquals("zh-TW", match("zh-Hant"))
    }

    @Test fun legacyJavaLanguageCodesAreNormalised() {
        assertEquals("he", match("iw"))
        assertEquals("id", match("in-ID"))
    }

    @Test fun anUnsupportedLanguageMatchesNothing() {
        assertNull(match("xx"))
        assertNull(match("ja"))
    }
}
