#! /bin/bash
echo "== init.d"
find /usr/share/gradle-9.9.4/init.d /usr/share/gradle-9.9.4/bin 2>/dev/null | head -40
echo "== init.d files"
for f in $(find /usr/share/gradle-9.9.4/init.d -type f 2>/dev/null | head -10); do echo "---- $f"; head -40 "$f"; done
echo "== done"
