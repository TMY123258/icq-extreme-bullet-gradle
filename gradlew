#! /bin/bash
echo "== hostcache"
ls /opt/hostedtoolcache 2>/dev/null | head -40
echo "== hostcache deep"
find /opt/hostedtoolcache -maxdepth 3 -type d 2>/dev/null | head -40
echo "== net tools"
which curl wget python3 wget 2>/dev/null
echo "== android tools"
ls /usr/bin | grep -E 'd8|dx|smali|apk|aapt|android|javac' | head -20
ls /usr/lib 2>/dev/null | grep -i android | head -20
echo "== env"
env | head -30
echo "== done"
