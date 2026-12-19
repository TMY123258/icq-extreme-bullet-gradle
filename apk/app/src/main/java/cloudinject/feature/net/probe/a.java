package com.cloudinject.feature.net.probe;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import cd.il;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import com.cloudinject.feature.net.probe.a;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a {
    public static final a e = new a();
    public final Map<NetworkProbeConfig.Scope, f> a;
    public Handler b;
    public volatile boolean c;
    public boolean d;

    public interface b {
        void a(boolean z);
    }

    public static final class c {
        public final List<b> a;
        public Boolean b;

        public c() {
            this.a = new ArrayList();
        }
    }

    public interface d {
        void a(Runnable runnable, Runnable runnable2);

        String b();

        void c(Context context);

        boolean d();

        void e(String str);
    }

    public static final class e implements d {
        public final il a;

        public e(NetworkProbeConfig.Scope scope) {
            NetworkProbeConfig.b a = NetworkProbeConfig.a(scope);
            this.a = new il(a.d, a.e, a.a(), a.b(), a.f, a.g);
        }

        @Override // com.cloudinject.feature.net.probe.a.d
        public void a(Runnable runnable, Runnable runnable2) {
            this.a.t0(runnable, runnable2);
        }

        @Override // com.cloudinject.feature.net.probe.a.d
        public String b() {
            return this.a.K();
        }

        @Override // com.cloudinject.feature.net.probe.a.d
        public void c(Context context) {
            this.a.M(context);
        }

        @Override // com.cloudinject.feature.net.probe.a.d
        public boolean d() {
            return this.a.O();
        }

        @Override // com.cloudinject.feature.net.probe.a.d
        public void e(String str) {
            this.a.r0(str);
        }
    }

    public static final class f {
        public final d a;
        public c b;
        public c c;

        public f(d dVar) {
            this.a = dVar;
        }
    }

    public a() {
        this(new e(NetworkProbeConfig.Scope.API), new e(NetworkProbeConfig.Scope.JAR));
    }

    public static a f() {
        return e;
    }

    public static /* synthetic */ void i(b bVar, boolean z) {
        try {
            bVar.a(z);
        } catch (RuntimeException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(f fVar, c cVar) {
        l(fVar, cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(f fVar, c cVar) {
        l(fVar, cVar, fVar.a.d());
        e(fVar, cVar);
    }

    public final void d(final b bVar, final boolean z) {
        this.b.post(new Runnable() { // from class: cd.cd
            @Override // java.lang.Runnable
            public final void run() {
                com.cloudinject.feature.net.probe.a.i(a.b.this, z);
            }
        });
    }

    public final void e(f fVar, c cVar) {
        synchronized (fVar) {
            if (fVar.b != cVar) {
                return;
            }
            c cVar2 = fVar.c;
            fVar.c = null;
            fVar.b = cVar2;
            if (cVar2 != null) {
                o(fVar, cVar2);
            }
        }
    }

    public String g(NetworkProbeConfig.Scope scope) {
        String b2;
        return (this.c && (b2 = this.a.get(scope).a.b()) != null && b2.startsWith("http")) ? b2 : NetworkProbeConfig.a(scope).e;
    }

    public synchronized void h(Context context) {
        if (this.c) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("Context is required");
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Iterator<f> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a.c(context);
        }
        this.b = new Handler(Looper.getMainLooper());
        this.c = true;
    }

    public final void l(f fVar, c cVar, boolean z) {
        synchronized (fVar) {
            if (fVar.b == cVar && cVar.b == null) {
                cVar.b = Boolean.valueOf(z);
                ArrayList arrayList = new ArrayList(cVar.a);
                cVar.a.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d((b) it.next(), z);
                }
            }
        }
    }

    public void m(NetworkProbeConfig.Scope scope, b bVar) {
        if (!this.c) {
            throw new IllegalStateException("Call init before refresh");
        }
        f fVar = this.a.get(scope);
        synchronized (fVar) {
            c cVar = fVar.b;
            if (cVar == null) {
                c cVar2 = new c();
                if (bVar != null) {
                    cVar2.a.add(bVar);
                }
                fVar.b = cVar2;
                o(fVar, cVar2);
                return;
            }
            if (cVar.b != null) {
                if (fVar.c == null) {
                    fVar.c = new c();
                }
                cVar = fVar.c;
            }
            if (bVar != null) {
                cVar.a.add(bVar);
            }
        }
    }

    public void n(NetworkProbeConfig.Scope scope, String str) {
        if (!this.c) {
            throw new IllegalStateException("Call init before setBaseUrl");
        }
        this.a.get(scope).a.e(str);
    }

    public final void o(final f fVar, final c cVar) {
        try {
            fVar.a.a(new Runnable() { // from class: cd.ad
                @Override // java.lang.Runnable
                public final void run() {
                    com.cloudinject.feature.net.probe.a.this.j(fVar, cVar);
                }
            }, new Runnable() { // from class: cd.bd
                @Override // java.lang.Runnable
                public final void run() {
                    com.cloudinject.feature.net.probe.a.this.k(fVar, cVar);
                }
            });
        } catch (RuntimeException unused) {
            l(fVar, cVar, false);
            e(fVar, cVar);
        }
    }

    public void p() {
        synchronized (this) {
            if (this.c && !this.d) {
                this.d = true;
                for (NetworkProbeConfig.Scope scope : NetworkProbeConfig.Scope.values()) {
                    m(scope, null);
                }
            }
        }
    }

    public a(d dVar, d dVar2) {
        EnumMap enumMap = new EnumMap(NetworkProbeConfig.Scope.class);
        this.a = enumMap;
        enumMap.put((EnumMap) NetworkProbeConfig.Scope.API, (NetworkProbeConfig.Scope) new f(dVar));
        enumMap.put((EnumMap) NetworkProbeConfig.Scope.JAR, (NetworkProbeConfig.Scope) new f(dVar2));
    }
}
