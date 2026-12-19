#! /bin/bash
echo "== gradle version"
/usr/bin/gradle --version 2>&1 | head -20 || true
echo "== gradle help"
/usr/bin/gradle --help 2>&1 | head -80 || true
echo "== tools"
ls /usr/bin | grep -E 'apk|smali|grad|javac' | head -30
echo "== done"
