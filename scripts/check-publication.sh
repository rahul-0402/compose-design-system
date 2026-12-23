#!/usr/bin/env bash
# Checks what publishToMavenLocal put in ~/.m2 for :designsystem: every file Maven Central requires is there,
# every dependency has a version, and no test library leaks into the POM.
set -euo pipefail

prop() { grep "^$1=" "$2" | cut -d= -f2; }
group=$(prop GROUP gradle.properties)
version=$(prop VERSION_NAME gradle.properties)
artifact=$(prop POM_ARTIFACT_ID designsystem/gradle.properties)
dir="${MAVEN_LOCAL:-$HOME/.m2/repository}/${group//.//}/$artifact/$version"
base="$dir/$artifact-$version"

status=0
for suffix in .aar .pom .module -sources.jar -javadoc.jar; do
  if [ ! -s "$base$suffix" ]; then
    echo "missing: $base$suffix" >&2
    status=1
  fi
done
[ $status -eq 0 ] || exit 1

python3 - "$base.pom" "$base.module" <<'PY'
import json, sys, xml.etree.ElementTree as ET

ns = {"m": "http://maven.apache.org/POM/4.0.0"}
pom, module = sys.argv[1], sys.argv[2]
problems = []

for dep in ET.parse(pom).getroot().findall("m:dependencies/m:dependency", ns):
    coords = f"{dep.findtext('m:groupId', namespaces=ns)}:{dep.findtext('m:artifactId', namespaces=ns)}"
    if dep.find("m:version", ns) is None:
        problems.append(f"POM: {coords} has no version")
    if any(word in coords for word in ("junit", "robolectric", "roborazzi", ":ui-test")):
        problems.append(f"POM: test library {coords}")

for variant in json.load(open(module))["variants"]:
    for dep in variant.get("dependencies", []):
        if not dep.get("version"):
            problems.append(f"module [{variant['name']}]: {dep['group']}:{dep['module']} has no version")

for p in problems:
    print(p, file=sys.stderr)
sys.exit(1 if problems else 0)
PY

echo "ok: $group:$artifact:$version"
