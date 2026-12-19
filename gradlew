#! /bin/bash
echo "== probe2"
ls /usr/share 2>/dev/null | grep -i grad | head -20
ls /opt 2>/dev/null | head -30
find / -maxdepth 4 -iname '*gradle*' 2>/dev/null | head -30
echo "== no project tasks"
cd /tmp && mkdir gprobe && cd gprobe
/usr/bin/gradle tasks 2>&1 | head -40
echo "== done"
