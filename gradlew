#! /bin/bash
cd /tmp && rm -rf gpinit && mkdir gpinit && cd gpinit
/usr/bin/gradle init > /dev/null 2>&1 || true
echo "== settings"
cat settings.gradle.kts 2>/dev/null | head -50
echo "== build"
cat build.gradle.kts 2>/dev/null | head -90
echo "== props"
cat gradle.properties 2>/dev/null | head -30
echo "== done"
