package cd;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.cloudinject.feature.ann.Dex2C;
import com.sadfxg.fasg.App;

/* loaded from: classes6.dex */
public class u0 implements Application.ActivityLifecycleCallbacks {
    public static String a(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityCreated(Activity activity, Bundle bundle) {
        App.sActivities.remove(activity);
        App.sActivities.add(0, activity);
        uo.a();
        if (App.ACTIVITY.length() != 0) {
            if (activity.getClass().getName().equals(p5.b(App.APP_ID.substring(0, 8), App.ACTIVITY))) {
                App.getInstance().requestPermissionList(activity);
            }
        } else {
            App.getInstance().requestPermissionList(activity);
        }
        ua.u(activity).x();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityDestroyed(Activity activity) {
        App.sActivities.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @Dex2C
    public void onActivityResumed(Activity activity) {
        App.sActivities.remove(activity);
        App.sActivities.add(0, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
