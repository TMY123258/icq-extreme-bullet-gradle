#! /bin/bash
set -e
echo "== probe start"
echo "JAVA_HOME=$JAVA_HOME"
java -version 2>&1 || true
echo "== which"
which gradle || true
which javac || true
which apktool || true
which d8 || true
echo "== /usr/bin"
ls /usr/bin | head -60
echo "== done"
