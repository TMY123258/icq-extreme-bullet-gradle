package cd;

import android.app.Application;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mirrorb.android.app.ActivityThread;
import mirrorb.android.app.ContextImpl;
import mirrorb.android.app.LoadedApk;

/* loaded from: classes6.dex */
public class u3 {
    public static final String d = "BActivityThread";
    public static u3 e;
    public static final /* synthetic */ boolean f = false;
    public a a;
    public Application b;
    public final List<ProviderInfo> c = new ArrayList();

    public static class a {
        public String a;
        public ApplicationInfo b;
        public List<ProviderInfo> c;
        public Object d;
    }

    public static u3 d() {
        if (e == null) {
            synchronized (u3.class) {
                if (e == null) {
                    e = new u3();
                }
            }
        }
        return e;
    }

    public static Application e() {
        return d().b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String str, String str2, ConditionVariable conditionVariable) {
        f(str, str2);
        conditionVariable.open();
    }

    public void b(final String str, final String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f(str, str2);
            return;
        }
        final ConditionVariable conditionVariable = new ConditionVariable();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: cd.t3
            @Override // java.lang.Runnable
            public final void run() {
                u3.this.i(str, str2, conditionVariable);
            }
        });
        conditionVariable.block();
    }

    public final Context c(ApplicationInfo applicationInfo) {
        try {
            return y9.g().createPackageContext(applicationInfo.packageName, 3);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final synchronized void f(String str, String str2) {
        PackageInfo packageInfo;
        try {
            packageInfo = y9.h().getPackageInfo(str, 8);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo == null) {
            throw new RuntimeException("Unable to PackageInfo");
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (packageInfo.providers == null) {
            packageInfo.providers = new ProviderInfo[0];
        }
        this.c.addAll(Arrays.asList(packageInfo.providers));
        try {
            String str3 = (String) y9.e().g(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS).j();
            if (b7.r(str3)) {
                applicationInfo.className = null;
            } else if (str3.startsWith("#")) {
                applicationInfo.className = str3.replace("#", "");
            } else {
                applicationInfo.className = q5.b(y9.f().substring(0, 8), str3);
            }
        } catch (Exception unused) {
        }
        Object obj = ActivityThread.mBoundApplication.get(y9.j());
        Object obj2 = ContextImpl.mPackageInfo.get(c(applicationInfo));
        LoadedApk.mSecurityViolation.set(obj2, false);
        LoadedApk.mApplicationInfo.set(obj2, applicationInfo);
        LoadedApk.mApplication.set(obj2, null);
        a aVar = new a();
        aVar.b = applicationInfo;
        aVar.a = str2;
        aVar.d = obj2;
        aVar.c = this.c;
        ActivityThread.AppBindData.instrumentationName.set(obj, new ComponentName(aVar.b.packageName, Instrumentation.class.getName()));
        ActivityThread.AppBindData.appInfo.set(obj, aVar.b);
        ActivityThread.AppBindData.info.set(obj, aVar.d);
        ActivityThread.AppBindData.processName.set(obj, aVar.a);
        ActivityThread.AppBindData.providers.set(obj, aVar.c);
        this.a = aVar;
        try {
            Application call = LoadedApk.makeApplication.call(obj2, Boolean.FALSE, null);
            try {
                Iterator it = ((ArrayList) gi.u(y9.j()).g("mAllApplications").j()).iterator();
                while (it.hasNext()) {
                    Application application = (Application) it.next();
                    if (!application.getClass().getName().equals(applicationInfo.className)) {
                        Iterator it2 = ((ArrayList) gi.u(application).g("mActivityLifecycleCallbacks").j()).iterator();
                        while (it2.hasNext()) {
                            call.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) it2.next());
                        }
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            this.b = call;
            ActivityThread.mInitialApplication.set(y9.j(), this.b);
            m2.k().callApplicationOnCreate(call);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void g(Context context, String str, List<ProviderInfo> list) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (ProviderInfo providerInfo : list) {
                try {
                    if (str.equals(providerInfo.processName)) {
                        ActivityThread.installProvider(y9.j(), context, providerInfo, null);
                    }
                } catch (Throwable unused) {
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public boolean h() {
        return this.a != null;
    }
}
