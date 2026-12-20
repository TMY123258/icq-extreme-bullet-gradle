package cd;

import android.app.Application;
import android.arch.lifecycle.AndroidViewModel;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public class vq {
    public static final String c = "android.arch.lifecycle.ViewModelProvider.DefaultKey";
    public final b a;
    public final wq b;

    public static class a extends c {
        public static a b;
        public Application a;

        public a(@dd Application application) {
            this.a = application;
        }

        @dd
        public static a a(@dd Application application) {
            if (b == null) {
                b = new a(application);
            }
            return b;
        }

        @Override // cd.vq.c, cd.vq.b
        @dd
        public <T extends uq> T create(@dd Class<T> cls) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.a);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }
    }

    public interface b {
        @dd
        <T extends uq> T create(@dd Class<T> cls);
    }

    public static class c implements b {
        @Override // cd.vq.b
        @dd
        public <T extends uq> T create(@dd Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    public vq(@dd xq xqVar, @dd b bVar) {
        this(xqVar.getViewModelStore(), bVar);
    }

    @dd
    @xb
    public <T extends uq> T a(@dd Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) b("android.arch.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    @dd
    @xb
    public <T extends uq> T b(@dd String str, @dd Class<T> cls) {
        T t = (T) this.b.b(str);
        if (cls.isInstance(t)) {
            return t;
        }
        T t2 = (T) this.a.create(cls);
        this.b.c(str, t2);
        return t2;
    }

    public vq(@dd wq wqVar, @dd b bVar) {
        this.a = bVar;
        this.b = wqVar;
    }
}
