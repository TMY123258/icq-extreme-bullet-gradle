package cd;

import android.os.Handler;
import android.os.Looper;
import cd.pj;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes6.dex */
public class pj<T> {
    public static final Handler d = new Handler(Looper.getMainLooper());
    public static final ExecutorService e = Executors.newFixedThreadPool(2);
    public lj<T> b;
    public final LinkedList<e3<T>> a = new LinkedList<>();
    public final e3<T> c = new a();

    public class a extends e3<T> {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            Iterator it = pj.this.a.iterator();
            while (it.hasNext()) {
                ((e3) it.next()).a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(Throwable th) {
            Iterator it = pj.this.a.iterator();
            while (it.hasNext()) {
                ((e3) it.next()).b(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Object obj) {
            Iterator it = pj.this.a.iterator();
            while (it.hasNext()) {
                ((e3) it.next()).c(obj);
            }
        }

        @Override // cd.e3
        public void a() {
            pj.d.post(new Runnable() { // from class: cd.oj
                @Override // java.lang.Runnable
                public final void run() {
                    pj.a.this.g();
                }
            });
        }

        @Override // cd.e3
        public void b(final Throwable th) {
            pj.d.post(null);
        }

        @Override // cd.e3
        public void c(final T t) {
            pj.d.post(null);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            pj.this.b.a(pj.this.c);
        }
    }

    public static <T> pj<T> g(lj<T> ljVar) {
        pj<T> pjVar = new pj<>();
        pjVar.b = ljVar;
        return pjVar;
    }

    public pj<T> e(e3<T> e3Var) {
        this.a.add(e3Var);
        return this;
    }

    public void f() {
        e.execute(new b());
    }
}
