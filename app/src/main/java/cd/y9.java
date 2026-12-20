package cd;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import mirrorb.android.app.ActivityThread;
import org.lsposed.hiddenapibypass.HiddenApiBypass;

@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes6.dex */
public class y9 {
    public static Context b;
    public static final y9 c = new y9();
    public static gi d = null;
    public static String e = "";
    public ArrayList<Application.ActivityLifecycleCallbacks> a = new ArrayList<>();

    public static y9 c() {
        return c;
    }

    public static gi e() {
        return d;
    }

    public static String f() {
        return e;
    }

    public static Context g() {
        return b;
    }

    public static PackageManager h() {
        return g().getPackageManager();
    }

    public static String i(Context context) {
        String str;
        int myPid = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == myPid) {
                str = next.processName;
                break;
            }
        }
        if (str != null) {
            return str;
        }
        throw new RuntimeException("processName = null");
    }

    public static Object j() {
        return ActivityThread.currentActivityThread.call(new Object[0]);
    }

    public void a(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }
        b = context;
        e8.c().d();
        e8.c().e();
    }

    public void b() {
        try {
            gi o = gi.o("com.cloudinject.feature.App");
            d = o;
            e = (String) o.g("APP_ID").j();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!u3.d().h()) {
            u3.d().b(g().getPackageName(), i(g()));
        }
        e8.c().e();
    }

    public ArrayList<Application.ActivityLifecycleCallbacks> d() {
        return this.a;
    }

    public void k(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.a.add(activityLifecycleCallbacks);
    }
}
