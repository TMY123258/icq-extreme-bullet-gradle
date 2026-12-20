package cd;

import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;
/* loaded from: classes6.dex */
public class s2 extends cn {
    public static volatile s2 c;

    @dd
    public static final Executor d = new a();

    @dd
    public static final Executor e = new b();

    @dd
    public cn a;

    @dd
    public cn b;

    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            s2.f().d(runnable);
        }
    }

    public static class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            s2.f().a(runnable);
        }
    }

    public s2() {
        o5 o5Var = new o5();
        this.b = o5Var;
        this.a = o5Var;
    }

    @dd
    public static Executor e() {
        return e;
    }

    @dd
    public static s2 f() {
        if (c != null) {
            return c;
        }
        synchronized (s2.class) {
            if (c == null) {
                c = new s2();
            }
        }
        return c;
    }

    @dd
    public static Executor g() {
        return d;
    }

    @Override // cd.cn
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // cd.cn
    public boolean c() {
        return this.a.c();
    }

    @Override // cd.cn
    public void d(Runnable runnable) {
        this.a.d(runnable);
    }

    public void h(@ge cn cnVar) {
        if (cnVar == null) {
            cnVar = this.b;
        }
        this.a = cnVar;
    }
}
