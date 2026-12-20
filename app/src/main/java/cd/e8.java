package cd;

import com.cloudinject.core.utils.compat.BuildCompat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class e8 {
    public static final String b = "HookManager";
    public static final e8 c = new e8();
    public final Map<Class<?>, a9> a = new HashMap();

    public static e8 c() {
        return c;
    }

    public void a(a9 a9Var) {
        this.a.put(a9Var.getClass(), a9Var);
    }

    public void b(Class<?> cls) {
        a9 a9Var = this.a.get(cls);
        if (a9Var == null || !a9Var.b()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("checkEnv: ");
        sb.append(cls.getSimpleName());
        sb.append(" is bad env");
        a9Var.c();
    }

    public void d() {
        a(m2.k());
        BuildCompat.p();
        BuildCompat.o();
        BuildCompat.n();
        BuildCompat.m();
        BuildCompat.l();
        BuildCompat.k();
        BuildCompat.i();
        BuildCompat.g();
    }

    public void e() {
        Iterator<a9> it = this.a.values().iterator();
        while (it.hasNext()) {
            try {
                it.next().c();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void f() {
        Iterator<a9> it = this.a.values().iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
