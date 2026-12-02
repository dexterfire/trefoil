package com.tajchert.trefoil

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * `values/` holds the Russian product text and `values-en/` mirrors it in English; the two must stay in lockstep, or a
 * screen silently falls back to the other language at runtime. This is the resource-side counterpart of
 * [UiStringLiteralGuardTest]: that one keeps new text out of Kotlin, this one keeps both locales complete.
 */
class StringResourceParityTest {

    private val entry = Regex("""<string\s+name="([^"]+)"""")
    private val cyrillic = Regex("[А-Яа-яЁё]")

    private fun res(): File? = repoRoot()?.let { File(it, "android/app/src/main/res") }

    /** Every key in one locale directory, with the files that declare it, so a duplicate is caught too. */
    private fun entries(locale: String): Map<String, List<String>> {
        val dir = res()?.resolve(locale)?.takeIf { it.isDirectory } ?: return emptyMap()
        val found = LinkedHashMap<String, MutableList<String>>()
        dir.listFiles { file -> file.isFile && file.extension == "xml" }
            ?.sortedBy { it.name }
            ?.forEach { file ->
                entry.findAll(file.readText()).forEach { match ->
                    found.getOrPut(match.groupValues[1]) { mutableListOf() } += file.name
                }
            }
        return found
    }

    @Test
    fun bothLocalesDeclareExactlyTheSameKeys() {
        val ru = entries("values")
        val en = entries("values-en")
        if (ru.isEmpty() || en.isEmpty()) return

        val missingInEnglish = (ru.keys - en.keys).sorted()
        val missingInRussian = (en.keys - ru.keys).sorted()
        assertTrue(
            "Add these keys to values-en/strings.xml (they exist only in Russian): $missingInEnglish",
            missingInEnglish.isEmpty(),
        )
        assertTrue(
            "Add these keys to values/strings.xml (they exist only in English): $missingInRussian",
            missingInRussian.isEmpty(),
        )
    }

    @Test
    fun noKeyIsDeclaredTwice() {
        entries("values").filterValues { it.size > 1 }.let { duplicates ->
            assertTrue("Duplicated keys in values/: $duplicates", duplicates.isEmpty())
        }
        entries("values-en").filterValues { it.size > 1 }.let { duplicates ->
            assertTrue("Duplicated keys in values-en/: $duplicates", duplicates.isEmpty())
        }
    }

    /** The English mirror must not carry Russian copy: that is how a half-translated screen hides in the default locale. */
    @Test
    fun theEnglishMirrorHasNoCyrillicCopy() {
        val dir = res()?.resolve("values-en")?.takeIf { it.isDirectory } ?: return
        val offenders = dir.listFiles { file -> file.isFile && file.extension == "xml" }
            ?.sortedBy { it.name }
            ?.flatMap { file ->
                // Comments are notes for the next translator, not copy the user ever sees.
                file.readLines().withIndex()
                    .filterNot { (_, line) -> line.trimStart().startsWith("<!--") }
                    .filter { (_, line) -> cyrillic.containsMatchIn(line) }
                    .map { (index, line) -> "${file.name}:${index + 1}: ${line.trim()}" }
            }
            .orEmpty()
        assertEquals("Cyrillic copy in the English mirror:\n" + offenders.joinToString("\n"), 0, offenders.size)
    }
}
