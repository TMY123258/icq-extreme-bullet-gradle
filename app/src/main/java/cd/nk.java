package cd;

import android.app.Activity;
import android.content.Intent;
import dalvik.system.BaseDexClassLoader;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class nk {
    public static ClassLoader a() {
        try {
            Object v = ua.t().v();
            Method declaredMethod = v.getClass().getDeclaredMethod("getSpaceClassloader", new Class[0]);
            declaredMethod.setAccessible(true);
            return (BaseDexClassLoader) declaredMethod.invoke(v, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static void b(Intent intent, Activity activity) {
        try {
            Object v = ua.t().v();
            Method declaredMethod = v.getClass().getDeclaredMethod("onProxyActivityCreated", Intent.class, Activity.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(v, intent, activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
