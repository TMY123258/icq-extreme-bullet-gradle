package cd;

import cd.fi;
import com.cloudinject.feature.net.probe.NetworkProbeConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class fi<T> {
    public final NetworkProbeConfig.Scope a;
    public final int b;
    public final f<T> c;
    public final d d;
    public final c<T> e;
    public long f;
    public boolean g;
    public int h;

    public class a implements b<T> {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ long b;

        public a(AtomicBoolean atomicBoolean, long j) {
            this.a = atomicBoolean;
            this.b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(long j) {
            fi.this.g(j);
        }

        @Override // cd.fi.b
        public void a(Throwable th) {
            if (this.a.compareAndSet(false, true) && fi.this.h(this.b)) {
                fi.this.l(this.b, th);
            }
        }

        @Override // cd.fi.b
        public void b(T t) {
            if (this.a.compareAndSet(false, true) && fi.this.h(this.b)) {
                try {
                    c cVar = fi.this.e;
                    final long j = this.b;
                    cVar.b(t, new Runnable() { // from class: cd.ei
                        @Override // java.lang.Runnable
                        public final void run() {
                            fi.a.this.d(j);
                        }
                    });
                } catch (Throwable th) {
                    fi.this.i(this.b, th);
                }
            }
        }
    }

    public interface b<T> {
        void a(Throwable th);

        void b(T t);
    }

    public interface c<T> {
        void a(Throwable th);

        void b(T t, Runnable runnable);
    }

    public interface d {
        void a(NetworkProbeConfig.Scope scope, e eVar);
    }

    public interface e {
        void a(boolean z);
    }

    public interface f<T> {
        void a(b<T> bVar);
    }

    public fi(NetworkProbeConfig.Scope scope, int i, f<T> fVar, d dVar, c<T> cVar) {
        this.a = scope;
        this.b = i;
        this.c = fVar;
        this.d = dVar;
        this.e = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(AtomicBoolean atomicBoolean, long j, Throwable th, boolean z) {
        if (atomicBoolean.compareAndSet(false, true) && h(j)) {
            if (z) {
                m(j);
            } else {
                i(j, th);
            }
        }
    }

    public final synchronized void g(long j) {
        if (h(j)) {
            this.g = false;
            this.h = 0;
        }
    }

    public final synchronized boolean h(long j) {
        boolean z;
        if (this.g) {
            z = this.f == j;
        }
        return z;
    }

    public final void i(long j, Throwable th) {
        if (h(j)) {
            try {
                this.e.a(th);
            } catch (Throwable unused) {
            }
            g(j);
        }
    }

    public synchronized boolean j() {
        return this.g;
    }

    public final void l(final long j, final Throwable th) {
        synchronized (this) {
            if (h(j)) {
                int i = this.h;
                boolean z = i >= this.b;
                if (!z) {
                    this.h = i + 1;
                }
                if (z) {
                    i(j, th);
                    return;
                }
                final AtomicBoolean atomicBoolean = new AtomicBoolean();
                try {
                    this.d.a(this.a, new e() { // from class: cd.di
                        @Override // cd.fi.e
                        public final void a(boolean z2) {
                            fi.this.k(atomicBoolean, j, th, z2);
                        }
                    });
                } catch (Throwable th2) {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        i(j, th2);
                    }
                }
            }
        }
    }

    public final void m(long j) {
        if (h(j)) {
            a aVar = new a(new AtomicBoolean(), j);
            try {
                this.c.a(aVar);
            } catch (Throwable th) {
                aVar.a(th);
            }
        }
    }

    public boolean n() {
        synchronized (this) {
            if (this.g) {
                return false;
            }
            this.g = true;
            this.h = 0;
            long j = this.f + 1;
            this.f = j;
            m(j);
            return true;
        }
    }
}
