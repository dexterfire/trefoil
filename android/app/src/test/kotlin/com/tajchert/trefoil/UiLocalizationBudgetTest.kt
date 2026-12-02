package com.tajchert.trefoil

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * The allowlist of [UiStringLiteralGuardTest] may only shrink. Every Cyrillic entry on it is a screen that still speaks
 * Russian inside the English build; translating that file properly and lowering the budget is the fix, never adding a
 * new entry. See docs/LOCALIZATION.md, "долг: список тредов ещё не в ресурсах".
 */
class UiLocalizationBudgetTest {

    /** Lower this whenever a file moves into resources. Never raise it. */
    private val budget = 56

    private val cyrillic = Regex("[А-Яа-яЁё]")

    private fun allowlist(): File? = repoRoot()?.let {
        File(it, "android/app/src/test/resources/ui-string-literal-allowlist.txt")
    }

    @Test
    fun noNewRussianLiteralMayBeAllowlisted() {
        val file = allowlist()?.takeIf { it.isFile } ?: return
        val entries = file.readLines()
            .filter { it.isNotBlank() && !it.startsWith("#") }
            .filter { cyrillic.containsMatchIn(it) }
        val new = entries.drop(budget)
        assertTrue(
            "The localization allowlist grew to ${entries.size} Russian literals (budget $budget). " +
                "Put the text in values/strings.xml and values-en/strings.xml instead of allowlisting it. " +
                "New entries:\n" + new.joinToString("\n"),
            entries.size <= budget,
        )
    }
}
