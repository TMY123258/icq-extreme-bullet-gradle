package cd;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* loaded from: classes6.dex */
public final class zl implements Executor {
    public static final long w = TimeUnit.SECONDS.toNanos(10);
    public static final AtomicInteger x = new AtomicInteger();
    public final int a;
    public final Executor b;
    public final a c;
    public final b d;
    public final dn e;
    public final ub f;
    public final long g;
    public final CountDownLatch h;
    public final Set<String> i;
    public final Map<String, List<String>> j;
    public boolean k;
    public boolean l;
    public boolean m;
    public long n;
    public String o;
    public long p;
    public int q;
    public int r;
    public int s;
    public int t;
    public final Runnable u;
    public boolean v;

    public interface a {
        boolean a(String str) throws Exception;
    }

    public interface b {
        void a(String str, String str2, long j);
    }

    public zl(Executor executor, a aVar, b bVar, dn dnVar) {
        this(executor, aVar, bVar, dnVar, new ub() { // from class: cd.tl
            @Override // cd.ub
            public final long getAsLong() {
                return System.nanoTime();
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Runnable runnable) {
        try {
            synchronized (this) {
                if (this.k) {
                    runnable.run();
                }
            }
        } finally {
            t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(String str, String str2, String str3) {
        u(str, str2, str3, false);
    }

    public static /* synthetic */ List l(String str) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, String str2, String str3) {
        u(str, str2, str3, true);
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(final Runnable runnable) {
        if (this.k) {
            this.t++;
            this.b.execute(new Runnable() { // from class: cd.xl
                @Override // java.lang.Runnable
                public final void run() {
                    zl.this.j(runnable);
                }
            });
        }
    }

    public synchronized boolean f(Runnable runnable) {
        if (this.k) {
            runnable.run();
            return true;
        }
        this.s++;
        return false;
    }

    public void g() {
        try {
            if (this.h.await(q(), TimeUnit.NANOSECONDS)) {
                return;
            }
            synchronized (this) {
                if (this.k && !this.l && !this.m) {
                    this.m = true;
                    n("前台等待预算用尽，使用缓存/配置兜底，后台继续");
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final boolean h() {
        return !this.l && q() > 0;
    }

    public final long i() {
        return TimeUnit.NANOSECONDS.toMillis(this.f.getAsLong() - this.g);
    }

    public void n(String str) {
        this.e.a("│ 测速 #" + this.a + " · " + i() + "ms · " + str);
    }

    public synchronized void o(String str, final String str2, final String str3) {
        if (this.k && str != null && !str.trim().isEmpty()) {
            final String trim = str.trim();
            if (this.i.add(trim + "\n" + str2)) {
                execute(null);
            }
        }
    }

    public final void p(String str, List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("┌── ");
        sb.append(str);
        sb.append(" #");
        sb.append(this.a);
        sb.append(this.k ? "" : "（旧轮次）");
        sb.append(" ──\n");
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(sb2);
        int length = sb2.getBytes(StandardCharsets.UTF_8).length;
        for (String str2 : list) {
            int length2 = str2.getBytes(StandardCharsets.UTF_8).length + 1;
            if (length + length2 > 3000 && sb3.length() > sb2.length()) {
                this.e.a(((Object) sb3) + "└── 续下段 ──");
                sb3 = new StringBuilder(sb2);
                length = sb2.getBytes(StandardCharsets.UTF_8).length;
            }
            sb3.append(str2);
            sb3.append('\n');
            length += length2;
        }
        this.e.a(((Object) sb3) + "└──────────");
    }

    public long q() {
        return Math.max(0L, w - (this.f.getAsLong() - this.g));
    }

    public synchronized void r(String str, String str2) {
        Object computeIfAbsent;
        computeIfAbsent = this.j.computeIfAbsent(str, new Function() { // from class: cd.yl
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                List l;
                l = zl.l((String) obj);
                return l;
            }
        });
        ((List) computeIfAbsent).add("│ " + str2);
    }

    public synchronized void s() {
        this.k = false;
        this.h.countDown();
    }

    public final void t() {
        Object orDefault;
        Runnable runnable;
        synchronized (this) {
            int i = this.t - 1;
            this.t = i;
            if (i != 0) {
                return;
            }
            for (String str : Arrays.asList("配置", "DNS", "TXT")) {
                List<String> list = this.j.get(str);
                if (list != null) {
                    p(str, list);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("│ 候选:" + this.i.size() + " 测速:" + (this.q + this.r) + "次 成功:" + this.q + " 失败:" + this.r);
            StringBuilder sb = new StringBuilder();
            sb.append("│ 首次可用:");
            sb.append(this.p < 0 ? "无" : this.p + "ms");
            sb.append(" 后台完成:");
            sb.append(i());
            sb.append("ms");
            arrayList.add(sb.toString());
            orDefault = this.j.getOrDefault("测速", Collections.emptyList());
            arrayList.addAll((Collection) orDefault);
            if (!this.k) {
                arrayList.add("├─ 本轮已被替换，忽略旧结果:" + this.s);
            } else if (this.l) {
                arrayList.add("├─ 选用: " + this.o + " (" + TimeUnit.NANOSECONDS.toMillis(this.n) + "ms)");
            } else {
                arrayList.add("├─ 无可用结果，使用缓存/配置兜底");
            }
            p("测速", arrayList);
            this.j.clear();
            if (this.v) {
                runnable = null;
            } else {
                this.v = true;
                runnable = this.u;
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        r3 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(final java.lang.String r12, final java.lang.String r13, final java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.zl.u(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public synchronized Runnable v() {
        this.t++;
        return null;
    }

    public zl(Executor executor, a aVar, b bVar, dn dnVar, Runnable runnable) {
        this(executor, aVar, bVar, dnVar, null, runnable);
    }

    public zl(Executor executor, a aVar, b bVar, dn dnVar, ub ubVar) {
        this(executor, aVar, bVar, dnVar, ubVar, null);
    }

    public zl(Executor executor, a aVar, b bVar, dn dnVar, ub ubVar, Runnable runnable) {
        this.a = x.incrementAndGet();
        this.h = new CountDownLatch(1);
        this.i = new HashSet();
        this.j = new LinkedHashMap();
        this.k = true;
        this.n = Long.MAX_VALUE;
        this.p = -1L;
        this.b = executor;
        this.c = aVar;
        this.d = bVar;
        this.e = dnVar;
        this.f = ubVar;
        this.u = runnable;
        this.g = ubVar.getAsLong();
    }
}
