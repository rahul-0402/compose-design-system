#!/usr/bin/env bash
# Fails if the Compose compiler reports for a module show anything that can't skip recomposition on
# stable inputs: a composable parameter not inferred as stable, a restartable composable that isn't
# skippable, or an unstable class.
#
# Usage: scripts/check-compose-stability.sh <reports dir> <module>
# Generate the reports first: ./gradlew :designsystem:compileReleaseKotlin -PcomposeReports=true
set -euo pipefail

dir=${1:?reports directory}
module=${2:?module name}
composables="$dir/$module-composables.txt"
classes="$dir/$module-classes.txt"

for f in "$composables" "$classes"; do
  [[ -f "$f" ]] || { echo "Missing $f. Build with -PcomposeReports=true first." >&2; exit 2; }
done

problems=$(
  awk '
    /^[a-z]/ {
      fn = $0
      sub(/ scheme\("[^"]*"\)/, "", fn)
      sub(/\($/, "", fn)
      if (fn ~ /^restartable / && fn !~ / skippable /) print "not skippable: " fn
      next
    }
    /^  / {
      param = $0
      sub(/^ +/, "", param)
      check = param
      sub(/^unused /, "", check)
      if (check !~ /^stable /) print "not stable: " param "  in  " fn
    }
  ' "$composables"
  grep -E '^unstable class ' "$classes" | sed 's/ {$//' || true
)

if [[ -n "$problems" ]]; then
  echo "Compose stability check failed for $module:"
  echo "$problems" | sed 's/^/  /'
  echo "Make the type immutable, annotate it @Immutable/@Stable, or list it in compose-stability.conf with a reason."
  exit 1
fi
echo "Compose stability: every composable in $module is skippable and every parameter is stable."
