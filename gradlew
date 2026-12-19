#! /bin/bash
echo "== gradle init"
cd /tmp && rm -rf gpinit && mkdir gpinit && cd gpinit
/usr/bin/gradle init 2>&1 | head -40
echo "== files"
find . -type f | head -40
echo "== content"
for f in settings.gradle build.gradle; do echo "---- $f"; cat $f 2>/dev/null | head -80; done
echo "== done"
