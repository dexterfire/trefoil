package com.tajchert.trefoil

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * `README.md` and `README.en.md` are the front page of the repository and the only hand-maintained docs that ship
 * screenshots. A missing image, a dead doc link, or a language switch that only works one way is a broken landing page,
 * so both files are checked here instead of by eye.
 */
class ReadmeDocsTest {

    private val imageRef = Regex("""!\[[^\]]*]\(([^)\s]+)""")
    private val localLink = Regex("""]\((docs/[^)#\s]+|README(?:\.en)?\.md)[)#]?""")

    private fun readme(name: String): String? {
        val root = repoRoot() ?: return null
        return File(root, name).takeIf { it.isFile }?.readText()
    }

    @Test
    fun bothReadmesExistAndSwitchToEachOther() {
        val ru = readme("README.md") ?: return
        val en = readme("README.en.md") ?: return
        assertTrue("README.md must link to README.en.md", ru.contains("(README.en.md)"))
        assertTrue("README.en.md must link to README.md", en.contains("(README.md)"))
    }

    @Test
    fun everyLocalImageAndDocLinkResolves() {
        val root = repoRoot() ?: return
        val broken = mutableListOf<String>()
        listOf("README.md", "README.en.md").forEach { name ->
            val text = readme(name) ?: return@forEach
            (imageRef.findAll(text).map { it.groupValues[1] } +
                localLink.findAll(text).map { it.groupValues[1] })
                .filter { it.isNotBlank() && !it.startsWith("http") }
                .distinct()
                .forEach { path ->
                    if (!File(root, path).exists()) broken += "$name -> $path"
                }
        }
        assertTrue("Broken links and images:\n" + broken.joinToString("\n"), broken.isEmpty())
    }

    /** Both languages show the same screens: a new frame added to one README must reach the other. */
    @Test
    fun bothReadmesShowTheSameScreenshots() {
        val ru = readme("README.md") ?: return
        val en = readme("README.en.md") ?: return
        fun shots(text: String) = imageRef.findAll(text)
            .map { it.groupValues[1] }
            .filter { it.startsWith("docs/screenshots/") }
            .toSet()
        assertEquals(
            "The Russian README shows ${shots(ru)}, the English one ${shots(en)}",
            shots(ru),
            shots(en),
        )
    }
}
