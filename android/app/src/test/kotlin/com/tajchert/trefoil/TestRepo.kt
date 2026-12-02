package com.tajchert.trefoil

import java.io.File

/**
 * The repository root, found by walking up from the Gradle module directory (unit tests run with the module dir as the
 * working directory). Null when the checkout has no `android/` tree, so a test skips instead of failing on a source
 * archive that was stripped of everything but the module.
 */
internal fun repoRoot(): File? {
    var dir: File? = File(System.getProperty("user.dir") ?: ".").absoluteFile
    while (dir != null) {
        if (File(dir, "android/app/src/main/res").isDirectory) return dir
        dir = dir.parentFile
    }
    return null
}
