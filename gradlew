#! /bin/bash
echo "== docs index"
curl -s -L --max-time 20 https://docs.gradle.org/9.9.4/ 2>&1 | grep -oE 'href="[^"]+"' | head -40
echo "== grep android docs"
for u in userguide/tutorial_using_tasks.html userguide/multi_project_builds.html userguide/index.html; do
  echo "-- $u"
  curl -s -L --max-time 20 https://docs.gradle.org/9.9.4/$u 2>&1 | grep -o -i 'android' | head -5
done
echo "== done"
