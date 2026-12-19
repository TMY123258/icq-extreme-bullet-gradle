#! /bin/bash
echo "== samples text"
curl -s -L --max-time 25 https://docs.gradle.org/9.9.4/samples 2>&1 | sed 's/<[^<>]*>//g' | grep -vE '^\s*$' | head -120
echo "== done"
