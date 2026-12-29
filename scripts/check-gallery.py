#!/usr/bin/env python3
"""Keeps the component gallery in step with the screenshot goldens.

Fails if README.md or docs/components.md points at an image that doesn't exist, or if a screenshot test
records a golden that docs/components.md doesn't show. Run from the repository root.
"""
import os
import re
import sys

GOLDENS = "designsystem/src/test/screenshots"
GALLERY = "docs/components.md"
PAGES = ["README.md", GALLERY]
IMAGE = re.compile(r'<img src="([^"]+)"|!\[[^\]]*\]\(([^)\s]+)\)')


def images(page):
    with open(page) as f:
        for match in IMAGE.finditer(f.read()):
            src = match.group(1) or match.group(2)
            if not src.startswith("http"):
                yield os.path.normpath(os.path.join(os.path.dirname(page), src))


def main():
    problems = []
    shown = set()
    for page in PAGES:
        for path in images(page):
            if not os.path.isfile(path):
                problems.append(f"{page}: {path} doesn't exist")
            if page == GALLERY:
                shown.add(os.path.basename(path))

    # One gallery entry per screenshot: its light golden. The dark and font-scale goldens sit next to it.
    for golden in sorted(os.listdir(GOLDENS)):
        if golden.endswith("_light.png") and golden not in shown:
            problems.append(f"{GALLERY}: no entry for {golden}")

    for p in problems:
        print(p, file=sys.stderr)
    sys.exit(1 if problems else 0)


if __name__ == "__main__":
    main()
