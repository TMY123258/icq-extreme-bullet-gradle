#! /bin/bash
echo "== ndk"
ls -la $ANDROID_NDK 2>/dev/null | head -30
echo "== ndk deep"
find $ANDROID_NDK -maxdepth 3 2>/dev/null | head -60
echo "== net test"
curl -s -L --max-time 20 https://docs.gradle.org/9.9.4/userguide/multi_project_builds.html 2>&1 | head -c 1500
echo ""
echo "== done"
