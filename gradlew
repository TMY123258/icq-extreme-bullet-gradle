#! /bin/bash
cd $GITHUB_WORKSPACE
echo PWD=$(pwd)
find app/src/main/java -name '*.java' > /tmp/fl.txt
wc -l /tmp/fl.txt
echo "== compile test"
javac -Xmaxerrs 60 -nowarn -source 11 -target 11 -d /tmp/out @/tmp/fl.txt 2>&1 | tail -25
echo "== done"
