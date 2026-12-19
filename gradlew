#! /bin/bash
echo PWD=$(pwd)
ls -la | head -20
echo "== tasks on init scaffold"
cd /tmp && rm -rf gt && mkdir gt && cd gt && /usr/bin/gradle init > /dev/null 2>&1 || true
/usr/bin/gradle tasks 2>&1 | head -60
echo "== done"
