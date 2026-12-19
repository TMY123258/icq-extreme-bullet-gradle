#! /bin/bash
echo "== ctx android in tutorial_using_tasks"
curl -s -L --max-time 20 https://docs.gradle.org/9.9.4/userguide/tutorial_using_tasks.html > /tmp/d1.html 2>&1
python3 -c "
import re
t=open('/tmp/d1.html',encoding='utf-8',errors='ignore').read()
t=re.sub('<[^<>]*>',' ',t)
t=re.sub(r'\\s+',' ',t)
for m in list(re.findater('android', t, re.I))[:6]:
    i=m.start(); print('---', t[max(0,i-300):i+500][:800])
" 2>&1 | head -40
echo "== done"
