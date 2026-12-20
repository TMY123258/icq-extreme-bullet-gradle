package cd;

import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class a4 implements InvocationHandler, a9 {
    public static final String d = "a4";
    public Map<String, wc> a = new HashMap();
    public Object b;
    public Object c;

    @Override // cd.a9
    public void c() {
        Object h = h();
        this.b = h;
        Object newProxyInstance = Proxy.newProxyInstance(h.getClass().getClassLoader(), xc.a(this.b.getClass()), this);
        this.c = newProxyInstance;
        j(this.b, newProxyInstance);
        k();
        for (Class<?> cls : getClass().getDeclaredClasses()) {
            i(cls);
        }
        sj sjVar = (sj) getClass().getAnnotation(sj.class);
        if (sjVar != null) {
            for (Class<?> cls2 : sjVar.value()) {
                for (Class<?> cls3 : cls2.getDeclaredClasses()) {
                    i(cls3);
                }
            }
        }
    }

    public void d(wc wcVar) {
        this.a.put(wcVar.c(), wcVar);
    }

    public void e(String str, wc wcVar) {
        this.a.put(str, wcVar);
    }

    public Object f() {
        return this.b;
    }

    public Object g() {
        return this.c;
    }

    public abstract Object h();

    public void i(Class<?> cls) {
        vg vgVar = (vg) cls.getAnnotation(vg.class);
        if (vgVar != null) {
            String name = vgVar.name();
            if (!TextUtils.isEmpty(name)) {
                try {
                    e(name, (wc) cls.newInstance());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        wg wgVar = (wg) cls.getAnnotation(wg.class);
        if (wgVar != null) {
            for (String str : wgVar.value()) {
                try {
                    e(str, (wc) cls.newInstance());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        wc wcVar = this.a.get(method.getName());
        if (wcVar != null) {
            Object b = wcVar.b(this.b, method, objArr);
            return b != null ? b : wcVar.a(wcVar.d(this.b, method, objArr));
        }
        try {
            return method.invoke(this.b, objArr);
        } catch (Throwable th) {
            throw th.getCause();
        }
    }

    public abstract void j(Object obj, Object obj2);

    public void k() {
    }
}
