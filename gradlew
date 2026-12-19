#! /bin/bash
echo "== gradle tasks"
/usr/bin/gradle tasks 2>&1 | head -60 || true
echo "== gradle help ctx"
/usr/bin/gradle help 2>&1 | head -40 || true
echo "== done"
