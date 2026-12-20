package cd;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import mirrorb.android.app.ActivityThread;

/* loaded from: classes6.dex */
public final class m2 extends b3 implements a9 {
    public static final String d = "m2";
    public static m2 e;
    public static Set<String> f = new HashSet();
    public AtomicBoolean b = new AtomicBoolean(true);
    public AtomicBoolean c = new AtomicBoolean(true);

    public static m2 k() {
        if (e == null) {
            synchronized (m2.class) {
                if (e == null) {
                    e = new m2();
                }
            }
        }
        return e;
    }

    @Override // cd.a9
    public void a() {
        try {
            if (l() != this || this.a == null) {
                return;
            }
            ActivityThread.mInstrumentation.set(y9.j(), this.a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // cd.a9
    public boolean b() {
        return l() != this;
    }

    @Override // cd.a9
    public void c() {
        try {
            Instrumentation l = l();
            if (b()) {
                this.a = l;
                ActivityThread.mInstrumentation.set(y9.j(), this);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        super.callActivityOnCreate(activity, bundle);
        Iterator<Application.ActivityLifecycleCallbacks> it = y9.c().d().iterator();
        while (it.hasNext()) {
            it.next().onActivityCreated(activity, bundle);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        super.callActivityOnDestroy(activity);
        Iterator<Application.ActivityLifecycleCallbacks> it = y9.c().d().iterator();
        while (it.hasNext()) {
            it.next().onActivityDestroyed(activity);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        super.callActivityOnResume(activity);
        Iterator<Application.ActivityLifecycleCallbacks> it = y9.c().d().iterator();
        while (it.hasNext()) {
            it.next().onActivityResumed(activity);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        super.callActivityOnStart(activity);
        Iterator<Application.ActivityLifecycleCallbacks> it = y9.c().d().iterator();
        while (it.hasNext()) {
            it.next().onActivityStarted(activity);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        super.callActivityOnStop(activity);
        Iterator<Application.ActivityLifecycleCallbacks> it = y9.c().d().iterator();
        while (it.hasNext()) {
            it.next().onActivityStopped(activity);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        if (mf.a().c().size() > 0) {
            super.callApplicationOnCreate(application);
        }
    }

    public final Instrumentation l() {
        return ActivityThread.mInstrumentation.get(y9.j());
    }

    public final Activity m(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            if (mf.a().c().size() <= 0) {
                return null;
            }
            try {
                if (this.c.get() && (this.b.get() || !f.isEmpty())) {
                    Activity newActivity = super.newActivity(classLoader, e7.class.getName(), intent);
                    if (newActivity != null) {
                        return newActivity;
                    }
                }
            } catch (Exception unused) {
            }
            return super.newActivity(classLoader, str, intent);
        } catch (ClassNotFoundException unused2) {
            return this.a.newActivity(classLoader, str, intent);
        }
    }

    @Override // cd.b3, android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return m(classLoader, str, intent);
    }

    @Override // cd.b3, android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return super.newApplication(classLoader, str, context);
    }
}
