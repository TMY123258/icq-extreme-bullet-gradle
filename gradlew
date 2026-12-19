#! /bin/bash
echo "== samples page"
curl -s -L --max-time 25 https://docs.gradle.org/9.9.4/samples 2>&1 | grep -oE 'href="[^"]+"' | head -40
echo "== sample search"
curl -s -L --max-time 25 https://docs.gradle.org/9.9.4/samples 2>&1 | grep -iE 'android|android-app' | head -20
echo "== done"
