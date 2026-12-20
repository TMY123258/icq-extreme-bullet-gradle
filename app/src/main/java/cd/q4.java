package cd;

import android.arch.lifecycle.LiveData;
import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes6.dex */
public abstract class q4<T> {
    public final Executor a;
    public final LiveData<T> b;
    public AtomicBoolean c;
    public AtomicBoolean d;

    @ar
    public final Runnable e;

    @ar
    public final Runnable f;

    public class a extends LiveData<T> {
        public a() {
        }

        @Override // android.arch.lifecycle.LiveData
        public void onActive() {
            q4.this.a.execute(q4.this.e);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @mr
        public void run() {
            do {
                boolean z = false;
                if (q4.this.d.compareAndSet(false, true)) {
                    Object obj = null;
                    boolean z2 = false;
                    while (q4.this.c.compareAndSet(true, false)) {
                        try {
                            obj = q4.this.e();
                            z2 = true;
                        } catch (Throwable th) {
                            q4.this.d.set(false);
                            throw th;
                        }
                    }
                    if (z2) {
                        q4.this.b.postValue(obj);
                    }
                    q4.this.d.set(false);
                    z = z2;
                }
                if (!z) {
                    return;
                }
            } while (q4.this.c.get());
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        @xb
        public void run() {
            boolean hasActiveObservers = q4.this.b.hasActiveObservers();
            if (q4.this.c.compareAndSet(false, true) && hasActiveObservers) {
                q4.this.a.execute(q4.this.e);
            }
        }
    }

    public q4() {
        this(s2.e());
    }

    @mr
    public abstract T e();

    @dd
    public LiveData<T> f() {
        return this.b;
    }

    public void g() {
        s2.f().b(this.f);
    }

    public q4(@dd Executor executor) {
        this.c = new AtomicBoolean(true);
        this.d = new AtomicBoolean(false);
        this.e = new b();
        this.f = new c();
        this.a = executor;
        this.b = new a();
    }
}
