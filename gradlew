#! /bin/bash
curl -s -L --max-time 20 https://docs.gradle.org/9.9.4/userguide/tutorial_using_tasks.html > /tmp/d1.html 2>&1
python3 - <<'PYEOF'
import re
t = open('/tmp/d1.html', encoding='utf-8', errors='ignore').read()
t = re.sub('<[^<>]*>', ' ', t)
t = re.sub(r'\s+', ' ', t)
low = t.lower()
i = 0
cnt = 0
while cnt < 5:
    j = low.find('android', i)
    if j < 0: break
    print('---', t[max(0,j-250):j+350])
    i = j + 7
    cnt += 1
PYEOF
echo done
