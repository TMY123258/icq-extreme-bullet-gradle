package cd;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes6.dex */
public class gi {
    public static final String f = "Reflector";
    public Class<?> a;
    public Object b;
    public Constructor c;
    public Field d;
    public Method e;

    public static class a extends gi {
        public Throwable g;

        public static a A(Class<?> cls) {
            return B(cls, cls == null ? new Exception("Type was null!") : null);
        }

        public static a B(Class<?> cls, Throwable th) {
            a aVar = new a();
            aVar.a = cls;
            aVar.g = th;
            return aVar;
        }

        public static a C(String str) {
            return E(str, true, a.class.getClassLoader());
        }

        public static a D(String str, boolean z) {
            return E(str, z, a.class.getClassLoader());
        }

        public static a E(String str, boolean z, ClassLoader classLoader) {
            Class<?> cls = null;
            try {
                Class<?> cls2 = Class.forName(str, z, classLoader);
                try {
                    return B(cls2, null);
                } catch (Throwable th) {
                    th = th;
                    cls = cls2;
                    return B(cls, th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public static a K(Object obj) {
            return obj == null ? A(null) : A(obj.getClass()).a(obj);
        }

        @Override // cd.gi
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public a r(Object obj) {
            if (H()) {
                return this;
            }
            try {
                this.g = null;
                super.r(obj);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }

        @Override // cd.gi
        /* renamed from: G, reason: merged with bridge method [inline-methods] */
        public a s(Object obj, Object obj2) {
            if (H()) {
                return this;
            }
            try {
                this.g = null;
                super.s(obj, obj2);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }

        public boolean H() {
            return I() || this.g != null;
        }

        public boolean I() {
            return this.a == null;
        }

        @Override // cd.gi
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public a t() {
            super.t();
            return this;
        }

        @Override // cd.gi
        public <R> R b(Object... objArr) {
            if (H()) {
                return null;
            }
            try {
                this.g = null;
                return (R) super.b(objArr);
            } catch (Throwable th) {
                this.g = th;
                return null;
            }
        }

        @Override // cd.gi
        public <R> R c(Object obj, Object... objArr) {
            if (H()) {
                return null;
            }
            try {
                this.g = null;
                return (R) super.c(obj, objArr);
            } catch (Throwable th) {
                this.g = th;
                return null;
            }
        }

        @Override // cd.gi
        public <R> R j() {
            if (H()) {
                return null;
            }
            try {
                this.g = null;
                return (R) super.j();
            } catch (Throwable th) {
                this.g = th;
                return null;
            }
        }

        @Override // cd.gi
        public <R> R k(Object obj) {
            if (H()) {
                return null;
            }
            try {
                this.g = null;
                return (R) super.k(obj);
            } catch (Throwable th) {
                this.g = th;
                return null;
            }
        }

        @Override // cd.gi
        public <R> R m(Object... objArr) {
            if (H()) {
                return null;
            }
            try {
                this.g = null;
                return (R) super.m(objArr);
            } catch (Throwable th) {
                this.g = th;
                return null;
            }
        }

        @Override // cd.gi
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            if (I()) {
                return this;
            }
            try {
                this.g = null;
                super.a(obj);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }

        @Override // cd.gi
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public a f(Class<?>... clsArr) {
            if (I()) {
                return this;
            }
            try {
                this.g = null;
                super.f(clsArr);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }

        @Override // cd.gi
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public a g(String str) {
            if (I()) {
                return this;
            }
            try {
                this.g = null;
                super.g(str);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }

        public Throwable y() {
            return this.g;
        }

        @Override // cd.gi
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public a l(String str, Class<?>... clsArr) {
            if (I()) {
                return this;
            }
            try {
                this.g = null;
                super.l(str, clsArr);
            } catch (Throwable th) {
                this.g = th;
            }
            return this;
        }
    }

    public static gi n(Class<?> cls) {
        gi giVar = new gi();
        giVar.a = cls;
        return giVar;
    }

    public static gi o(String str) throws Exception {
        return q(str, true, gi.class.getClassLoader());
    }

    public static gi p(String str, boolean z) throws Exception {
        return q(str, z, gi.class.getClassLoader());
    }

    public static gi q(String str, boolean z, ClassLoader classLoader) throws Exception {
        try {
            return n(Class.forName(str, z, classLoader));
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public static gi u(Object obj) throws Exception {
        return n(obj.getClass()).a(obj);
    }

    public gi a(Object obj) throws Exception {
        this.b = e(obj);
        return this;
    }

    public <R> R b(Object... objArr) throws Exception {
        return (R) c(this.b, objArr);
    }

    public <R> R c(Object obj, Object... objArr) throws Exception {
        d(obj, this.e, "Method");
        try {
            return (R) this.e.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            throw new Exception("Oops!", e.getTargetException());
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public void d(Object obj, Member member, String str) throws Exception {
        if (member == null) {
            throw new Exception(str + " was null!");
        }
        if (obj == null && !Modifier.isStatic(member.getModifiers())) {
            throw new Exception("Need a caller!");
        }
        e(obj);
    }

    public Object e(Object obj) throws Exception {
        if (obj == null || this.a.isInstance(obj)) {
            return obj;
        }
        throw new Exception("Caller [" + obj + "] is not a instance of type [" + this.a + "]!");
    }

    public gi f(Class<?>... clsArr) throws Exception {
        try {
            Constructor<?> declaredConstructor = this.a.getDeclaredConstructor(clsArr);
            this.c = declaredConstructor;
            declaredConstructor.setAccessible(true);
            this.d = null;
            this.e = null;
            return this;
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public gi g(String str) throws Exception {
        try {
            Field h = h(str);
            this.d = h;
            h.setAccessible(true);
            this.c = null;
            this.e = null;
            return this;
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public Field h(String str) throws NoSuchFieldException {
        try {
            return this.a.getField(str);
        } catch (NoSuchFieldException e) {
            for (Class<?> cls = this.a; cls != null; cls = cls.getSuperclass()) {
                try {
                    return cls.getDeclaredField(str);
                } catch (NoSuchFieldException unused) {
                }
            }
            throw e;
        }
    }

    public Method i(String str, Class<?>... clsArr) throws NoSuchMethodException {
        try {
            return this.a.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            for (Class<?> cls = this.a; cls != null; cls = cls.getSuperclass()) {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused) {
                }
            }
            throw e;
        }
    }

    public <R> R j() throws Exception {
        return (R) k(this.b);
    }

    public <R> R k(Object obj) throws Exception {
        d(obj, this.d, "Field");
        try {
            return (R) this.d.get(obj);
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public gi l(String str, Class<?>... clsArr) throws Exception {
        try {
            Method i = i(str, clsArr);
            this.e = i;
            i.setAccessible(true);
            this.c = null;
            this.d = null;
            return this;
        } catch (NoSuchMethodException e) {
            throw new Exception("Oops!", e);
        }
    }

    public <R> R m(Object... objArr) throws Exception {
        Constructor constructor = this.c;
        if (constructor == null) {
            throw new Exception("Constructor was null!");
        }
        try {
            return (R) constructor.newInstance(objArr);
        } catch (InvocationTargetException e) {
            throw new Exception("Oops!", e.getTargetException());
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public gi r(Object obj) throws Exception {
        return s(this.b, obj);
    }

    public gi s(Object obj, Object obj2) throws Exception {
        d(obj, this.d, "Field");
        try {
            this.d.set(obj, obj2);
            return this;
        } catch (Throwable th) {
            throw new Exception("Oops!", th);
        }
    }

    public gi t() {
        this.b = null;
        return this;
    }
}
