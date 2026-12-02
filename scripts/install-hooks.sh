#!/bin/sh
# Point Git at the versioned hooks in .githooks/ (a fresh clone has none).
#
#   scripts/install-hooks.sh
#
# pre-commit runs the localization/README guards for the files you touched; pre-push runs the full gate.
# Both need Java 21 and the Android SDK (JAVA_HOME, or android/local.properties with sdk.dir).
# SKIP_TESTS=1 skips either one for a single command.
set -eu

root=$(git rev-parse --show-toplevel)
git -C "$root" config core.hooksPath .githooks

# The hooks must be executable; Git for Windows stores the bit in the index, so set it there too.
for hook in "$root"/.githooks/*; do
  [ -f "$hook" ] || continue
  chmod +x "$hook" 2>/dev/null || true
done
git -C "$root" update-index --chmod=+x .githooks/pre-commit .githooks/pre-push 2>/dev/null || true

echo "Hooks installed: core.hooksPath=$(git -C "$root" config core.hooksPath)"
echo "  pre-commit: staged whitespace + localization/README guards for touched files"
echo "  pre-push:   core + app tests, lint, screenshot baselines"
