#! /bin/bash
echo "== gradle home"
ls -la /usr/share/gradle-9.9.4 2>/dev/null | head -40
echo "== gradle tree"
find /usr/share/gradle-9.9.4 -maxdepth 3 2>/dev/null | head -60
echo "== grep android"
grep -rl -i android /usr/share/gradle-9.9.4 2>/dev/null | head -20
echo "== done"
